package com.terrain.use_case.save_data;

import com.terrain.generation.GenerationSettings;

public interface SaveDataOutputBoundary {
    void prepareSaveView(String saveMessage);
    void prepareLoadView(GenerationSettings settings);
}
