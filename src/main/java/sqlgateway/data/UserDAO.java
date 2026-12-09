package sqlgateway.data;

import sqlgateway.utils.DBConnection;
import sqlgateway.utils.SQLUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserDAO {

    public String executeSql(String sqlStatement) throws SQLException {
        if (sqlStatement == null || sqlStatement.trim().isEmpty()) {
            return "<p>Please enter an SQL statement.</p>";
        }

        String sqlResult = "";
        sqlStatement = sqlStatement.trim();

        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement()) {

            if (sqlStatement.length() >= 6) {
                String sqlType = sqlStatement.substring(0, 6);

                if (sqlType.equalsIgnoreCase("select")) {
                    // SELECT trả về ResultSet, sau đó chuyển thành bảng HTML.
                    try (ResultSet resultSet = statement.executeQuery(sqlStatement)) {
                        sqlResult = SQLUtil.getHtmlTable(resultSet);
                    }
                } else {
                    // INSERT, UPDATE, DELETE và các lệnh tạo bảng.
                    int i = statement.executeUpdate(sqlStatement);
                    if (i == 0) {
                        sqlResult = "<p>The statement executed successfully.</p>";
                    } else {
                        sqlResult = "<p>The statement executed successfully.<br>"
                                + i + " row(s) affected.</p>";
                    }
                }
            }
        }

        return sqlResult;
    }
}
