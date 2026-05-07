import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestDB {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 必须和你 Web 项目里的一模一样
            String url = "jdbc:mysql://localhost:3306/bookstore?useSSL=false&serverTimezone=UTC&characterEncoding=utf8&allowPublicKeyRetrieval=true";
            String username = "root";
            String password = "NewPassword123!"; // 必须和你命令行登录的一模一样

            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("✅ 数据库连接成功！");

            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery("select * from category");
            while (rs.next()) {
                System.out.println("分类：" + rs.getString("name"));
            }

            rs.close();
            stat.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}