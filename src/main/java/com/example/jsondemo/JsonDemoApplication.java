package com.example.jsondemo;

import com.example.jsondemo.service.JsonDemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JsonDemoApplication implements CommandLineRunner {

    @Autowired
    private JsonDemoService jsonDemoService;

    public static void main(String[] args) {
        SpringApplication.run(JsonDemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("==========================================");
        System.out.println("JSON SERIALIZATION/DESERIALIZATION DEMO");
        System.out.println("==========================================");
        
        // Test 1: Your specific example with a, b, c, d
        String hardcodedJson = """
            {
                "a": "value_a",
                "b": "value_b",
                "c": "value_c", 
                "d": "value_d"
            }
            """;
        
        System.out.println("TEST 1: Your Example (a, b known fields; c, d dynamic)");
        System.out.println("=====================================================");
        
        // Deserialize
        var data1 = jsonDemoService.deserializeJson(hardcodedJson);
        
        // Serialize back
        jsonDemoService.serializeToJson(data1);
        
        // Test 2: More complex example
        String complexJson = """
            {
                "a": "field_a_value",
                "b": "field_b_value",
                "user_id": 98765,
                "is_premium": true,
                "settings": {
                    "theme": "dark",
                    "notifications": true
                },
                "scores": [85, 90, 78],
                "last_login": "2024-01-15T10:30:00Z"
            }
            """;
        
        System.out.println("\nTEST 2: Complex Data Types");
        System.out.println("==========================");
        
        var data2 = jsonDemoService.deserializeJson(complexJson);
        jsonDemoService.serializeToJson(data2);
        
        // Test 3: Full round-trip demonstration
        jsonDemoService.demonstrateRoundTrip();
        
        System.out.println("\n==========================================");
        System.out.println("APPLICATION STARTED SUCCESSFULLY!");
        System.out.println("You can now test the REST endpoints:");
        System.out.println("- GET  http://localhost:8080/api/json-demo/demo");
        System.out.println("- GET  http://localhost:8080/api/json-demo/test-hardcoded");
        System.out.println("- GET  http://localhost:8080/api/json-demo/sample");
        System.out.println("- POST http://localhost:8080/api/json-demo/deserialize");
        System.out.println("- POST http://localhost:8080/api/json-demo/serialize");
        System.out.println("==========================================");
    }
}
