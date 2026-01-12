package controller;

import model.NumberModel;
import service.NumberLogic;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "NumberToolController", urlPatterns = {"/numbers"})
public class NumberController extends HttpServlet {

    private final NumberLogic service = new NumberLogic();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/view/number.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String input = req.getParameter("nums");
        boolean distinct = "1".equals(req.getParameter("distinct"));
        boolean desc = "1".equals(req.getParameter("desc"));

        // giữ lại trạng thái form
        req.setAttribute("input", input == null ? "" : input);
        req.setAttribute("distinct", distinct ? "1" : "0");
        req.setAttribute("desc", desc ? "1" : "0");

        try {
            NumberModel result = service.process(input, distinct, desc);
            req.setAttribute("result", result);
        } catch (IllegalArgumentException ex) {
            req.setAttribute("error", ex.getMessage());
        } catch (Exception ex) {
            req.setAttribute("error", "Có lỗi hệ thống: " + ex.getMessage());
        }

        req.getRequestDispatcher("/WEB-INF/view/number.jsp").forward(req, resp);
    }
}
