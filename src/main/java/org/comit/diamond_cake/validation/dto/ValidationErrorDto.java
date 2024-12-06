package org.comit.diamond_cake.validation.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
@Schema(name = "ValidationError", description = "Description of the validation error")
public class ValidationErrorDto {

    @Schema(description = "The name of the field where the error occurred")
    private String field;

    @Schema(description = "The value entered by the user which was rejected by the server")
    private String rejectedValue;

    @Schema(description = "The message that should be shown to the user")
    private String message;
}

