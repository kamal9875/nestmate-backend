package com.nestmate.nestmate_backend.dto;

public class FlatmateResponse {

    private Long id;
    private String name;
    private String company;
    private String preferredArea;
    private Integer budget;

    public FlatmateResponse() {
    }

    public FlatmateResponse(
            Long id,
            String name,
            String company,
            String preferredArea,
            Integer budget) {

        this.id = id;
        this.name = name;
        this.company = company;
        this.preferredArea = preferredArea;
        this.budget = budget;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCompany() {
        return company;
    }

    public String getPreferredArea() {
        return preferredArea;
    }

    public Integer getBudget() {
        return budget;
    }
}