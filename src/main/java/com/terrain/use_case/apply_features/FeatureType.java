package com.terrain.use_case.apply_features;

import java.util.function.BiFunction;

// The list of available features, used to fill the dropdown and to create new instances.
public enum FeatureType {
    MOUNTAIN(MountainFeature::new),
    RIVER(RiverFeature::new),
    FOREST(ForestFeature::new),
    DESERT(DesertFeature::new),
    LAKE(LakeFeature::new),
    SWAMP(SwampFeature::new),
    MESA(MesaFeature::new),
    SAVANNAH(SavannahFeature::new);
    // `MountainFeature::new` is a shortcut for `() -> new MountainFeature()`, which just makes a new instance of the
    // feature. This is a "factory" that we can call to create new instances of the feature. We do this so that we can
    // have a kind of dropdown menu of features, and we can add new features without having to change the code that
    // creates them.

    // We would use it like: `Feature mountain = FeatureType.MOUNTAIN.create()` to create a new instance of the
    // MountainFeature.

    private final BiFunction<Integer, Integer, Feature> factory;

    FeatureType(BiFunction<Integer, Integer, Feature> factory) {
        this.factory = factory;
    }

    public Feature create(int x, int y) {
        return factory.apply(x, y);
    }
}
