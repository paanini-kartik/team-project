package com.terrain.entity.model;

public class TerrainMap {
    private static TerrainMap instance;
    private int width;
    private int height;
    private double maxElevation;
    private double minElevation;
    private Tile[][] tiles;

    public static TerrainMap getInstance() {
        if (instance == null) {
            instance = new TerrainMap();
        }
        return instance;
    }

    private TerrainMap() {
        // starts empty
    }

    // called at the start of each generation
    public void resize(int width, int height) {
        this.width = width;
        this.height = height;
        this.tiles = new Tile[width][height];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                tiles[x][y] = new Tile();
            }
        }
    }

    public boolean tileInBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    public Tile getTile(int x, int y) {
        if (!tileInBounds(x, y)) {
            throw new IndexOutOfBoundsException("Tile coordinates out of bounds: (" + x + ", " + y + ")");
        }
        return tiles[x][y];
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    // deleted getElevationBounds() as it was unused
}
