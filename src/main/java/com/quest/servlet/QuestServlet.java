package com.quest.servlet;

import com.quest.model.QuestNode;
import com.quest.repository.QuestRepository;
import com.quest.service.QuestService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/quest")
public class QuestServlet extends HttpServlet {
    private QuestService questService;

    @Override
    public void init() {
        this.questService = new QuestService(new QuestRepository());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        String currentNodeId = (String) session.getAttribute("currentNodeId");

        if (currentNodeId == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }

        QuestNode node = questService.getNode(currentNodeId);
        if (node == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }

        req.setAttribute("node", node);
        req.setAttribute("ipAddress", req.getRemoteAddr());

        req.getRequestDispatcher("/WEB-INF/jsp/quest.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();

        String action = req.getParameter("action");
        if ("restart".equals(action)) {
            Integer gamesPlayed = (Integer) session.getAttribute("gamesPlayed");
            session.setAttribute("gamesPlayed", (gamesPlayed == null ? 0 : gamesPlayed) + 1);
            session.setAttribute("currentNodeId", QuestRepository.START_NODE_ID);
            resp.sendRedirect(req.getContextPath() + "/quest");
            return;
        }

        String currentNodeId = (String) session.getAttribute("currentNodeId");
        if (currentNodeId == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }

        String answerId = req.getParameter("answer");
        QuestNode nextNode = questService.processAnswer(currentNodeId, answerId);
        if (nextNode != null) {
            session.setAttribute("currentNodeId", nextNode.getId());
        }

        resp.sendRedirect(req.getContextPath() + "/quest");
    }
}