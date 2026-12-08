package com.terrain.view;

import java.io.File;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import java.util.random.RandomGenerator;

import com.terrain.entity.model.WorldSetting;
import com.terrain.use_case.apply_features.Feature;
import com.terrain.use_case.apply_features.FeatureType;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Window;

// A panel that displays the settings for the terrain generator, including the world size and the list of features.
// This setup allows us to keep all toolkit code out of the model, and to keep the model code free of any toolkit
// dependencies. Basically, if we change toolkit, we only have to change this file, the MapView and MainView files,
// and the rest of the code is unaffected

public class SettingsPanel extends VBox {
    private final VBox worldHolder = new VBox();
    private final VBox featureList = new VBox(8);
    private final ComboBox<FeatureType> typeDropdown = new ComboBox<>();
    private ParameterSection islandSettingsSection;
    private final TextField seedField = new TextField();

    // a consumer is a function that takes one argument and returns nothing. used to pass the controller's onAddFeature
    // and onRemoveFeature methods such that they can be called whenever.
    private Consumer<FeatureType> onAddFeature = type -> {
    };
    private Consumer<Feature> onRemoveFeature = feature -> {
    };
    private BiConsumer<Feature, Integer> onMoveFeature = (feature, index) -> {
    };
    private ParameterSection draggedSection;
    private static final String DROP_ABOVE = "-fx-border-color: #3b82f6 transparent transparent transparent;"
            + " -fx-border-width: 3 0 0 0;";
    private static final String DROP_BELOW = "-fx-border-color: transparent transparent #3b82f6 transparent;"
            + " -fx-border-width: 0 0 3 0;";
    private Consumer<File> onSave = file -> {
    };
    private Consumer<File> onLoad = file -> {
    };
    private LongConsumer onSeedChanged = seed -> {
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
    private final Label selectedLocation = new Label();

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

        seedField.setTextFormatter(new TextFormatter<String>(change ->
                change.getControlNewText().matches("-?\\d{0,19}") ? change : null));
        seedField.setPromptText("Seed");

        seedField.textProperty().addListener((obs, oldText, newText) -> {
            try {
                onSeedChanged.accept(Long.parseLong(newText));
            } catch (NumberFormatException ex) {
                // empty or just "-": ignore until it's a valid number
            }
        });

        Button randomButton = new Button("🎲");
        randomButton.setOnAction(e -> setSeed(RandomGenerator.getDefault().nextLong()));

        HBox seedRow = new HBox(8, new Label("Seed"), seedField, randomButton);
        HBox.setHgrow(seedField, Priority.ALWAYS);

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
        cleanupStatus.setMinHeight(Region.USE_PREF_SIZE);

        Button saveButton = new Button("Save");
        saveButton.setOnAction(e -> {
            File file = chooseFile(true);
            if (file != null) {
                onSave.accept(file);
            }
        });
        Button loadButton = new Button("Load");
        loadButton.setOnAction(e -> {
            File file = chooseFile(false);
            if (file != null) {
                onLoad.accept(file);
            }
        });
        HBox fileRow = new HBox(8, saveButton, loadButton);

        getChildren().addAll(title, addRow, seedRow, scroll, generateButton, cleanupButton, cleanupStatus,
                selectedLocation, fileRow);
    }

    // asks the user for a terrain file to save to or load from; null if they cancel
    private File chooseFile(boolean save) {
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Terrain map (*.tmap)", "*.tmap"));
        Window window = getScene().getWindow();
        return save ? chooser.showSaveDialog(window) : chooser.showOpenDialog(window);
    }

    // call the terrain cleanup controller when "Clean up" is pressed
    public void setOnCleanup(Runnable onCleanup) {
        this.onCleanup = onCleanup;
    }

    // shows a short message about the last cleanup under the button
    public void setCleanupStatus(String message) {
        cleanupStatus.setText(message);
    }

    // shows the tile the user last clicked on the map
    public void setSelectedLocation(int x, int y) {
        selectedLocation.setText("Selected tile: (" + x + ", " + y + ")");
    }

    // call controller's onAddFeature when "Add feature" is pressed, passing the selected type
    public void setOnAddFeature(Consumer<FeatureType> onAddFeature) {
        this.onAddFeature = onAddFeature;
    }

    public void setOnRemoveFeature(Consumer<Feature> onRemoveFeature) {
        this.onRemoveFeature = onRemoveFeature;
    }

    // called with the feature and its new index after the user drags it to a new position
    public void setOnMoveFeature(BiConsumer<Feature, Integer> onMoveFeature) {
        this.onMoveFeature = onMoveFeature;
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

    public void setOnSeedChanged(LongConsumer onSeedChanged) {
        this.onSeedChanged = onSeedChanged;
    }

    // shows a seed in the field
    public void setSeed(long seed) {
        seedField.setText(Long.toString(seed));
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

    // create section for feature, add to the list, and enable dragging to reorder and x button to remove
    public void addFeatureSection(Feature feature) {
        ParameterSection section = new ParameterSection(feature.getName(), feature, () -> {
        }, s -> {
            featureList.getChildren().remove(s);
            onRemoveFeature.accept(feature);
        });
        section.setUserData(feature);
        enableDragging(section);
        featureList.getChildren().add(section);
    }

    // features can only be reordered among themselves: the world/island sections live in a separate holder above
    // the feature list, so nothing can be dragged onto or above them.
    private void enableDragging(ParameterSection section) {
        // when the user starts dragging, we store the section being dragged so we can move it later
        section.getDragHandle().setOnDragDetected(e -> {
            Dragboard board = section.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString("feature");
            board.setContent(content);
            board.setDragView(section.snapshot(null, null));
            draggedSection = section;
            e.consume();
        });

        // when the user drags over a section, we highlight it and accept the drop if it's not the same section
        section.setOnDragOver(e -> {
            if (draggedSection != null && draggedSection != section) {
                e.acceptTransferModes(TransferMode.MOVE);
                boolean below = e.getY() > section.getHeight() / 2;
                section.setStyle(below ? DROP_BELOW : DROP_ABOVE);
            }
            e.consume();
        });

        // when the user drags out of a section, we remove the highlight
        section.setOnDragExited(e -> section.setStyle(""));

        // when the user drops a section, we move the dragged section to the new position and clear the highlight
        section.setOnDragDropped(e -> {
            section.setStyle("");
            boolean done = false;
            if (draggedSection != null && draggedSection != section) {
                int target = featureList.getChildren().indexOf(section) + (e.getY() > section.getHeight() / 2 ? 1 : 0);
                moveSection(draggedSection, target);
                done = true;
            }
            e.setDropCompleted(done);
            e.consume();
        });

        // when the user releases the mouse, we clear the dragged section
        section.setOnDragDone(e -> draggedSection = null);
    }

    // targetIndex is an index in the list before the dragged section is removed
    private void moveSection(ParameterSection dragged, int targetIndex) {
        int from = featureList.getChildren().indexOf(dragged);
        int to = from < targetIndex ? targetIndex - 1 : targetIndex;
        if (from < 0 || from == to) {
            return;
        }
        featureList.getChildren().remove(dragged);
        featureList.getChildren().add(to, dragged);
        onMoveFeature.accept((Feature) dragged.getUserData(), to);
    }

    public void refresh(WorldSetting world, List<Feature> features) {
        setWorldSettings(world);
        featureList.getChildren().clear();
        for (Feature f : features) {
            addFeatureSection(f);
        }
    }
}
