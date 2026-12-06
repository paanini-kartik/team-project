package com.terrain.use_case.apply_features;

// A feature with per-instance blob parameters. Tile generation will be defined separately.
public interface BlobShaped {
    BlobParameters getBlobParameters();
}
