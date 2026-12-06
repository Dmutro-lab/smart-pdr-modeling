package ua.smartpdr1.smart_pdr1.service;

import org.springframework.stereotype.Service;
import ua.smartpdr1.smart_pdr1.model.Question;

import java.util.List;

@Service
public class TestService {

    public int checkAnswer(Question question, int selectedOption) {
        return question.getCorrectOption() == selectedOption ? 1 : 0;
    }

    public int calculateScore(List<Question> questions, List<Integer> answers) {
        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            score += checkAnswer(questions.get(i), answers.get(i));
        }

        return score;
    }
}