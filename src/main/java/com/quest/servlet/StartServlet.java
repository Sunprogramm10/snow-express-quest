package com.quest.servlet;

import com.quest.repository.QuestRepository;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/start")
public class StartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();

        String playerName = req.getParameter("playerName");
        if (playerName == null || playerName.trim().isEmpty()) {
            playerName = "Детектив";
        }

        Integer gamesPlayed = (Integer) session.getAttribute("gamesPlayed");
        if (gamesPlayed == null) {
            gamesPlayed = 0;
        }

        session.setAttribute("playerName", playerName.trim());
        session.setAttribute("gamesPlayed", gamesPlayed + 1);
        session.setAttribute("currentNodeId", QuestRepository.START_NODE_ID);

        resp.sendRedirect(req.getContextPath() + "/quest");
    }
}