package com.quest.model;

import java.util.List;

public class QuestNode {
    private final String id;
    private final String questionText;
    private final NodeType type;
    private final List<AnswerOption> options;

    public QuestNode(String id, String questionText, NodeType type, List<AnswerOption> options) {
        this.id = id;
        this.questionText = questionText;
        this.type = type;
        this.options = options;
    }

    public String getId() { return id; }
    public String getQuestionText() { return questionText; }
    public NodeType getType() { return type; }
    public List<AnswerOption> getOptions() { return options; }
}