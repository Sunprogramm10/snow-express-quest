package com.quest.service;

import com.quest.model.NodeType;
import com.quest.model.QuestNode;
import com.quest.repository.QuestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuestServiceTest {
    private QuestService questService;

    @BeforeEach
    void setUp() {
        questService = new QuestService(new QuestRepository());
    }

    @Test
    void shouldReturnStartNodeWhenIdIsNullOrUnknown() {
        assertEquals("STEP_1", questService.getNode(null).getId());
        assertEquals("STEP_1", questService.getNode("UNKNOWN_ID").getId());
    }

    @Test
    void shouldReachWinEndingThroughTracesAndBluff() {
        QuestNode step2 = questService.processAnswer("STEP_1", "traces");
        assertEquals("STEP_2_TRACES", step2.getId());

        QuestNode step3 = questService.processAnswer(step2.getId(), "vip");
        assertEquals("STEP_3_FINAL", step3.getId());

        QuestNode winNode = questService.processAnswer(step3.getId(), "bluff");
        assertEquals("END_WIN", winNode.getId());
        assertEquals(NodeType.WIN, winNode.getType());
    }

    @Test
    void shouldReachLoseEndingWhenEnteringLuggageCompartment() {
        QuestNode loseNode = questService.processAnswer("STEP_2_TRACES", "luggage");
        assertEquals("END_SUSPECT", loseNode.getId());
        assertEquals(NodeType.LOSE, loseNode.getType());
    }

    @Test
    void shouldStayOnCurrentNodeIfAnswerIsInvalid() {
        QuestNode sameNode = questService.processAnswer("STEP_1", "wrong_option");
        assertEquals("STEP_1", sameNode.getId());
    }
}
