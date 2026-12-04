package com.terrain.use_case.apply_features;


public interface ApplyFeaturesInputBoundary {

    void addFeature(FeatureType type, int x, int y);

    void removeFeature(Feature feature);

    void updateMapSize();
}
