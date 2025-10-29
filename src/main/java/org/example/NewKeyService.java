package org.example;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public class NewKeyService {

    private static final int KEY_LENGTH_LIMIT = 20;
    private final Map<String, String> secretMap = new HashMap<>();

    public String addKeyAndSecret(String key, String secret) {
        validateKey(key);
        Objects.requireNonNull(secret, "secret cannot be null");

        String normalizedKey = normalizeKey(key);
        secretMap.put(normalizedKey, secret);
        return normalizedKey;
    }

    public String getSecretFromKey(String key) {
        validateKey(key);

        String normalizedKey = normalizeKey(key);
        String secret = secretMap.get(normalizedKey);
        if (secret == null) {
            throw new IllegalArgumentException("key not found");
        }
        return secret;
    }

    private void validateKey(String key) {
        Objects.requireNonNull(key, "key cannot be null");
        if (key.isEmpty()) {
            throw new IllegalArgumentException("key cannot be empty");
        }
        if (key.length() > KEY_LENGTH_LIMIT) {
            throw new IllegalArgumentException("key length exceeds " + KEY_LENGTH_LIMIT);
        }
    }

    private String normalizeKey(String key) {
        return key.toLowerCase(Locale.ROOT);
    }
}
