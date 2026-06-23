import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DatabaseConnection
{
    public static void main(String[] args)
    {
        String url="jdbc:mysql://localhost:3306/jdbcdemo";
        String username="root";
        String password ="Alpha1234@";
        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            String sql = "delete from students where name = ?";

            PreparedStatement pstmt = conn.prepareStatement(sql);
           // pstmt.setInt(1, 16);
            pstmt.setString(1,"Arjun");

int rowsAffected = pstmt.executeUpdate();
           /* ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("ID");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                System.out.println(id + " " + name + " " + age);
            }*/
            System.out.println("rows affected were:"+ rowsAffected);
          //  ResultSet rs = pstmt.executeQuery();

           /* if(rs.next())
            {
                int total = rs.getInt("total");

                System.out.println("Total Students: " + total);
            }
            conn.close();*/
        }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
    }





