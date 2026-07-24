package pro.skyjava.course2.service;

import org.springframework.stereotype.Service;
import pro.skyjava.course2.model.Question;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {

    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    @Override
    public Question add(String question, String answer) {
        Question newQuestion = new Question(question, answer);
        questions.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question remove(String question, String answer) {
        Question removeQuestion = new Question(question, answer);
        questions.remove(removeQuestion);
        return removeQuestion;
    }

    @Override
    public Collection<Question> getAll() {
        return Collections.unmodifiableSet(questions);
    }

    @Override
    public Question getRandomQuestion() {

        int index = random.nextInt(questions.size());

        return questions.stream()
                .skip(index)
                .findFirst()
                .orElseThrow();
    }
}
