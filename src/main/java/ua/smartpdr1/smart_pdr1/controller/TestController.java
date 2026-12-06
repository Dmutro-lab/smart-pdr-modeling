package ua.smartpdr1.smart_pdr1.controller;

import org.springframework.web.bind.annotation.*;
import ua.smartpdr1.smart_pdr1.model.Question;
import ua.smartpdr1.smart_pdr1.service.TestService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tests")
public class TestController {

    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/questions")
    public List<Question> getQuestions() {
        return List.of(
                new Question(1L, "Що означає червоний сигнал світлофора?",
                        List.of("Рух дозволено", "Рух заборонено", "Потрібно прискоритися"), 1),
                new Question(2L, "Де повинні рухатися пішоходи?",
                        List.of("По тротуару", "По центру дороги", "По велосипедній смузі"), 0)
        );
    }

    @PostMapping("/check")
    public Map<String, Object> checkAnswer(@RequestBody Map<String, Integer> request) {
        int questionId = request.get("questionId");
        int selectedOption = request.get("selectedOption");

        Question question = getQuestions().stream()
                .filter(q -> q.getId() == questionId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Question not found"));

        int result = testService.checkAnswer(question, selectedOption);

        return Map.of(
                "questionId", questionId,
                "correct", result == 1,
                "score", result
        );
    }
}