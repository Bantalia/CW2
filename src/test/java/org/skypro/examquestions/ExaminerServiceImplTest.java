package org.skypro.examquestions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    private ExaminerServiceImpl examinerService;
    private JavaQuestionService javaService;

    @BeforeEach
    void setUp() {
        javaService = new JavaQuestionService();
        // Добавим вопросы
        javaService.add("В1", "О1");
        javaService.add("В2", "О2");
        examinerService = new ExaminerServiceImpl(javaService);
    }

    @Test
    void getQuestions_ReturnsUniqueSet() {
        Set<Question> questions = examinerService.getQuestions(2);
        assertEquals(2, questions.size());
    }

    @Test
    void getQuestions_ThrowsWhenTooManyRequested() {
        int total = javaService.getAll().size();
        assertThrows(ResponseStatusException.class, () -> examinerService.getQuestions(total + 1));
    }
}