package app.database.model;

/**
 * Person - person model
 */
public class Person {
  public final int id;
  public final String name;

  public Person(int id, String name) {
    this.id = id;
    this.name = name;
  }

  @Override
  public String toString() {
    return "Person(id=" + id + ", name=" + name + ")";
  }

  public void display() {
    System.out.println(this);
  }
}
