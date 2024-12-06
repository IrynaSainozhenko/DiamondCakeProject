package org.comit.diamond_cake.validation.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 2024-11-30
 * diamond-cake
 *
 * @author Iryna Sainozhenko
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(name = "ValidationErrors", description = "Information about validation errors")
public class ValidationErrorsDto {
    @Schema(description = "List of validation errors")
    private List<ValidationErrorDto> errors;
}
