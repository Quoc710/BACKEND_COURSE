package entity;

public class CategoryQuestion {
    public int id;
    public String name;

    public CategoryQuestion() {
    }

    public CategoryQuestion(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "CategoryQuestion{id=" + id + ", name='" + name + "'}";
    }
}
