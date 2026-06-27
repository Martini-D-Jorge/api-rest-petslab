package pe.edu.cibertec.api_rest_petslab.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import pe.edu.cibertec.api_rest_petslab.dto.ErrorMessage;

import java.time.LocalDate;

@RestControllerAdvice
public class ExceptionHandlerController {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorMessage handleResourceNotFoundException(
            ResourceNotFoundException e,
            WebRequest request) {

        return ErrorMessage.builder()
                .statusCode(HttpStatus.NOT_FOUND.value())
                .message(e.getMessage())
                .dateError(LocalDate.now())
                .build();

    }

    @ExceptionHandler(StockException.class)
    public ResponseEntity<ErrorMessage> stockException(
            StockException ex) {

        ErrorMessage error = ErrorMessage.builder()
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .dateError(LocalDate.now())
                .message(ex.getMessage())
                .build();

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);

    }

}