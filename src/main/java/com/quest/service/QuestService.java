package com.quest.service;

import com.quest.model.AnswerOption;
import com.quest.model.QuestNode;
import com.quest.repository.QuestRepository;

public class QuestService {
    private final QuestRepository repository;

    public QuestService(QuestRepository repository) {
        this.repository = repository;
    }

    public QuestNode getStartNode() {
        return repository.getNodeById(QuestRepository.START_NODE_ID);
    }

    public QuestNode getNode(String nodeId) {
        if (nodeId == null || nodeId.trim().isEmpty()) {
            return getStartNode();
        }
        QuestNode node = repository.getNodeById(nodeId);
        return node != null ? node : getStartNode();
    }

    public QuestNode processAnswer(String currentNodeId, String selectedOptionId) {
        QuestNode current = getNode(currentNodeId);
        if (selectedOptionId == null) {
            return current;
        }
        return current.getOptions().stream()
                .filter(opt -> opt.getId().equals(selectedOptionId))
                .findFirst()
                .map(AnswerOption::getNextNodeId)
                .map(this::getNode)
                .orElse(current);
    }
}