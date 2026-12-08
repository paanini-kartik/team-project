package com.terrain.use_case.apply_features;


public interface ApplyFeaturesInputBoundary {

    Feature addFeature(FeatureType type, int x, int y);

    void removeFeature(Feature feature);

    void moveFeature(Feature feature, int newIndex);

    void updateMapSize();
}
