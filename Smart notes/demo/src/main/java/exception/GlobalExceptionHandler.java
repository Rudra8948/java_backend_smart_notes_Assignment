package exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

public class GlobalExceptionHandler {
    @RestController
    public class CustomExceptionHandler1 {

        @ExceptionHandler(CustomException.class)
        public ResponseEntity<String> handleCustomException(CustomException ex){
            return new ResponseEntity<>(ex.getMessage(),HttpStatus.BAD_REQUEST);

        }
        @ExceptionHandler(Exception.class)
        public ResponseEntity<String> handleGenericException(Exception ex){
            return new ResponseEntity<>("Something went wrong", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
