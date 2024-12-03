package org.comit.diamond_cake.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.comit.diamond_cake.entities.Cake;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 2024-12-03
 * diamond-cake
 *
 * @author Iryna Sainozhenko
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(name =  "Cake", description = "Information about cake ")
public class CakeDto {

    @Schema(description = "Identifier of cake", example = "1")
    private Long id;

    @Schema(description = "Name of cake", example = "Praga")
    private String name;

    @Schema(description = "Description of cake", example = "Sweet and very tasty")
    private String description;

    @Schema(description = "Price of cake", example = "50.0")
    private Double price;

    @Schema(description = "Type of cake - CAKE, CROISSANT, ECLAIR, COOKIE", example = "ECLAIR")
    private String type;

    public static CakeDto from(Cake cake) {
        return CakeDto.builder()
                .id(cake.getId())
                .name(cake.getName())
                .description(cake.getDescription())
                .price(cake.getPrice())
                .type(cake.getType().toString())
                .build();
    }

    public static List<CakeDto> from(List<Cake> cakes) {
        return cakes.stream()
                .map(CakeDto::from)
                .collect(Collectors.toList());
    }
}
