package com.terrain.use_case.apply_features;

import java.util.Random;

import com.terrain.entity.model.TerrainMap;
import com.terrain.entity.model.TileType;

import de.articdive.jnoise.core.api.functions.Interpolation;
import de.articdive.jnoise.generators.noise_parameters.fade_functions.FadeFunction;
import de.articdive.jnoise.modules.octavation.fractal_functions.FractalFunction;
import de.articdive.jnoise.pipeline.JNoise;

public class MountainApplyStrategy implements ApplyStrategy {
    @Override
    public void execute(double radius, double centerX, double centerY, TerrainMap map, double amplitude,
                        double scale, Random random, TileType tileType, double height) {
        JNoise noise = octavedNoise(random, scale);
        for (int x = 0; x < map.getWidth(); x++) {
            for (int y = 0; y < map.getHeight(); y++) {
                if (distance(x, y, centerX, centerY) < radius) {
                    double noiseValue = noise.evaluateNoise(x, y);
                    double distance = distance(x, y, centerX, centerY);
                    double reductionFactor = (1 - distance / radius);
                    map.getTile(x, y).increaseElevation(
                            (noiseValue + 1) * height * reductionFactor * (amplitude / 100));
                }
            }
        }
    }

    // simple perlin noise map
    private JNoise octavedNoise(Random random, double scale) {
        JNoise multiFreqNoise = JNoise.newBuilder()
                .perlin(random.nextInt() * 17, Interpolation.COSINE, FadeFunction.QUINTIC_POLY)
                .scale(scale) // Starting (lowest) frequency
                .octavate(
                    3,                  // Octaves: number of frequency layers to combine
                    0.5,                // Persistence: how much amplitude each higher frequency keeps
                    2.0,                // Lacunarity: how much the frequency multiplies per octave
                    FractalFunction.FBM, // Fractal combination method
                    false               // Whether to normalize output strictly
                )
                .build();
        return multiFreqNoise;
    }

    public double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow((x1 - x2), 2) + Math.pow((y1 - y2), 2));
    }
}
