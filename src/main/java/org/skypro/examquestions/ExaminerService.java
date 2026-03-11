package org.skypro.examquestions;


import java.util.Set;

public interface ExaminerService {
    Set<Question> getQuestions(int amount);
}