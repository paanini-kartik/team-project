package com.terrain.entity.model.feature.parameter;

import java.util.ArrayList;
import java.util.List;

// A parameter for a feature, which can be a number, a coordinate, or a boolean. This is an abstract class that is
// sealed to only allow the three subclasses. Because this is sealed, the compiler flags any switch that misses a type.
public abstract sealed class Parameter permits NumberParameter, CoordinateParameter, BooleanParameter {
    public final String label;
    private final List<Runnable> listeners = new ArrayList<>();

    protected Parameter(String label) {
        this.label = label;
    }

    public void addChangeListener(Runnable listener) {
        listeners.add(listener);
    }

    protected void fireChanged() {
        for (Runnable r : listeners) {
            r.run();
        }
    }
}
