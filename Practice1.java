package co.istad.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Practice1 {
    public static void main(String[] args) {
        Map<String, Object> map = new HashMap<>();
        map.put("data", "My Data");
        map.put("status", true);
        map.put("message", "Data is retrieved successfully");
        map.put("timestamp", LocalDateTime.now());

        try {
            validateMap(map);
            System.out.println(map);
        } catch (InvalidKeyException e) {
            System.out.println("Invalid data: " + e.getMessage());
        }
    }

    static void validateMap(Map<String, Object> map)
            throws InvalidKeyException {

        Set<String> requiredKeys = Set.of(
                "data",
                "status",
                "message",
                "timestamp"
        );

        if (!map.keySet().equals(requiredKeys)) {
            throw new InvalidKeyException("Invalid or missing key!");
        }
    }
}