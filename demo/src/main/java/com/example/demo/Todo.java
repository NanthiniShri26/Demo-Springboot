package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;
// Something added for git practice
@Entity
@Data

public class Todo {
    @Id
    @GeneratedValue
     Long id;

    String title;
    String description;

    Boolean isCompleted;

}
