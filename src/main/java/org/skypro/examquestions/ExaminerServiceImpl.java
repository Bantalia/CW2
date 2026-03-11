package org.skypro.examquestions;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final JavaQuestionService javaQuestionService;

    public ExaminerServiceImpl(JavaQuestionService javaQuestionService) {
        this.javaQuestionService = javaQuestionService;
    }

    @Override
    public Set<Question> getQuestions(int amount) {
        List<Question> allQuestions = new ArrayList<>(javaQuestionService.getAll());
        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Запрошено больше вопросов, чем имеется в сервисе");
        }

        Set<Question> result = new HashSet<>();
        Random random = new Random();

        while (result.size() < amount) {
            result.add(allQuestions.get(random.nextInt(allQuestions.size())));
        }
        return result;
    }
}
