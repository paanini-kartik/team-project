package com.terrain.interface_adapter.save_data;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class SaveDataViewModel {
    public static final String LOADED = "loaded";
    private final PropertyChangeSupport support = new PropertyChangeSupport(this);
    private String message = "";

    public void displayMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void firePropertyChanged(String propertyName) {
        support.firePropertyChange(propertyName, null, this);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
}
