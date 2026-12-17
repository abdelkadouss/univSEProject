package app.log;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import app.database.Database;

/**
 * Log - record the instructions
 */
public class Log {
  private static Log instence;

  private static String sql = """
      CREATE TABLE IF NOT EXISTS log (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        action TEXT NOT NULL,
        details TEXT
        )
      """;

  private final Database database;

  private Log(Database database) throws SQLException {
    this.database = database;

    init();
  }

  public static Log getInstence(Database database) throws SQLException {
    if (instence == null) {
      instence = new Log(database);
    }

    return instence;
  }

  private void init() throws SQLException {
    this.database.connection.createStatement().execute(sql);
  }

  public void log(String action, String details) throws SQLException {
    if (details != null)
      this.database.connection.createStatement()
          .execute("INSERT INTO log (action, details) VALUES (\"" + action + "\", \"" + details + "\")");
    else
      this.database.connection.createStatement()
          .execute("INSERT INTO log (action) VALUES (\"" + action + "\")");
  }

  public List<LogModel> getLogRegester() throws SQLException {
    List<LogModel> out = new ArrayList<LogModel>();

    PreparedStatement statement = this.database.connection.prepareStatement("SELECT * FROM log");

    ResultSet data = statement.executeQuery();

    while (data.next()) {
      out.add(parseResultSet(data));
    }

    return out;
  }

  private LogModel parseResultSet(ResultSet data) throws SQLException {
    return new LogModel(
        data.getInt("id"),
        data.getString("action"),
        data.getString("details"));
  }
}
