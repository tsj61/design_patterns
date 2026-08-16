package org.example.open_closed;

import java.util.Objects;

public class Guitar {
    private String make;
    private String model;
    private int volume;

    public Guitar() {
    }

    public Guitar(String make, String model, int volume) {
        this.make = make;
        this.model = model;
        this.volume = volume;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Guitar guitar = (Guitar) o;
        return volume == guitar.volume &&
                Objects.equals(make, guitar.make) &&
                Objects.equals(model, guitar.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(make, model, volume);
    }
}
