package app;

import app.store.SqliteValueStore;
import app.store.ValueStore;

public class Main {
    public static void main(String[] args) {
        try (ValueStore store = new SqliteValueStore("app.db")) {
            store.put("greeting", "hello");
            System.out.println(store.get("greeting").orElse("missing"));
        }
    }
}
