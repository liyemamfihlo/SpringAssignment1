package org.example;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// This class represents the Object requirement
public class Course {

    @NotBlank(message = "Course code is required")
    @Pattern(regexp = "^CSC\\d{3}$", message = "Course code must be in format CSCXXX (e.g., CSC101)")
    private String code;

    @NotBlank(message = "Course name is required")
    @Size(min = 5, max = 100, message = "Course name must be between 5 and 100 characters")
    private String name;

    @NotBlank(message = "Course category is required")
    @Pattern(regexp = "^(Foundation|Undergraduate|Honours)$",
            message = "Category must be Foundation, Undergraduate, or Honours")
    private String category; // Foundation, Undergraduate, Honours

    // Default constructor (Required for request body deserialization)
    public Course() {
    }

    // Constructor
    public Course(String code, String name, String category) {
        this.code = code;
        this.name = name;
        this.category = category;
    }

    // Getters (Required for Spring to convert object to JSON)
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }

    // Setters (Required for updating fields)
    public void setCode(String code) { this.code = code; }
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
}

