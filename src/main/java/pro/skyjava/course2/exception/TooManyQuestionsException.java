package pro.skyjava.course2.exception;

public class TooManyQuestionsException extends RuntimeException {

    public TooManyQuestionsException(String message) {
        super(message);
    }
}
