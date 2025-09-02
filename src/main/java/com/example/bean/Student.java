package com.example.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.gemfire.mapping.annotation.Indexed;
import org.springframework.data.gemfire.mapping.annotation.Region;

//@Region("Students")
@Data
@AllArgsConstructor
public class Student {
    @Id
    private Integer id;

    @Indexed
    private String name;
}
