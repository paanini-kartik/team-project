package com.terrain.use_case.apply_features;

import java.util.Random;

import com.terrain.entity.model.TerrainMap;
import com.terrain.entity.model.TileType;

public class ApplyContext {
    private ApplyStrategy applyStrategy;

    public ApplyContext(ApplyStrategy applyStrategy) {
        this.applyStrategy = applyStrategy;
    }

    public void setApplyStrategy(ApplyStrategy applyStrategy) {
        this.applyStrategy = applyStrategy;
    }

    public void useStrategy(double radius, double centerX, double centerY, TerrainMap map, double amplitude,
                            double scale, Random random, TileType tileType, double height) {
        applyStrategy.execute(radius, centerX, centerY, map, amplitude, scale, random, tileType, height);
    }
}
