package cloneposition.ui_objects;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class Clone {
    private float xCoordinate;
    private float yCoordinate;
    private PropertyChangeSupport position;

    public Clone() {
        position = new PropertyChangeSupport(this);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        position.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        position.removePropertyChangeListener(listener);
    }

    public void setXCoordinate(float x) {
        float oldX = this.xCoordinate;
        this.xCoordinate = x;
        position.firePropertyChange("xCoordinate", oldX, x);
    }

    public void setYCoordinate(float y) {
        float oldY = this.yCoordinate;
        this.yCoordinate = y;
        position.firePropertyChange("yCoordinate", oldY, y);
    }

    public float getXCoordinate() {
        return this.xCoordinate;
    }

    public float getYCoordinate() {
        return this.yCoordinate;
    }

}
