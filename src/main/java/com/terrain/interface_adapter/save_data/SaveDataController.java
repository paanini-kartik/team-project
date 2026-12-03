package com.terrain.interface_adapter.save_data;

import com.terrain.data_access.InMemoryTerrainDataAccess;
import com.terrain.entity.model.TerrainMap;
import com.terrain.entity.model.feature.FeatureType;
import com.terrain.generation.GenerationSettings;
import com.terrain.generation.TerrainGenerator;
import com.terrain.use_case.save_data.SaveDataInputBoundary;
import com.terrain.use_case.save_data.SaveDataOutputBoundary;

import java.io.File;

public class SaveDataController {
    private final SaveDataInputBoundary saveDataInteractor;
    private final GenerationSettings settings;

    public SaveDataController(SaveDataInputBoundary saveDataInteractor, GenerationSettings settings) {
        this.saveDataInteractor = saveDataInteractor;
        this.settings = settings;
    }

    public void onSave(File file) {
        saveDataInteractor.save(settings, file);
    }

    public void onLoad(File file) {
        saveDataInteractor.load(settings, file);
    }
}
