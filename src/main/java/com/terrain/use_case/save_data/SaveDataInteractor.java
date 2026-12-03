package com.terrain.use_case.save_data;

import com.terrain.data_access.InMemoryTerrainDataAccess;
import com.terrain.entity.model.TerrainMap;
import com.terrain.entity.model.feature.Feature;
import com.terrain.generation.GenerationSettings;
import com.terrain.interface_adapter.save_data.SaveDataController;
import com.terrain.ui.SettingsPanel;

import java.io.File;
import java.io.IOException;

public class SaveDataInteractor implements SaveDataInputBoundary {
    private final DataAccessInterface dataAccess;
    private final SaveDataOutputBoundary saveDataPresenter;

    public SaveDataInteractor(DataAccessInterface dataAccess, SaveDataOutputBoundary saveDataPresenter) {
        this.dataAccess = dataAccess;
        this.saveDataPresenter = saveDataPresenter;
    }

    @Override
    public void save(GenerationSettings settings, File file) {
        try {
            dataAccess.save(settings, file);
            saveDataPresenter.prepareSaveView("File saved successfully");
        } catch (IOException e) {
            saveDataPresenter.prepareSaveView("Error while saving TerrainMap: " + e.getMessage());
        }
    }

    @Override
    public void load(GenerationSettings oldSettings, File file) {
        try {
            GenerationSettings settings = dataAccess.load(file);
            oldSettings.replaceWith(settings);
            saveDataPresenter.prepareLoadView(settings);

        } catch (IOException e) {
            System.out.println("Error while loading TerrainMap: " + e.getMessage());
            saveDataPresenter.prepareLoadView(null);
        }
    }
}
