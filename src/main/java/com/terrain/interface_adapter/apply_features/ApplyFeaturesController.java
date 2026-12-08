package com.terrain.interface_adapter.apply_features;

import com.terrain.use_case.apply_features.ApplyFeaturesInputBoundary;
import com.terrain.use_case.apply_features.Feature;
import com.terrain.use_case.apply_features.FeatureType;

public class ApplyFeaturesController {
    private final ApplyFeaturesInputBoundary applyFeaturesInteractor;

    public ApplyFeaturesController(ApplyFeaturesInputBoundary applyFeaturesInteractor) {
        this.applyFeaturesInteractor = applyFeaturesInteractor;
    }

    // "Add feature" button.
    public Feature onNewFeature(FeatureType type, int x, int y) {
        return applyFeaturesInteractor.addFeature(type, x, y);
    }

    public void onRemoveFeature(Feature feature) {
        applyFeaturesInteractor.removeFeature(feature);
    }

    // Called when a feature is dragged to a new position in the list
    public void onMoveFeature(Feature feature, int newIndex) {
        applyFeaturesInteractor.moveFeature(feature, newIndex);
    }

    // Call after the world dimensions change.
    public void onWorldSizeChanged() {
        applyFeaturesInteractor.updateMapSize();
    }
}
