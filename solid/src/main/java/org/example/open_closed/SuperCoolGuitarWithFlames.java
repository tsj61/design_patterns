package org.example.open_closed;

import java.util.Objects;

public class SuperCoolGuitarWithFlames  extends Guitar {
    private String flameColor;

    public String getFlameColor() {
        return flameColor;
    }

    public void setFlameColor(String flameColor) {
        this.flameColor = flameColor;
    }

    public SuperCoolGuitarWithFlames() {
    }

    public SuperCoolGuitarWithFlames(String make, String model, int volume, String flameColor) {
        super(make, model, volume);
        this.flameColor = flameColor;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        SuperCoolGuitarWithFlames that = (SuperCoolGuitarWithFlames) o;
        return Objects.equals(flameColor, that.flameColor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), flameColor);
    }
}
