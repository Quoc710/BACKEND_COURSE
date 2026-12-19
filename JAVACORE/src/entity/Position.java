package entity;

import enums.PositionName;

public class Position {
    public int id;
    public PositionName name;

    public Position() {
    }

    public Position(int id, PositionName name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Position{id=" + id + ", name=" + name + "}";
    }
}
