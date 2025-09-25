package com.example.jsondemo.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.HashMap;
import java.util.Map;

public class InfoData {
    // Known common fields (a and b as per your example)
    private String a;
    private String b;
    
    // Dynamic fields storage for unknown properties (c, d, etc.)
    @JsonIgnore
    private Map<String, Object> additionalProperties = new HashMap<>();

    // Constructors
    public InfoData() {}
    
    public InfoData(String a, String b) {
        this.a = a;
        this.b = b;
    }

    // Getters/Setters for known fields
    public String getA() {
        return a;
    }

    public void setA(String a) {
        this.a = a;
    }

    public String getB() {
        return b;
    }

    public void setB(String b) {
        this.b = b;
    }

    // Handle unknown JSON properties during deserialization
    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        additionalProperties.put(name, value);
    }

    // Include additional properties during serialization
    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return additionalProperties;
    }

    // Utility methods for easier access to dynamic properties
    public Object getProperty(String key) {
        return additionalProperties.get(key);
    }

    public void setProperty(String key, Object value) {
        additionalProperties.put(key, value);
    }

    @Override
    public String toString() {
        return "InfoData{" +
                "a='" + a + '\'' +
                ", b='" + b + '\'' +
                ", additionalProperties=" + additionalProperties +
                '}';
    }
}
