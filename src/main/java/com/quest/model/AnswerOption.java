package com.quest.model;

public class AnswerOption {
    private final String id;
    private final String text;
    private final String nextNodeId;

    public AnswerOption(String id, String text, String nextNodeId) {
        this.id = id;
        this.text = text;
        this.nextNodeId = nextNodeId;
    }

    public String getId() { return id; }
    public String getText() { return text; }
    public String getNextNodeId() { return nextNodeId; }
}