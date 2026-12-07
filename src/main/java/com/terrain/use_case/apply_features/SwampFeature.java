package com.terrain.use_case.apply_features;

import java.util.Random;

import com.terrain.entity.model.TerrainMap;
import com.terrain.entity.model.TileType;
import com.terrain.entity.model.feature.parameter.CoordinateParameter;

public class SwampFeature extends Feature implements BlobShaped {
    private final BlobParameters blobParameters = createBlobParameters(); // implements BlobShaped so needs these too
    private final CoordinateParameter location;

    public SwampFeature(int x, int y) {
        this.location = coordinate("Location", x, y);
    }

    public SwampFeature() {
        this.location = coordinate("Location", 0, 0);
    }

    @Override
    public String getName() {
        return "Swamp";
    }

    @Override
    public BlobParameters getBlobParameters() {
        return blobParameters;
    }

    @Override
    public void apply(TerrainMap map, Random random) {
        double radius = blobParameters.radius.getValue();
        double noiseAmplitude = blobParameters.noiseAmplitude.getValue();
        double noiseScale = blobParameters.noiseScale.getValue();
        double blobIntensity = 1.0;

        ApplyContext applyContext = new ApplyContext(new BlobApplyStrategy());

        applyContext.useStrategy(radius, location.getX(), location.getY(), map,
                noiseAmplitude * blobIntensity, noiseScale, random, TileType.SWAMP, 0);
    }
}
