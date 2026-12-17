package app.database.model;

/**
 * Account - account model
 */
public class Account {

  public final int id;
  public final String address;
  public final int personId;
  public final String permissionString;
  public final int state;

  public Account(int id, String address, int personId, String permissionString, int state) {
    this.id = id;
    this.address = address;
    this.personId = personId;
    this.permissionString = permissionString;
    this.state = state;
  }

  @Override
  public String toString() {
    return "Account(id=" + id
        + ", address=" + address
        + ", personId=" + personId
        + ", permissionString=" + permissionString
        + ", state=" + state + ")";
  }

  public void display() {
    System.out.println(this);
  }
}
