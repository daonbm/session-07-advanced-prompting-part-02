package com.re.session07.dto;

import java.time.LocalDate;

public class StudentSearchDto {
    private Long id;
    private String name;
    private Double score;
    private LocalDate createdAt;

    // Constructors
    public StudentSearchDto() {}

    public StudentSearchDto(Long id, String name, Double score, LocalDate createdAt) {
        this.id = id;
        this.name = name;
        this.score = score;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }

    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }
}
