package org.comit.diamond_cake.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

/**
 * 2024-12-03
 * diamond-cake
 *
 * @author Iryna Sainozhenko
 */


@Data
@Schema(name = "NewCake")
public class NewCakeDto {

    @Schema(description = "Name of the cake", example = "Praga")
    @NotNull
    @NotBlank
    @NotEmpty
    private String name;

    @Schema(description = "Description of the cake", example = "Sweet and very tasty")
    @Size(min = 5, max = 2000)
    @NotBlank
    @NotNull
    private String description;

    @Schema(description = "Price of the cake", example = "50.0")
    @Min(value = 0)
    private Double price;


    @NotBlank
    @Schema(description = "Type of the cake - CAKE, CROISSANT, ECLAIR, COOKIE", example = "ECLAIR")
    private String type;
}