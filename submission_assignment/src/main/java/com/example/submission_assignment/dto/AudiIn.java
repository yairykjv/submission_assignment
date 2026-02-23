package com.example.submission_assignment.dto;

import com.example.submission_assignment.model.Audi;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import java.io.Serializable;

@Getter
@Setter
public class AudiIn implements Serializable {

    @NotBlank
    @Length(min = 2, max = 50)
    private String model;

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

    public Audi toAudi(AudiIn audiIn) {
        return new Audi(
                audiIn.getModel(),
                audiIn.getYear(),
                audiIn.getPrice(),
                audiIn.getSellerPhone(),
                audiIn.getDescription(),
                audiIn.getImageUrl()
        );
    }

    public void updateAudi(Audi audi) {
        audi.setModel(model);
        audi.setYear(year);
        audi.setPrice(price);
        audi.setSellerPhone(sellerPhone);
        audi.setDescription(description);
        audi.setImageUrl(imageUrl);
    }
}
