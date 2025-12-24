package co.istad.exception;

import java.security.InvalidKeyException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Practice1 {
    public static void main(String[] args) {
        try {
            Map<String, Object> map = new HashMap<>();
            map.put("data", "My data");
            map.put("status", true);
            map.put("message", "Data is retrieved successfully");
            map.put("timestamp", LocalDateTime.now());

            Set<String> requiredKeys = Set.of( "data", "status", "message", "timestamp" );

            if (map.size() != 4 || !map.keySet().equals(requiredKeys)) {
                throw new InvalidKeyException("Error: Check your map again.");
            }

            Set<Object> uniqueValues = new HashSet<>(map.values());
            if (uniqueValues.size() < map.size()) {
                throw new InvalidKeyException("Error: Map contains duplicate data values.");
            }

            System.out.println("Successfully! : " + map);

        } catch (InvalidKeyException e) {

            System.out.println("Unsuccessfully! : " + e.getMessage());
        }
    }
}
