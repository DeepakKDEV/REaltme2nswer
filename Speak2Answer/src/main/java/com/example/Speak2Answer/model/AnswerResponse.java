package com.example.Speak2Answer.model;


public class AnswerResponse {
    private String query;
    private String answer;

    public AnswerResponse(String query, String answer) {
        this.query = query;
        this.answer = answer;
    }

    public String getQuery() {
        return query;
    }

    public String getAnswer() {
        return answer;
    }
}
