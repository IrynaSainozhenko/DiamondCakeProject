package org.comit.diamond_cake.exceptions;


import org.comit.diamond_cake.dto.StandardResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * 2024-11-20
 * DiamondCakes
 *
 * @author Iryna Sainozhenko
 */

@ControllerAdvice
public class RestExceptionHandler {
    @ExceptionHandler(value = RestException.class)
    public ResponseEntity<StandardResponseDto> handleRestException(RestException e) {
        return ResponseEntity
                .status(e.getStatus())
                .body(StandardResponseDto.builder()
                        .message(e.getMessage())
                        .build());
    }
}
