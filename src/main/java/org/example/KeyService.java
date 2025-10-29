package org.example;

import java.util.HashMap;
import java.util.Locale;

public class KeyService {

    HashMap<String, String> map = new HashMap<>();

    public String addKeyAndSecret(String key, String secret) {
        if (key.isEmpty()) {
            throw new IllegalArgumentException("key is empty");
        }
        if (key.length() > 20) {
            throw new IllegalArgumentException("key length exceed 20");
        }
        map.put(key.toLowerCase(Locale.ROOT), secret);
        System.out.println(key);
        return key;
    }


    public String getSecretFromKey(String key) {
        if (key == null) {
            throw new NullPointerException("key is empty");
        }
        if (key.length() > 20 || key.isEmpty()) {
            throw new IllegalArgumentException("key length exceed 20");
        }
        String lowerKey = key.toLowerCase(Locale.ROOT);
        if (!map.containsKey(lowerKey)) {
            throw new IllegalArgumentException("key not found!");
        }
        System.out.println(map.get(lowerKey));
        return map.get(lowerKey);
    }

}
