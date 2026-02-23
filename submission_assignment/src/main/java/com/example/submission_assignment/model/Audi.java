package com.example.submission_assignment.model;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.persistence.*;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import java.io.Serializable;

@Entity
@Table(name = "audi")
@Getter
@Setter
public class Audi implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank
    @Length(min = 2, max = 50)
    private String model; // A3, A4, Q5 וכו'

    @Min(2000)
    @Max(2026)
    private Integer year;

    @Min(0)
    private Double price;

    @NotBlank
    @Length(min = 10, max = 10)
    private String sellerPhone;

    @Length(max = 500)
    private String description;

    @Length(max = 500)
    private String imageUrl;

    public Audi() {}

    public Audi(String model, Integer year, Double price,
                String sellerPhone, String description, String imageUrl) {
        this.model = model;
        this.year = year;
        this.price = price;
        this.sellerPhone = sellerPhone;
        this.description = description;
        this.imageUrl = imageUrl;
    }
}
