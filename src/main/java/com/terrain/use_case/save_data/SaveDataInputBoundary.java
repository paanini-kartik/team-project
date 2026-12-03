package com.terrain.use_case.save_data;

import com.terrain.data_access.InMemoryTerrainDataAccess;
import com.terrain.entity.model.TerrainMap;
import com.terrain.generation.GenerationSettings;
import com.terrain.ui.SettingsPanel;

import java.io.File;
import java.io.IOException;

public interface SaveDataInputBoundary {
    void save(GenerationSettings settings, File file);
    void load(GenerationSettings settings, File file);
}
