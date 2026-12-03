package com.terrain.ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import com.terrain.entity.model.feature.Feature;
import com.terrain.entity.model.feature.FeatureType;
import com.terrain.generation.WorldSetting;
import javafx.stage.FileChooser;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

import java.io.File;
import java.util.function.Consumer;

// A panel that displays the settings for the terrain generator, including the world size and the list of features.
// This setup allows us to keep all toolkit code out of the model, and to keep the model code free of any toolkit
// dependencies. Basically, if we change toolkit, we only have to change this file, the MapView and MainView files,
// and the rest of the code is unaffected

public class SettingsPanel extends VBox {
    private final VBox worldHolder = new VBox();
    private final VBox featureList = new VBox(8);
    private final ComboBox<FeatureType> typeDropdown = new ComboBox<>();
    private final Label statusBanner = new Label();
    private final PauseTransition bannerTimer = new PauseTransition(Duration.seconds(5));
    private ParameterSection islandSettingsSection;

    // a consumer is a function that takes one argument and returns nothing. used to pass the controller's onAddFeature
    // and onRemoveFeature methods such that they can be called whenever.
    private Consumer<FeatureType> onAddFeature = type -> {
    };
    private Consumer<Feature> onRemoveFeature = feature -> {
    };
    private Consumer<File> onSave = file -> {
    };
    private Consumer<File> onLoad = file -> {
    };

    // a runnable is a function that takes no arguments and returns nothing
    // these are empty now but will be defined by the controller when the SettingsPanel is created
    private Runnable onGenerate = () -> {
    };
    private Runnable onWorldChanged = () -> {
    };
    private Runnable onCleanup = () -> {
    };
    private final Label cleanupStatus = new Label();

    public SettingsPanel() {

        setPrefWidth(300);
        setSpacing(10);
        setPadding(new Insets(10));

        Label title = new Label("Settings");

        // add all feature types to the dropdown
        typeDropdown.getItems().addAll(FeatureType.values());
        typeDropdown.getSelectionModel().selectFirst(); // default to first

        // add feature button calls the controller's onAddFeature method with the selected type
        Button addButton = new Button("Add feature");
        addButton.setOnAction(e -> {
            FeatureType type = typeDropdown.getValue();
            if (type != null) {
                onAddFeature.accept(type);
            }
        });

        HBox addRow = new HBox(8, addButton, typeDropdown);

        // setup scrolling; the world section scrolls along with the features, above them
        ScrollPane scroll = new ScrollPane(new VBox(8, worldHolder, featureList));
        scroll.setFitToWidth(true);
        VBox.setVgrow(scroll, Priority.ALWAYS);

        // outside the scroll pane so it's always visible
        Button generateButton = new Button("Generate");
        generateButton.setMaxWidth(Double.MAX_VALUE);
        generateButton.setOnAction(e -> onGenerate.run());

        Button cleanupButton = new Button("Clean up");
        cleanupButton.setMaxWidth(Double.MAX_VALUE);
        cleanupButton.setOnAction(e -> onCleanup.run());
        cleanupStatus.setWrapText(true);

        Button saveButton = new Button("Save");
        saveButton.setMaxWidth(Double.MAX_VALUE);
        saveButton.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Save File");
            chooser.setInitialFileName("map");
            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("TMAP Files", "*.tmap"));

            File file = chooser.showSaveDialog(saveButton.getScene().getWindow());
            if (file != null) {          // null if the user cancels
                onSave.accept(file);
            }
        });

        Button loadButton = new Button("Load");
        loadButton.setMaxWidth(Double.MAX_VALUE);
        loadButton.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Load File");
            chooser.setInitialFileName("map");
            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("TMAP Files", "*.tmap"));
            File file = chooser.showOpenDialog(loadButton.getScene().getWindow());
            if (file != null) {          // null if the user cancels
                onLoad.accept(file);
            }
        });

        statusBanner.setMaxWidth(Double.MAX_VALUE);
        statusBanner.setPadding(new Insets(6, 10, 6, 10));
        statusBanner.setWrapText(true);
        statusBanner.setVisible(false);
        statusBanner.setManaged(false);
        bannerTimer.setOnFinished(e -> {
            statusBanner.setVisible(false);
            statusBanner.setManaged(false);
        });

        getChildren().addAll(title, addRow, scroll, generateButton, cleanupButton, saveButton, loadButton, cleanupStatus, statusBanner);
    }

    // call the terrain cleanup controller when "Clean up" is pressed
    public void setOnCleanup(Runnable onCleanup) {
        this.onCleanup = onCleanup;
    }

    // shows a short message about the last cleanup under the button
    public void setCleanupStatus(String message) {
        cleanupStatus.setText(message);
    }

    // call controller's onAddFeature when "Add feature" is pressed, passing the selected type
    public void setOnAddFeature(Consumer<FeatureType> onAddFeature) {
        this.onAddFeature = onAddFeature;
    }

    public void setOnRemoveFeature(Consumer<Feature> onRemoveFeature) {
        this.onRemoveFeature = onRemoveFeature;
    }

    public void setOnSave(Consumer<File> onSave) {
        this.onSave = onSave;
    }

    public void setOnLoad(Consumer<File> onLoad) {
        this.onLoad = onLoad;
    }

    // call controller's onGenerate when "Generate" is pressed
    public void setOnGenerate(Runnable onGenerate) {
        this.onGenerate = onGenerate;
    }

    // Called whenever a world setting is edited.
    public void setOnWorldChanged(Runnable onWorldChanged) {
        this.onWorldChanged = onWorldChanged;
    }

    // Shows the always-present, non-removable world section above the features.
    public void setWorldSettings(WorldSetting world) {
        // main block for the world settings section
        ParameterSection worldSection = new ParameterSection("World settings", world, () -> {
            onWorldChanged.run();
            updateIslandSettingsVisibility(world);
        });

        // island settings section is a subset of the world settings, and is only visible when island mode is on
        islandSettingsSection = new ParameterSection("Island settings", world.island, onWorldChanged);
        updateIslandSettingsVisibility(world);
        worldHolder.getChildren().setAll(worldSection, islandSettingsSection);
    }

    // toggles the visibility of the island settings section
    private void updateIslandSettingsVisibility(WorldSetting world) {
        boolean visible = world.islandMode.getValue();
        islandSettingsSection.setVisible(visible); // whether is drawn
        islandSettingsSection.setManaged(visible); // whether is included in layout calculations
    }

    public void addFeatureSection(Feature feature) {
        featureList.getChildren().add(new ParameterSection(feature.getName(), feature, () -> {
        }, section -> {
            featureList.getChildren().remove(section);
            onRemoveFeature.accept(feature);
        }));
    }

    public void clearFeatureSections() {
        featureList.getChildren().clear();
    }

    public void showStatus(String message, boolean isDone) {
        statusBanner.setText(message);
        statusBanner.setStyle(isDone
                ? "-fx-background-color: #2e6f40; -fx-text-fill: #ffffff; -fx-background-radius: 4;"
                : "-fx-background-color: #950606; -fx-text-fill: #ffffff; -fx-background-radius: 4;");
        statusBanner.setVisible(true);
        statusBanner.setManaged(true);
        bannerTimer.playFromStart();   // restarts the 3s countdown if a banner is there
    }

    // TODO: reordering of features (important)
}
