package app.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Database - the database interface
 * Project req - singleton
 */
public class Database {
  private static final String DATABASE_FILE_PATH = "/tmp/.univ.database.db";
  private static Database instence;

  public final Connection connection;
  public final Statement statement;

  private Database() throws SQLException {
    this.connection = DriverManager.getConnection("jdbc:sqlite:" + DATABASE_FILE_PATH);
    this.statement = this.connection.createStatement();
  }

  public static Database getInstence() throws SQLException {
    if (instence == null) {
      instence = new Database();
    }

    return instence;
  }
}
