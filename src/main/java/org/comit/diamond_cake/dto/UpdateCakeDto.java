package org.comit.diamond_cake.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 2024-12-04
 * diamond-cake
 *
 * @author Iryna Sainozhenko
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateCakeDto {

    @NotBlank
    @NotEmpty
    @Schema(description = "Name of cake", example = "Black forest")
    private String name;

    @NotBlank
    @NotEmpty
    @Schema(description = "Description of cake", example = "Sweet and very tasty")
    private String description;

    @NotBlank
    @NotEmpty
    @Schema(description = "Price of cake", example = "50.0")
    private Double price;

    @NotBlank
    @NotEmpty
    @Schema(description = "Type of cake - CAKE, CROISSANT, ECLAIR, COOKIE", example = "ECLAIR")
    private String type;
}
