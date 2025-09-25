package com.example.jsondemo.service;

import com.example.jsondemo.model.InfoData;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import java.util.HashMap;

@Service
public class JsonDemoService {
    
    private final ObjectMapper objectMapper;
    
    public JsonDemoService() {
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Demonstrates deserialization: JSON String -> InfoData POJO
     */
    public InfoData deserializeJson(String jsonString) {
        try {
            System.out.println("=== DESERIALIZATION ===");
            System.out.println("Input JSON: " + jsonString);
            
            InfoData data = objectMapper.readValue(jsonString, InfoData.class);
            
            System.out.println("Deserialized POJO: " + data);
            System.out.println("Known field 'a': " + data.getA());
            System.out.println("Known field 'b': " + data.getB());
            System.out.println("Dynamic properties: " + data.getAdditionalProperties());
            
            return data;
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to deserialize JSON", e);
        }
    }

    /**
     * Demonstrates serialization: InfoData POJO -> JSON String
     */
    public String serializeToJson(InfoData data) {
        try {
            System.out.println("\n=== SERIALIZATION ===");
            System.out.println("Input POJO: " + data);
            
            String jsonString = objectMapper.writeValueAsString(data);
            
            System.out.println("Serialized JSON: " + jsonString);
            
            return jsonString;
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize to JSON", e);
        }
    }

    /**
     * Creates a sample InfoData with both known and dynamic properties
     */
    public InfoData createSampleData() {
        InfoData data = new InfoData("known_value_a", "known_value_b");
        
        // Add some dynamic properties
        data.setProperty("c", "dynamic_value_c");
        data.setProperty("d", "dynamic_value_d");
        data.setProperty("e", 12345);
        data.setProperty("f", true);
        data.setProperty("nested", new HashMap<String, Object>() {{
            put("key1", "value1");
            put("key2", 999);
        }});
        
        return data;
    }

    /**
     * Full round-trip demo: POJO -> JSON -> POJO
     */
    public void demonstrateRoundTrip() {
        System.out.println("\n==========================================");
        System.out.println("ROUND-TRIP DEMONSTRATION");
        System.out.println("==========================================");
        
        // 1. Create original data
        InfoData originalData = createSampleData();
        System.out.println("Original POJO: " + originalData);
        
        // 2. Serialize to JSON
        String jsonString = serializeToJson(originalData);
        
        // 3. Deserialize back to POJO
        InfoData roundTripData = deserializeJson(jsonString);
        
        // 4. Verify data integrity
        System.out.println("\n=== VERIFICATION ===");
        System.out.println("Original 'a': " + originalData.getA());
        System.out.println("Round-trip 'a': " + roundTripData.getA());
        System.out.println("Original dynamic 'c': " + originalData.getProperty("c"));
        System.out.println("Round-trip dynamic 'c': " + roundTripData.getProperty("c"));
        System.out.println("Data integrity preserved: " + 
                          originalData.toString().equals(roundTripData.toString()));
    }
}
