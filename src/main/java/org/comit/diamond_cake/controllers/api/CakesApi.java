package org.comit.diamond_cake.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import jakarta.validation.Valid;
import org.comit.diamond_cake.dto.CakeDto;
import org.comit.diamond_cake.dto.NewCakeDto;
import org.comit.diamond_cake.dto.StandardResponseDto;
import org.comit.diamond_cake.dto.UpdateCakeDto;
import org.comit.diamond_cake.validation.dto.ValidationErrorsDto;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/cakes")
@Tags(value = {
        @Tag(name = "Cakes")
})
@ApiResponses(value = {
        @ApiResponse(responseCode = "401",
                description = "User is not authorized",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = StandardResponseDto.class))),
        @ApiResponse(responseCode = "403",
                description = "Access is forbidden",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = StandardResponseDto.class)))
})
public interface CakesApi {
    @Operation(summary = "Create a cake", description = "Available for Admin")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "The cake was successfully created",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CakeDto.class))),
            @ApiResponse(responseCode = "400",
                    description = "Validation error",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ValidationErrorsDto.class)))
    })
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    CakeDto addCake(@RequestBody @Valid NewCakeDto newCake);

    @Operation(summary = "Get all cakes", description = "Available for all users")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "get cakes",
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = CakeDto.class))
                    }),
            @ApiResponse(responseCode = "404", description = "Cakes not found",
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = StandardResponseDto.class))
                    })
    })
    @GetMapping
    List<CakeDto> getCakes();

    @Operation(summary = "Get cake", description = "Available for all users")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "get cake",
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = CakeDto.class))
                    }),
            @ApiResponse(responseCode = "404", description = "Cake not found",
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = StandardResponseDto.class))
                    })
    })
    @GetMapping("/{cake-id}")
    CakeDto getCake(@Parameter(description = "cake id", example = "1")
                        @PathVariable("cake-id") Long cakeId);

    @Operation(summary = "Update a cake", description = "Available for Admin")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "The cake was successfully updated",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CakeDto.class))),
            @ApiResponse(responseCode = "400",
                    description = "Validation error",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ValidationErrorsDto.class))),
            @ApiResponse(responseCode = "403", description = "Access is forbidden",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = StandardResponseDto.class))),
            @ApiResponse(responseCode = "404",
                    description = "Cake not found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = StandardResponseDto.class)))
    })
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    @PutMapping("/{cake-id}")
    CakeDto updateCake(@Parameter(required = true, description = "cake id", example = "1")
                                       @PathVariable("cake-id") Long cakeId,
                                       @Valid @RequestBody UpdateCakeDto updateCake);

    @Operation(summary = "Delete a cake", description = "Available for Admin")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204",
                    description = "The cake was successfully deleted"),
            @ApiResponse(responseCode = "400",
                    description = "Validation error",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ValidationErrorsDto.class))),
            @ApiResponse(responseCode = "403", description = "Access is forbidden",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = StandardResponseDto.class))),
            @ApiResponse(responseCode = "404",
                    description = "Cake not found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = StandardResponseDto.class)))
    })
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    @DeleteMapping("/{cake-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    CakeDto deleteCake(@PathVariable("cake-id") Long cakeId);
}

