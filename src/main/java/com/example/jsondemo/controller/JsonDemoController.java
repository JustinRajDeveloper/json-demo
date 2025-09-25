package com.example.jsondemo.controller;

import com.example.jsondemo.model.InfoData;
import com.example.jsondemo.service.JsonDemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/json-demo")
public class JsonDemoController {

    @Autowired
    private JsonDemoService jsonDemoService;

    /**
     * Endpoint to test deserialization with hardcoded JSON
     * POST /api/json-demo/deserialize
     */
    @PostMapping("/deserialize")
    public ResponseEntity<InfoData> deserializeJson(@RequestBody String jsonString) {
        InfoData result = jsonDemoService.deserializeJson(jsonString);
        return ResponseEntity.ok(result);
    }

    /**
     * Endpoint to test serialization
     * POST /api/json-demo/serialize
     */
    @PostMapping("/serialize")
    public ResponseEntity<String> serializeData(@RequestBody InfoData data) {
        String result = jsonDemoService.serializeToJson(data);
        return ResponseEntity.ok(result);
    }

    /**
     * Endpoint to get sample data with mixed known/unknown fields
     * GET /api/json-demo/sample
     */
    @GetMapping("/sample")
    public ResponseEntity<InfoData> getSampleData() {
        InfoData sampleData = jsonDemoService.createSampleData();
        return ResponseEntity.ok(sampleData);
    }

    /**
     * Endpoint to demonstrate full round-trip conversion
     * GET /api/json-demo/demo
     */
    @GetMapping("/demo")
    public ResponseEntity<String> runDemo() {
        jsonDemoService.demonstrateRoundTrip();
        return ResponseEntity.ok("Demo completed successfully! Check console logs for details.");
    }

    /**
     * Endpoint to test with hardcoded JSON examples
     * GET /api/json-demo/test-hardcoded
     */
    @GetMapping("/test-hardcoded")
    public ResponseEntity<String> testWithHardcodedJson() {
        
        // Example 1: JSON with a, b, c, d (your example)
        String json1 = """
            {
                "a": "value_a",
                "b": "value_b", 
                "c": "value_c",
                "d": "value_d"
            }
            """;
        
        System.out.println("\n==========================================");
        System.out.println("HARDCODED JSON TEST 1");
        System.out.println("==========================================");
        InfoData result1 = jsonDemoService.deserializeJson(json1);
        String serialized1 = jsonDemoService.serializeToJson(result1);
        
        // Example 2: JSON with more complex data types
        String json2 = """
            {
                "a": "known_field_a",
                "b": "known_field_b",
                "user_id": 12345,
                "is_active": true,
                "metadata": {
                    "created_by": "system",
                    "version": 2.0
                },
                "tags": ["tag1", "tag2", "tag3"],
                "score": 95.5
            }
            """;
        
        System.out.println("\n==========================================");
        System.out.println("HARDCODED JSON TEST 2 (Complex)");
        System.out.println("==========================================");
        InfoData result2 = jsonDemoService.deserializeJson(json2);
        String serialized2 = jsonDemoService.serializeToJson(result2);
        
        return ResponseEntity.ok("Hardcoded JSON tests completed! Check console for detailed output.");
    }
}
