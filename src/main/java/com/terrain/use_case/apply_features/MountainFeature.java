package com.terrain.use_case.apply_features;

import java.util.Random;

import com.terrain.entity.model.TerrainMap;
import com.terrain.entity.model.TileType;
import com.terrain.entity.model.feature.parameter.CoordinateParameter;
import com.terrain.entity.model.feature.parameter.NumberParameter;

public class MountainFeature extends Feature implements BlobShaped {
    private final NumberParameter height = number("Height", 100, 1, 1000);
    private final CoordinateParameter location;
    private final BlobParameters blobParameters = createBlobParameters(); 

    public MountainFeature(int x, int y) {
        this.location = coordinate("Location", x, y);
    }

    public MountainFeature() {
        this.location = coordinate("Location", 0, 0);
    }

    @Override
    public String getName() {
        return "Mountain";
    }

    @Override
    public BlobParameters getBlobParameters() {
        return blobParameters;
    }

    @Override
    public void apply(TerrainMap map, Random random) {
        // this is how the parameters are accessed
        double h = height.getValue();
        double radius = blobParameters.radius.getValue();
        double noiseAmplitude = blobParameters.noiseAmplitude.getValue();
        double noiseScale = blobParameters.noiseScale.getValue();
        double blobIntensity = 1.0;

        ApplyContext applyContext = new ApplyContext(new MountainApplyStrategy());

        applyContext.useStrategy(radius, location.getX(), location.getY(), map,
                noiseAmplitude * blobIntensity, noiseScale, random, TileType.GRASS, h);
    }
}
