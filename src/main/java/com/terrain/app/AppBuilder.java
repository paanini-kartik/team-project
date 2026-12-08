package com.terrain.app;

import com.terrain.data_access.InMemoryTerrainDataAccess;
import com.terrain.data_access.TerrainBinaryStorage;
import com.terrain.interface_adapter.apply_features.ApplyFeaturesController;
import com.terrain.interface_adapter.apply_features.ApplyFeaturesPresenter;
import com.terrain.interface_adapter.apply_features.ApplyFeaturesViewModel;
import com.terrain.interface_adapter.generate_terrain.GenerateTerrainController;
import com.terrain.interface_adapter.generate_terrain.GenerateTerrainPresenter;
import com.terrain.interface_adapter.generate_terrain.GenerateTerrainViewModel;
import com.terrain.interface_adapter.save_data.SaveDataController;
import com.terrain.interface_adapter.save_data.SaveDataPresenter;
import com.terrain.interface_adapter.save_data.SaveDataViewModel;
import com.terrain.interface_adapter.set_seed.SetSeedController;
import com.terrain.interface_adapter.terrain_cleanup.TerrainCleanupController;
import com.terrain.interface_adapter.terrain_cleanup.TerrainCleanupPresenter;
import com.terrain.interface_adapter.terrain_cleanup.TerrainCleanupViewModel;
import com.terrain.use_case.apply_features.ApplyFeaturesInteractor;
import com.terrain.use_case.apply_features.Feature;
import com.terrain.use_case.apply_features.GenerationSettings;
import com.terrain.use_case.generate_terrain.GenerateTerrainInteractor;
import com.terrain.use_case.save_data.SaveDataInteractor;
import com.terrain.use_case.set_seed.SetSeedInteractor;
import com.terrain.use_case.terrain_cleanup.TerrainCleanupInteractor;
import com.terrain.view.MainView;
import com.terrain.view.MapView;
import com.terrain.view.SettingsPanel;

import javafx.animation.PauseTransition;
import javafx.util.Duration;

import java.util.List;

// creates every object in the app and connects them.
public class AppBuilder {
    public MainView build() {
        SettingsPanel settingsPanel = new SettingsPanel();
        MapView mapView = new MapView();
        int[] selected = {-1, -1};

        mapView.setOnTileSelected((x, y) -> {
            selected[0] = x;
            selected[1] = y;
            settingsPanel.setSelectedLocation(x, y);
        });

        // Shared state: one set of settings, and one place that holds the current terrain.
        GenerationSettings settings = new GenerationSettings();
        InMemoryTerrainDataAccess currentTerrain = new InMemoryTerrainDataAccess();

        // create the apply features use case and connect it to the view
        ApplyFeaturesViewModel applyFeaturesViewModel = new ApplyFeaturesViewModel();
        ApplyFeaturesPresenter applyFeaturesPresenter = new ApplyFeaturesPresenter(applyFeaturesViewModel);
        ApplyFeaturesInteractor applyFeaturesInteractor = new ApplyFeaturesInteractor(settings, applyFeaturesPresenter);
        ApplyFeaturesController applyFeaturesController = new ApplyFeaturesController(applyFeaturesInteractor);
        settingsPanel.setOnAddFeature(type -> {
            if (selected[0] < 0 || selected[1] < 0) {
                applyFeaturesController.onNewFeature(type, 0, 0);
            } else {
                applyFeaturesController.onNewFeature(type, selected[0], selected[1]);
            }    
        });
        settingsPanel.setOnRemoveFeature(applyFeaturesController::onRemoveFeature);
        settingsPanel.setOnWorldChanged(applyFeaturesController::onWorldSizeChanged);
        settingsPanel.setWorldSettings(settings.world);

        // create the generate terrain use case and connect it to the view
        GenerateTerrainViewModel generateViewModel = new GenerateTerrainViewModel();
        GenerateTerrainPresenter generatePresenter = new GenerateTerrainPresenter(generateViewModel);
        GenerateTerrainInteractor generateInteractor = new GenerateTerrainInteractor(currentTerrain, generatePresenter);
        GenerateTerrainController generateController = new GenerateTerrainController(generateInteractor, settings);
        settingsPanel.setOnGenerate(generateController::execute);
        PauseTransition debounce = new PauseTransition(Duration.millis(150));
        debounce.setOnFinished(e -> generateController.execute());

        // listen for changes to features and alert controller to regenerate terrain
        settingsPanel.setOnMoveFeature((feature, index) -> {
            applyFeaturesController.onMoveFeature(feature, index);
            // short delay to avoid regenerating terrain too often when dragging features around
            debounce.playFromStart();
        });

        // create the save data use case and connect it to the view
        TerrainBinaryStorage dataAccess = new TerrainBinaryStorage();
        SaveDataViewModel saveDataViewModel = new SaveDataViewModel();
        SaveDataPresenter saveDataPresenter = new SaveDataPresenter(saveDataViewModel);
        SaveDataInteractor saveDataInteractor = new SaveDataInteractor(dataAccess, settings, saveDataPresenter);
        SaveDataController saveDataController = new SaveDataController(saveDataInteractor, settings);
        settingsPanel.setOnSave(saveDataController::onSave);
        settingsPanel.setOnLoad(saveDataController::onLoad);

        // refresh the settings panel after a load and make the loaded features observable
        saveDataViewModel.addPropertyChangeListener(evt -> {
            if (SaveDataViewModel.LOADED.equals(evt.getPropertyName())) {
                settingsPanel.refresh(settings.world, List.copyOf(settings.features));
                settingsPanel.setSeed(settings.seed);
                for (Feature f : settings.features) {
                    f.addChangeListener(() -> debounce.playFromStart());
                }
            }
        });

        // create the set seed use case and connect it to the view
        settingsPanel.setSeed(settings.seed);
        SetSeedInteractor setSeedInteractor = new SetSeedInteractor();
        SetSeedController setSeedController = new SetSeedController(setSeedInteractor, settings);
        settingsPanel.setOnSeedChanged(setSeedController::onChangeSeed);

        // create the terrain cleanup use case and connect it to the view
        TerrainCleanupViewModel cleanupViewModel = new TerrainCleanupViewModel();
        TerrainCleanupPresenter cleanupPresenter = new TerrainCleanupPresenter(cleanupViewModel);
        TerrainCleanupInteractor cleanupInteractor = new TerrainCleanupInteractor(currentTerrain, cleanupPresenter);
        TerrainCleanupController cleanupController = new TerrainCleanupController(cleanupInteractor);
        settingsPanel.setOnCleanup(() -> cleanupController.execute(settings.world.seaLevel.getValue(),
                settings.world.treeLine.getValue(), settings.world.snowLine.getValue(),
                settings.world.swampLine.getValue(),
                settings.world.islandMode.getValue()));

        // Subscribe newly added features to the observer
        settingsPanel.setOnAddFeature(type -> {
            int x = selected[0] < 0 ? 0 : selected[0];
            int y = selected[1] < 0 ? 0 : selected[1];
            Feature feature = applyFeaturesController.onNewFeature(type, x, y);
            feature.addChangeListener(() -> debounce.playFromStart());
        });

        // returns the main view to main, which will display it in a window
        return new MainView(settingsPanel, mapView, cleanupViewModel, saveDataViewModel,
                generateViewModel, applyFeaturesViewModel);
    }
}
