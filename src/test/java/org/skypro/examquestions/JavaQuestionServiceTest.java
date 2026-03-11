package org.skypro.examquestions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class JavaQuestionServiceTest {

    private JavaQuestionService service;

    @BeforeEach
    void init() {
        service = new JavaQuestionService();
    }

    @Test
    void add_AddsQuestionSuccessfully() {
        Question question = service.add("Вопрос?", "Ответ");
        assertTrue(service.getAll().contains(question));
    }

    @Test
    void remove_RemovesQuestionSuccessfully() {
        Question question = service.add("Вопрос", "Ответ");
        service.remove(question);
        assertFalse(service.getAll().contains(question));
    }

    @Test
    void getRandomQuestion_ReturnsQuestion() {
        service.add("Вопрос1", "Ответ1");
        Question q = service.getRandomQuestion();
        assertNotNull(q);
        assertTrue(service.getAll().contains(q));
    }
}