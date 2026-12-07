package com.terrain.use_case.terrain_cleanup;

/**
 * The thresholds supplied for the cleanup pass (from the user or the world settings).
 * The terrain itself is not passed in; the interactor reads it through the data access interface.
 */
public class TerrainCleanupInputData {
    private final double seaLevel;
    private final double treeLine;
    // This is most likely to be kept, cause it'll be the elevation after which we'll start to add snow
    private final double snowLine;
    // decides whether water below sea level is ocean or freshwater
    private final boolean islandMode;

    public TerrainCleanupInputData(double seaLevel, double treeLine, double snowLine, boolean islandMode) {
        this.seaLevel = seaLevel;
        this.treeLine = treeLine;
        this.snowLine = snowLine;
        this.islandMode = islandMode;
    }

    public double getSeaLevel() {
        return seaLevel;
    }

    public double getTreeLine() {
        return treeLine;
    }

    public double getSnowLine() {
        return snowLine;
    }

    public boolean isIslandMode() {
        return islandMode;
    }
}
