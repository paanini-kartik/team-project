package com.terrain.interface_adapter.save_data;

import com.terrain.entity.model.TerrainMap;
import com.terrain.generation.GenerationSettings;
import com.terrain.use_case.save_data.SaveDataInputBoundary;
import com.terrain.use_case.save_data.SaveDataOutputBoundary;

public class SaveDataPresenter implements SaveDataOutputBoundary {
    private final SaveDataViewModel saveDataViewModel;

    public SaveDataPresenter(SaveDataViewModel saveDataViewModel) {
        this.saveDataViewModel = saveDataViewModel;
    }

    @Override
    public void prepareSaveView(String saveMessage) {
        saveDataViewModel.displayMessage(saveMessage);
        if (saveMessage.equals("File saved successfully")) {
            saveDataViewModel.firePropertyChanged(SaveDataViewModel.LOADED);
        }
    }

    public void prepareLoadView(GenerationSettings settings) {
        if (settings == null) {
            saveDataViewModel.displayMessage("Load failed");
        } else {
            saveDataViewModel.displayMessage("Load success!");
            saveDataViewModel.firePropertyChanged(SaveDataViewModel.LOADED);
        }
    }
}
