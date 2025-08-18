package com.litealuraChallenge.literalura.Cliente.DTO;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexResponse {
    private int count;
    private List<BookDto> results;

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public List<BookDto> getResults() { return results; }
    public void setResults(List<BookDto> results) { this.results = results; }
}
