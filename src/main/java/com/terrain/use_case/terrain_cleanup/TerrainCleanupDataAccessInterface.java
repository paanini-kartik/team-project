package com.terrain.use_case.terrain_cleanup;

import com.terrain.entity.model.TerrainMap;

/**
 * What the terrain cleanup use case needs from storage. Implemented in data_access.
 * This might end up being removed if inputdata later contains the terrainmap and the current terrain in question
 * is kept in memory
 */
public interface TerrainCleanupDataAccessInterface {

    /** @return true if a terrain has been generated and can be cleaned up */
    boolean hasTerrain();

    /** @return the current terrain; only call this when hasTerrain() is true */
    TerrainMap getTerrain();
}
