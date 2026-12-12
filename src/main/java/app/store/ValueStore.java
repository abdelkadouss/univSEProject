package app.store;

import java.util.Optional;

public interface ValueStore extends AutoCloseable {
    void put(String key, String value);

    Optional<String> get(String key);

    @Override
    void close();
}
