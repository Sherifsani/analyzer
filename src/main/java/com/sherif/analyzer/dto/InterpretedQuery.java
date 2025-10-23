package com.sherif.analyzer.dto;

public class InterpretedQuery {
    private String original;
    private ParsedFilters parsed_filters;

    public InterpretedQuery() {
    }

    public InterpretedQuery(String original, ParsedFilters parsed_filters) {
        this.original = original;
        this.parsed_filters = parsed_filters;
    }

    public String getOriginal() {
        return original;
    }

    public void setOriginal(String original) {
        this.original = original;
    }

    public ParsedFilters getParsed_filters() {
        return parsed_filters;
    }

    public void setParsed_filters(ParsedFilters parsed_filters) {
        this.parsed_filters = parsed_filters;
    }
}
