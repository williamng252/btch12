package sqlgateway.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import sqlgateway.data.UserDAO;
import sqlgateway.utils.SQLUtil;

import java.io.IOException;
import java.sql.SQLException;

public class SqlGatewayServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        getServletContext().getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String sqlStatement = request.getParameter("sqlStatement");
        String sqlResult;

        try {
            sqlResult = userDAO.executeSql(sqlStatement);
        } catch (SQLException e) {
            sqlResult = "<p>Error executing the SQL statement:<br>"
                    + SQLUtil.escapeHtml(e.getMessage()) + "</p>";
        }

        HttpSession session = request.getSession();
        session.setAttribute("sqlStatement", sqlStatement);
        session.setAttribute("sqlResult", sqlResult);

        String url = "/index.jsp";
        getServletContext().getRequestDispatcher(url).forward(request, response);
    }
}
