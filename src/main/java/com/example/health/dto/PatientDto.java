package com.example.health.dto;

public class PatientDto {
    private Long id;
    private String name;
    private Integer age;

    public PatientDto() {}
    public PatientDto(Long id, String name, Integer age) { this.id = id; this.name = name; this.age = age; }

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}