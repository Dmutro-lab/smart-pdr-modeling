package ua.smartpdr1.smart_pdr1.model;

import java.util.List;

public class Question {
    private Long id;
    private String text;
    private List<String> options;
    private int correctOption;

    public Question(Long id, String text, List<String> options, int correctOption) {
        this.id = id;
        this.text = text;
        this.options = options;
        this.correctOption = correctOption;
    }

    public Long getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectOption() {
        return correctOption;
    }
}