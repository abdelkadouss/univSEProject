package app.database.repos;

import app.database.Repository;
import app.database.model.Account;
import app.database.Database;
import app.database.TableBuilder;
import app.log.Log;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * AccountRepo - intoruct with the account table
 */
public class AccountRepo extends Repository {
  private static AccountRepo instence;

  private static String sql = new TableBuilder(
      """
          CREATE TABLE IF NOT EXISTS account (
              id INTEGER PRIMARY KEY AUTOINCREMENT,
              address TEXT NOT NULL,
              person INTEGER NOT NULL,
              permission_string TEXT DEFAULT \"000000\",
              state INTEGER DEFAULT 0 CHECK(state >= 0 AND state <= 3),
              FOREIGN KEY(person) REFERENCES person(id)
              )
          """).sql;

  private AccountRepo(Database database, Log logger) throws SQLException {
    super(database, sql, logger);
  }

  public static AccountRepo getInstence(Database database, Log logger) throws SQLException {
    if (instence == null) {
      instence = new AccountRepo(database, logger);
    }

    return instence;
  }

  public void add(String address, int person, String permissionString, int state) throws SQLException {
    PreparedStatement statement = super.database.connection
        .prepareStatement("INSERT INTO account (address, person, permission_string, state) VALUES (?, ?, ?, ?)");

    statement.setString(1, address);
    statement.setInt(2, person);
    statement.setString(3, permissionString);
    statement.setInt(4, state);

    statement.execute();

    logger.log("add account", "for person with id = " + String.valueOf(person));
  }

  public Account get(int id) throws SQLException {
    ResultSet data = super.database.connection.createStatement().executeQuery("SELECT * FROM account WHERE id = " + id);

    logger.log("read account", String.valueOf(id));

    return parseDataSet(data);
  }

  public List<Account> getAll() throws SQLException {
    List<Account> out = new ArrayList<>();
    PreparedStatement statement = super.database.connection.prepareStatement("SELECT * FROM account");

    ResultSet data = statement.executeQuery();

    while (data.next()) {
      out.add(parseDataSet(data));
    }

    logger.log("read account", "all");

    return out;
  }

  public void delete(int id) throws SQLException {
    super.database.connection.createStatement().execute("DELETE FROM account WHERE id = " + id);

    logger.log("delete account", String.valueOf(id));
  }

  public Account parseDataSet(ResultSet data) throws SQLException {
    return new Account(data.getInt("id"), data.getString("address"), data.getInt("person"),
        data.getString("permission_string"), data.getInt("state"));
  }

}
