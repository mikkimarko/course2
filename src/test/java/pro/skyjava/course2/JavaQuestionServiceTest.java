package pro.skyjava.course2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pro.skyjava.course2.model.Question;
import pro.skyjava.course2.service.JavaQuestionService;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JavaQuestionServiceTest {

    private JavaQuestionService service;

    @BeforeEach
    void setUp() {
        service = new JavaQuestionService();
    }

    @Test
    void shouldAddQuestion() {

        service.add("Что такое Java?", "Язык программирования");

        assertEquals(1, service.getAll().size());
    }

    @Test
    void shouldRemoveQuestion() {

        service.add("Что такое Java?", "Язык");

        service.remove("Что такое Java?", "Язык");

        assertEquals(0, service.getAll().size());
    }

    @Test
    void shouldReturnAllQuestions() {

        service.add("1", "1");
        service.add("2", "2");
        service.add("3", "3");

        assertEquals(3, service.getAll().size());
    }

    @Test
    void shouldReturnRandomQuestion() {

        service.add("Java", "language");

        assertEquals(
                new Question("Java", "language"),
                service.getRandomQuestion()
        );
    }

}
