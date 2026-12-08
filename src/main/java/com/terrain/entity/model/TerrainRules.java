package com.terrain.entity.model;

/**
 * Realism rules for a finished terrain: which type a tile should end up as, and where trees may grow.
 * A tile keeps the type a feature gave it unless that type breaks a rule. Tiles with no feature type
 * (the generator's GRASS or OCEAN) fall back to elevation bands, from low to high: sea (OCEAN or WATER), SAND, GRASS,
 * STONE (at or above the tree line), SNOW (at or above the snow line).
 * TO BE EDITED A GOOD AMOUNT
 * Note that if it is decided to be multiple tiletypes per tile, final typing will need to resolve between them
 * (so have that logic)
 */
public class TerrainRules {
    /** How far above sea level the sand extends. */
    // TODO decide if this should be a parameter instead (also need to make sure this stays adjacent to river)
    public static final double SAND_HEIGHT = 2.0;

    /** Default tree line, used until the user picks one. */
    public static final double DEFAULT_TREE_LINE = 170;

    /** Default snow line, used until the user picks one. */
    public static final double DEFAULT_SNOW_LINE = 195;

    /** Default swamp line, used until the user picks one. */
    public static final double DEFAULT_SWAMP_LINE = 100;

    private final double seaLevel;
    private final double treeLine;
    private final double snowLine;
    private final double swampLine;
    private final TileType seaType; // what anything at or below sea level becomes (OCEAN or WATER)

    /**
     * Builds the rules for a world. On an island, everything at or below sea level becomes OCEAN, including
     * tiles a feature (forest, lake, river mouth, ...) painted over; otherwise it becomes freshwater (WATER).
     */
    public TerrainRules(double seaLevel, double treeLine, double snowLine, double swampLine, boolean islandMode) {
        this.seaLevel = seaLevel;
        this.treeLine = treeLine;
        this.snowLine = snowLine;
        this.swampLine = swampLine;
        this.seaType = islandMode ? TileType.OCEAN : TileType.WATER;
    }

    /**
     * Types written by the generator's base pass rather than by a feature, so the rules may replace them.
     * OCEAN only means "below sea level when generated", so a tile raised above sea level (e.g. by a mountain)
     * loses it.
     */
    private static boolean isUnclaimed(TileType type) {
        return type == null || type == TileType.GRASS || type == TileType.OCEAN;
    }

    /** At or below sea level, matching the generator, which only makes land above sea level. */
    public boolean isUnderwater(Tile tile) {
        return tile.getElevation() <= seaLevel;
    }

    public boolean isAboveTreeLine(Tile tile) {
        return tile.getElevation() >= treeLine;
    }

    /** A tile has trees if a feature (e.g. a forest) has marked it as FOREST. */
    public boolean hasTrees(Tile tile) {
        return tile.getType() == TileType.FOREST;
    }

    /** Trees may only grow on dry land between the sand and the tree line. */
    public boolean allowsTrees(Tile tile) {
        double elevation = tile.getElevation();
        return !isUnderwater(tile) && elevation >= seaLevel + SAND_HEIGHT && elevation < treeLine;
    }

    /** A tile is a swamp if a feature has marked it as SWAMP. */
    public boolean hasSwamp(Tile tile) {
        return tile.getType() == TileType.SWAMP;
    }

    /** Swamps are low, wet ground, so they only stay between the sand and the swamp line. */
    public boolean allowsSwamp(Tile tile) {
        double elevation = tile.getElevation();
        return !isUnderwater(tile) && elevation >= seaLevel + SAND_HEIGHT && elevation < swampLine;
    }

    /**
     * The final type of a tile. The existing type is kept unless forbidden by a rule.
     * Priority order (from highest to lowest):
     * 1. At or below sea level is always the sea type (OCEAN or WATER), whatever a feature set there.
     * 2. Feature water (rivers, lakes) above sea level stays WATER.
     * 3. At or above the snow line is SNOW; at or above the tree line is STONE (removes trees there).
     * 4. Trees outside the tree band (i.e. on the beach) fall back to the elevation band.
     * 5. Swamps outside the swamp band (on the beach, or at or above the swamp line) fall back to the elevation
     *    band.
     * 6. MESA follows the same rules as GRASS: SAND near the shore, else it stays MESA.
     * 7. Any other feature type (FOREST, SAND, SWAMP, ...) is kept.
     * 8. Otherwise (GRASS, OCEAN raised above sea level, or no type), the elevation band (SAND near the shore,
     *    else GRASS).
     * Subject to change
     */
    public TileType classify(Tile tile) {
        double elevation = tile.getElevation();
        TileType existingType = tile.getType();

        if (isUnderwater(tile)) {
            return seaType;
        }
        if (existingType == TileType.WATER) {
            return TileType.WATER;
        }
        if (elevation >= snowLine) {
            return TileType.SNOW;
        }
        if (elevation >= treeLine) {
            return TileType.STONE;
        }
        if (hasTrees(tile) && !allowsTrees(tile)) {
            return lowlandBand(elevation, TileType.GRASS);
        }
        if (hasSwamp(tile) && !allowsSwamp(tile)) {
            return lowlandBand(elevation, TileType.GRASS);
        }
        if (existingType == TileType.MESA) {
            return lowlandBand(elevation, TileType.MESA);
        }
        if (!isUnclaimed(existingType)) {
            return existingType;
        }
        return lowlandBand(elevation, TileType.GRASS);
    }

    /**
     * The type of low land: SAND near the shore, otherwise the given land type (GRASS for land with no feature,
     * or a grass-like feature type such as MESA).
     */
    private TileType lowlandBand(double elevation, TileType landType) {
        if (elevation < seaLevel + SAND_HEIGHT) {
            return TileType.SAND;
        }
        return landType;
    }
}
