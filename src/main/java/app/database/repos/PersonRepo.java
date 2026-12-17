package app.database.repos;

import app.database.Repository;
import app.database.model.Person;
import app.database.Database;
import app.database.TableBuilder;
import app.log.Log;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * PersonRepo - intoruct with the person table
 */
public class PersonRepo extends Repository {
  private static PersonRepo instence;

  private static String sql = new TableBuilder(
      """
          CREATE TABLE IF NOT EXISTS person (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT NOT NULL
            )
          """).sql;

  private PersonRepo(Database database, Log logger) throws SQLException {
    super(database, sql, logger);
  }

  public static PersonRepo getInstence(Database database, Log logger) throws SQLException {
    if (instence == null) {
      instence = new PersonRepo(database, logger);
    }

    return instence;
  }

  public void add(String name) throws SQLException {
    super.database.connection.createStatement().execute("INSERT INTO person (name) VALUES (\"" + name + "\")");
    logger.log("add person", name);
  }

  public Person get(int id) throws SQLException {
    ResultSet data = super.database.connection.createStatement().executeQuery("SELECT * WHERE id = " + id);

    logger.log("read person", String.valueOf(id));

    return new Person(data.getInt("id"), data.getString("name"));
  }

  public List<Person> getAll() throws SQLException {
    List<Person> out = new ArrayList<>();
    PreparedStatement statement = super.database.connection.prepareStatement("SELECT * FROM person");

    ResultSet data = statement.executeQuery();

    while (data.next()) {
      out.add(parseDataSet(data));
    }

    logger.log("read person", "all");

    return out;
  }

  public void delete(int id) throws SQLException {
    super.database.connection.createStatement().execute("DELETE FROM person WHERE id = " + id);

    logger.log("delete person", String.valueOf(id));
  }

  public Person parseDataSet(ResultSet data) throws SQLException {
    return new Person(data.getInt("id"), data.getString("name"));
  }

}
