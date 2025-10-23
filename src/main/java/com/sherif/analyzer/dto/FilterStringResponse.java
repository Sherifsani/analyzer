package com.sherif.analyzer.dto;

import java.util.List;

public class FilterStringResponse {
    private List<AnalyzedStringResponse> data;
    private Integer count;
    private FiltersApplied filtersApplied;
    private InterpretedQuery interpretedQuery;

    public FilterStringResponse(List<AnalyzedStringResponse> data, Integer count, FiltersApplied filtersApplied) {
        this.data = data;
        this.count = count;
        this.filtersApplied = filtersApplied;
    }

    public InterpretedQuery getInterpretedQuery() {
        return interpretedQuery;
    }

    public void setInterpretedQuery(InterpretedQuery interpretedQuery) {
        this.interpretedQuery = interpretedQuery;
    }

    public List<AnalyzedStringResponse> getData() {
        return data;
    }

    public void setData(List<AnalyzedStringResponse> data) {
        this.data = data;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public FiltersApplied getFiltersApplied() {
        return filtersApplied;
    }

    public void setFiltersApplied(FiltersApplied filtersApplied) {
        this.filtersApplied = filtersApplied;
    }
}
