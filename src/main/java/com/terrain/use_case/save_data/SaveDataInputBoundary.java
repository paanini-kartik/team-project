package com.terrain.use_case.save_data;

import com.terrain.use_case.apply_features.GenerationSettings;

import java.io.File;

// input boundary for save data use case
public interface SaveDataInputBoundary {
    /**
     * Executes the save map use case.
     *
     * @param file the file to save the map to
     */
    void save(File file);

    /**
     * Executes the load map use case.
     *
     * @param oldSettings the settings of the old map, to be overwritten by loaded one
     * @param file the file to load the map from
     */
    void load(GenerationSettings oldSettings, File file);
}
