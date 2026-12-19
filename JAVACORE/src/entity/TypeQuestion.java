package entity;

import enums.TypeName;

public class TypeQuestion {
    public int id;
    public TypeName name;

    public TypeQuestion() {
    }

    public TypeQuestion(int id, TypeName name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "TypeQuestion{id=" + id + ", name=" + name + "}";
    }
}
