package com.nestmate.nestmate_backend.dto;

public class PropertyResponse {

    private Long id;
    private String title;
    private String area;
    private Integer rent;
    private Integer deposit;

    public PropertyResponse() {
    }

    public PropertyResponse(
            Long id,
            String title,
            String area,
            Integer rent,
            Integer deposit) {

        this.id = id;
        this.title = title;
        this.area = area;
        this.rent = rent;
        this.deposit = deposit;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getArea() {
        return area;
    }

    public Integer getRent() {
        return rent;
    }

    public Integer getDeposit() {
        return deposit;
    }
}