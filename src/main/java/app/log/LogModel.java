package app.log;

/**
 * Log - a log statment
 */
public class LogModel {

  public final int id;
  public final String action;
  public final String details;

  public LogModel(int id, String action, String details) {
    this.id = id;
    this.action = action;
    this.details = details;
  }

  @Override
  public String toString() {
    return "#" + id + " [" + this.action + "] " + this.details;
  }
}
