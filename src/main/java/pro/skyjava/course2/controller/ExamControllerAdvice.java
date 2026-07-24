package pro.skyjava.course2.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pro.skyjava.course2.exception.TooManyQuestionsException;

@RestControllerAdvice
public class ExamControllerAdvice {

    @ExceptionHandler(TooManyQuestionsException.class)
    public ResponseEntity<String> handleTooManyQuestions(
            TooManyQuestionsException e) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(e.getMessage());
    }
}
