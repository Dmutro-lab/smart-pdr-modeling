package ua.smartpdr1.smart_pdr1;

import org.junit.jupiter.api.Test;
import ua.smartpdr1.smart_pdr1.model.Question;
import ua.smartpdr1.smart_pdr1.service.TestService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SmartPdr1ApplicationTests {

    private final TestService testService = new TestService();

    @Test
    void shouldReturnOneForCorrectAnswer() {
        Question question = new Question(
                1L,
                "Що означає червоний сигнал світлофора?",
                List.of("Рух дозволено", "Рух заборонено", "Прискоритися"),
                1
        );

        assertEquals(1, testService.checkAnswer(question, 1));
    }

    @Test
    void shouldReturnZeroForIncorrectAnswer() {
        Question question = new Question(
                1L,
                "Що означає червоний сигнал світлофора?",
                List.of("Рух дозволено", "Рух заборонено", "Прискоритися"),
                1
        );

        assertEquals(0, testService.checkAnswer(question, 0));
    }

    @Test
    void shouldCalculateTotalScore() {
        List<Question> questions = List.of(
                new Question(1L, "Питання 1", List.of("A", "B"), 1),
                new Question(2L, "Питання 2", List.of("A", "B"), 0),
                new Question(3L, "Питання 3", List.of("A", "B"), 1)
        );

        List<Integer> answers = List.of(1, 1, 1);

        assertEquals(2, testService.calculateScore(questions, answers));
    }
}