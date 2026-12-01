package com.quest.repository;

import com.quest.model.AnswerOption;
import com.quest.model.NodeType;
import com.quest.model.QuestNode;

import java.util.*;

public class QuestRepository {
    public static final String START_NODE_ID = "STEP_1";
    private final Map<String, QuestNode> nodes = new HashMap<>();

    public QuestRepository() {
        nodes.put("STEP_1", new QuestNode(
                "STEP_1",
                "Ты стоишь в пустом вагоне-ресторане у вскрытого сейфа. С чего начнёшь расследование?",
                NodeType.QUESTION,
                Arrays.asList(
                        new AnswerOption("traces", "Осмотреть тамбуры по свежим следам на полу", "STEP_2_TRACES"),
                        new AnswerOption("conductor", "Опросить ночного проводника", "STEP_2_CONDUCTOR")
                )
        ));

        nodes.put("STEP_2_TRACES", new QuestNode(
                "STEP_2_TRACES",
                "Мокрые следы обрываются между купе №4 (VIP-пассажир) и дверью в багажный отсек. Куда пойдёшь?",
                NodeType.QUESTION,
                Arrays.asList(
                        new AnswerOption("vip", "Постучать и проверить купе VIP-пассажира", "STEP_3_FINAL"),
                        new AnswerOption("luggage", "Проникнуть в тёмный багажный отсек", "END_SUSPECT")
                )
        ));

        nodes.put("STEP_2_CONDUCTOR", new QuestNode(
                "STEP_2_CONDUCTOR",
                "Проводник шепчет, что видел ночью человека в тёмном пальто с тяжёлым предметом в кармане. Твои действия?",
                NodeType.QUESTION,
                Arrays.asList(
                        new AnswerOption("vip_check", "Проверить пальто VIP-пассажира в купе №4", "STEP_3_FINAL"),
                        new AnswerOption("wait", "Не поднимать шум и подождать до вечера", "END_NO_SIGNAL")
                )
        ));

        nodes.put("STEP_3_FINAL", new QuestNode(
                "STEP_3_FINAL",
                "В купе №4 ты замечаешь влажный рукав пальто, но телефона на виду нет. Как выведешь похитителя на чистую воду?",
                NodeType.QUESTION,
                Arrays.asList(
                        new AnswerOption("bluff", "Устроить блеф за общим столом про активный GPS-маячок в телефоне", "END_WIN"),
                        new AnswerOption("ambush", "Устроить тихую засаду в коридоре ночью", "END_NO_SIGNAL")
                )
        ));

        nodes.put("END_WIN", new QuestNode(
                "END_WIN",
                "Победа! Похититель запаниковал и побежал к вентиляции в тамбуре, где ты поймал его с поличным и вызвал спасателей.",
                NodeType.WIN,
                Collections.emptyList()
        ));

        nodes.put("END_NO_SIGNAL", new QuestNode(
                "END_NO_SIGNAL",
                "Поражение. Момент упущен: спутниковый телефон безвозвратно потерян, а поезд остался без связи в снежном плену.",
                NodeType.LOSE,
                Collections.emptyList()
        ));

        nodes.put("END_SUSPECT", new QuestNode(
                "END_SUSPECT",
                "Поражение. Охранник VIP-пассажира застал тебя в багажном отсеке. Подозрение пало на тебя, и тебя заперли в купе.",
                NodeType.LOSE,
                Collections.emptyList()
        ));
    }

    public QuestNode getNodeById(String id) {
        return nodes.get(id);
    }
}