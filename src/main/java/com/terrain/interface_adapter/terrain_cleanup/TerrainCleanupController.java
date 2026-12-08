package com.terrain.interface_adapter.terrain_cleanup;

import com.terrain.use_case.terrain_cleanup.TerrainCleanupInputBoundary;
import com.terrain.use_case.terrain_cleanup.TerrainCleanupInputData;

/**
 * Controller for the terrain cleanup use case. (May not be used if clean up is exclusively called by other controllers)
 */
public class TerrainCleanupController {
    private final TerrainCleanupInputBoundary terrainCleanupInteractor;

    public TerrainCleanupController(TerrainCleanupInputBoundary terrainCleanupInteractor) {
        this.terrainCleanupInteractor = terrainCleanupInteractor;
    }

    /**
     * Runs the terrain cleanup use case.
     *
     * @param seaLevel elevation at or below which tiles are water
     * @param treeLine elevation above which trees are not allowed
     * @param snowLine elevation above which tiles are snow
     * @param swampLine elevation at and above which swamps are not allowed
     * @param islandMode whether the world is an island, so water below sea level is ocean
     */
    public void execute(double seaLevel, double treeLine, double snowLine, double swampLine, boolean islandMode) {
        TerrainCleanupInputData inputData = new TerrainCleanupInputData(seaLevel, treeLine, snowLine, swampLine,
                islandMode);
        terrainCleanupInteractor.execute(inputData);
    }
}
