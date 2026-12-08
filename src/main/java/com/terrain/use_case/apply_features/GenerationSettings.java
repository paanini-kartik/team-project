package com.terrain.use_case.apply_features;

import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

import com.terrain.entity.model.WorldSetting;

// Everything the user controls: seed, world settings, and the ordered list of features.
public class GenerationSettings {
    public long seed = RandomGenerator.getDefault().nextLong(); // random unless the user sets one
    public final WorldSetting world = new WorldSetting();
    public final List<Feature> features = new ArrayList<>();

    // Backs the "new feature" button.
    public Feature addFeature(FeatureType type, int x, int y) {
        Feature feature = type.create(x, y);
        features.add(feature);
        return feature;
    }

    public void removeFeature(Feature feature) {
        features.remove(feature);
    }

    public void replaceWith(GenerationSettings other) {
        this.seed = other.seed;
        world.copyValuesFrom(other.world);
        world.island.copyValuesFrom(other.world.island);
        features.clear();
        features.addAll(other.features);
    }

    // Moves a feature so it ends up at newIndex in the list (clamped to the valid range).
    public void moveFeature(Feature feature, int newIndex) {
        if (!features.remove(feature)) {
            return;
        }
        features.add(Math.max(0, Math.min(newIndex, features.size())), feature);
    }
}
