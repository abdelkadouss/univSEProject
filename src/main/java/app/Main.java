package app;

import java.sql.SQLException;

import app.database.Database;
import app.database.model.Account;
import app.database.model.Person;
import app.database.repos.*;
import app.log.Log;
import app.log.LogModel;

enum SubCommandOptions {
  Person,
  Account
}

public class Main {
  private static Log logger;
  private static Database database;
  private static PersonRepo personRepo;
  private static AccountRepo accountRepo;

  public static void main(String[] args) {
    try {
      database = Database.getInstence();
      logger = Log.getInstence(database);
      personRepo = PersonRepo.getInstence(database, logger);
      accountRepo = AccountRepo.getInstence(database, logger);

      switch (String.join(" ", java.util.Arrays.copyOf(args, Math.min(args.length, 2)))) {
        case "log" -> log();
        case "list person" -> {
          for (Person person : personRepo.getAll())
            System.out.println(person);
        }
        case "list account" -> {
          for (Account account : accountRepo.getAll())
            System.out.println(account);
        }
        case "add person" -> {
          if (args.length != 3)
            printHelp();
          else
            addPerson(args[2]);
        }
        case "add account" -> {
          if (args.length != 6)
            printHelp();
          else
            addAcount(args[2], Integer.parseInt(args[3]), args[4], Integer.parseInt(args[5]));
        }
        default -> printHelp();
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  private static void printHelp() {
    System.out.println(
        """
            usege: univ <command> <args>

            COMMANDS:
              list person # view all the persons
              list account # view all the acounts details
              add person <name> # add new person
              add account <address> <person_id> <permisstion_string> <state_key> # add new person
              log # view the log regester
            """);
  }

  private static void log() throws SQLException {
    for (LogModel line : logger.getLogRegester())
      System.out.println(line);

  }

  private static void list(SubCommandOptions option) throws SQLException {
    if (option == SubCommandOptions.Person) {
      for (Person person : personRepo.getAll()) {
        System.out.println(person);
      }
    } else {
      for (Account account : accountRepo.getAll()) {
        System.out.println(account);
      }
    }
  }

  private static void addAcount(String address, int person, String permissionString, int state) throws SQLException {
    accountRepo.add(address, person, permissionString, state);
  }

  private static void addPerson(String name) throws SQLException {
    personRepo.add(name);
  }
}
