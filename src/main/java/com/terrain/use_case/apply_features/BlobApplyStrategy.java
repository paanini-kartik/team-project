package com.terrain.use_case.apply_features;

import java.util.Random;

import com.terrain.entity.model.TerrainMap;
import com.terrain.entity.model.TileType;

import de.articdive.jnoise.core.api.functions.Interpolation;
import de.articdive.jnoise.generators.noise_parameters.fade_functions.FadeFunction;
import de.articdive.jnoise.pipeline.JNoise;

public class BlobApplyStrategy implements ApplyStrategy {
    @Override
    public void execute(double radius, double centerX, double centerY, TerrainMap map, double amplitude,
                        double scale, Random random, TileType tileType, double height) {
        JNoise noise = noise(random);
        for (int x = 0; x < map.getWidth(); x++) {
            for (int y = 0; y < map.getHeight(); y++) {
                if (isInBlob(x, y, centerX, centerY, radius, amplitude, scale, noise)) {
                    map.getTile(x, y).setType(tileType);
                }
            }
        }
    }

    private boolean isInBlob(double x, double y, double centerX, double centerY, double radius,
                             double noiseAmplitude, double noiseScale, JNoise noise) {
        double scale = 1 / noiseScale;
        double noiseValue = noiseAmplitude * noise.evaluateNoise(x * scale, y * scale);
        double dx = x - centerX;
        double dy = y - centerY;

        return noiseValue + cone(dx, dy, radius) > 0; // noise - cone > 0 means inside the blob
    }

    // simple perlin noise map
    private JNoise noise(Random random) {
        return JNoise.newBuilder()
            .perlin(random.nextInt(),
                    Interpolation.COSINE,
                    FadeFunction.QUINTIC_POLY
            ).build();
    }

    // cone with slope 1, center at (0, 0) and the z-slice through z=0 has radius r
    private static double cone(double x, double y, double r) {
        return -Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2)) + r;
    }
}
