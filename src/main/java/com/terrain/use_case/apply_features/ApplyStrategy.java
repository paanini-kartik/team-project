package com.terrain.use_case.apply_features;
import java.util.Random;

import com.terrain.entity.model.TerrainMap;
import com.terrain.entity.model.TileType;

public interface ApplyStrategy {
    void execute(double radius, double centerX, double centerY, TerrainMap map, double amplitude, double scale,
                 Random random, TileType tileType, double height);
}
