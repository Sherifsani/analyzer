package com.sherif.analyzer.dto;

public class StringRequestDTO {
    private String value;

    public StringRequestDTO() {
    }
    public StringRequestDTO(String value) {
        this.value = value;
    }
    public String getValue() {
        return value;
    }
    public void setValue(String value) {
        this.value = value;
    }
}
