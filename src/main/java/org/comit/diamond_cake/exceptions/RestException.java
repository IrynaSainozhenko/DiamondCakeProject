package org.comit.diamond_cake.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * 2024-11-20
 * DiamondCakes
 *
 * @author Iryna Sainozhenko
 */
@Getter
public class RestException extends RuntimeException{

        private final HttpStatus status;

        public RestException(HttpStatus status, String message) {
            super(message);
            this.status = status;
        }

}


