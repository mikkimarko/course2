package pro.skyjava.course2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import pro.skyjava.course2.exception.TooManyQuestionsException;
import pro.skyjava.course2.model.Question;
import pro.skyjava.course2.service.ExaminerServiceImpl;
import pro.skyjava.course2.service.QuestionService;

import java.util.Collection;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ExaminerServiceImplTest {

    private QuestionService questionService;
    private ExaminerServiceImpl examinerService;

    @BeforeEach
    void setUp() {

        questionService = Mockito.mock(QuestionService.class);

        examinerService = new ExaminerServiceImpl(questionService);
    }

    @Test
    void shouldThrowExceptionIfAmountIsTooBig() {

        when(questionService.getAll()).thenReturn(Set.of(new Question("1", "1"),
                new Question("2", "2")));

        assertThrows(
                TooManyQuestionsException.class,
                () -> examinerService.getQuestions(3)
        );
    }

    @Test
    void shouldReturnOneQuestion() {

        Question question = new Question("Java", "Language");

        when(questionService.getAll())
                .thenReturn(Set.of(question));

        when(questionService.getRandomQuestion())
                .thenReturn(question);

        Collection<Question> result =
                examinerService.getQuestions(1);

        assertEquals(1, result.size());

        assertTrue(result.contains(question));
    }

    @Test
    void shouldReturnSeveralQuestions() {

        Question q1 = new Question("1", "1");
        Question q2 = new Question("2", "2");

        when(questionService.getAll())
                .thenReturn(Set.of(q1, q2));

        when(questionService.getRandomQuestion())
                .thenReturn(q1)
                .thenReturn(q2);

        Collection<Question> result =
                examinerService.getQuestions(2);

        assertEquals(2, result.size());

        assertTrue(result.contains(q1));

        assertTrue(result.contains(q2));
    }

    @Test
    void shouldCallRandomQuestionMethod() {

        Question question = new Question("Java", "Language");

        when(questionService.getAll())
                .thenReturn(Set.of(question));

        when(questionService.getRandomQuestion())
                .thenReturn(question);

        examinerService.getQuestions(1);

        verify(questionService).getRandomQuestion();
    }

}
