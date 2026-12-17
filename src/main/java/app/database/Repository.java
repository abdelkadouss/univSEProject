package app.database;

import java.sql.SQLException;
import app.log.Log;

/**
 * Repository - an interface for intoructing with sql tables
 * Project req - builder
 */
public abstract class Repository {
  protected final Database database;
  protected final String tableSql;
  protected final Log logger;

  public Repository(Database database, String tableSql, Log logger) throws SQLException {
    this.database = database;
    this.tableSql = tableSql;
    this.logger = logger;
    init();
  }

  private void init() throws SQLException {
    this.database.statement.execute(this.tableSql);
    logger.log("init", "make the sql table");
  }

}
