package com.terrain.use_case.apply_features;

// self-explanatory but implements input/output boundaries for the apply features use case
public class ApplyFeaturesInteractor implements ApplyFeaturesInputBoundary {
    private final GenerationSettings settings;
    private final ApplyFeaturesOutputBoundary presenter;

    public ApplyFeaturesInteractor(GenerationSettings settings, ApplyFeaturesOutputBoundary presenter) {
        this.settings = settings;
        this.presenter = presenter;
    }

    @Override
    public Feature addFeature(FeatureType type, int x, int y) {
        Feature feature = settings.addFeature(type, x, y); // just pass type
        feature.setMapSize(settings.world.mapWidth(), settings.world.mapHeight());
        feature.setPosition(x, y);
        presenter.prepareFeatureAddedView(new ApplyFeaturesOutputData(feature));
        return feature;
    }

    // handled elsewhere
    @Override
    public void removeFeature(Feature feature) {
        settings.removeFeature(feature);
    }

    @Override
    public void moveFeature(Feature feature, int newIndex) {
        settings.moveFeature(feature, newIndex);
    }

    // so that features can know the map size, which is needed for some features (like rivers)
    @Override
    public void updateMapSize() {
        settings.features.forEach(feature -> feature.setMapSize(settings.world.mapWidth(), settings.world.mapHeight()));
    }
}
