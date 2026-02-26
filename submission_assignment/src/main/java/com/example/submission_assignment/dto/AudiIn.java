package com.example.submission_assignment.dto;

import com.example.submission_assignment.model.Audi;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import java.io.Serializable;


public class AudiIn implements Serializable {

    @NotBlank
    @Length(min = 2, max = 50)
    private String model;

    @Min(2000)
    @Max(2026)
    private Integer year;

    @Min(0)
    private Double price;

    @Length(max = 500)
    private String description;

    @Length(max = 500)
    private String imageUrl;

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Audi toAudi(AudiIn audiIn) {
        return new Audi(
                audiIn.getModel(),
                audiIn.getYear(),
                audiIn.getPrice(),
                audiIn.getDescription(),
                audiIn.getImageUrl()
        );
    }

    public void updateAudi(Audi audi) {
        audi.setModel(model);
        audi.setYear(year);
        audi.setPrice(price);
        audi.setDescription(description);
        audi.setImageUrl(imageUrl);
    }
}