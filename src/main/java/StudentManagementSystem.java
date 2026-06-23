import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentManagementSystem
{

    public void menuShow()
    {
        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====\n" +
                "1. Add Student\n" +
                "2. View Students\n" +
                "3. Update Student Age\n" +
                "4. Delete Student\n" +
                "5. Count Students\n" +
                "6. Exit" +
                "\n" +
                "Enter Choice:");
    }
    public static void main(String[] args)
    {
        try{

        String url="jdbc:mysql://localhost:3306/jdbcdemo";
        String username="root";
        String password ="Alpha1234@";

            Connection conn = DriverManager.getConnection(url, username, password);


        Scanner sc = new Scanner(System.in);
        StudentManagementSystem choice = new StudentManagementSystem();


        while(true)
        {
            choice.menuShow();
            int n= sc.nextInt();
            System.out.println("YOU CHOSE:" + " " + n);
            if(n==1)
            {
                System.out.println("Enter Name:");
                sc.nextLine();
               String name= sc.nextLine();
                System.out.println("Enter Age:");
               int age= sc.nextInt();
               System.out.println("Student Added:\n" +
                      name +" "+age);



               String sql="insert into students(name,age) values(?,?)";
               PreparedStatement pstmt = conn.prepareStatement(sql);
               pstmt.setString(1,name);
               pstmt.setInt(2,age);
               int rowsAffected = pstmt.executeUpdate();
               System.out.println("rows affected were:"+ rowsAffected);




            }
            else if(n==2)
            {
                String sql= "select* from students";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery();
                while(rs.next())
                {
                    int id= rs.getInt("ID");
                    String name= rs.getString("name");
                    int age= rs.getInt("age");
                    System.out.println(
                            "ID: " + id +
                                    " | Name: " + name +
                                    " | Age: " + age
                    );
                }

            }
            else if(n==3)
            {
                System.out.println("Enter the Student name to change their age");
                sc.nextLine();
                String nameTaken = sc.nextLine();
                System.out.println("Enter the updated age");
                int updAge = sc.nextInt();
                String sql= "update students set age=(?) where name=(?)";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setInt(1,updAge);
                pstmt.setString(2,nameTaken);
                int rowsAffected = pstmt.executeUpdate();
                System.out.println("rows affected were:"+ rowsAffected);

            }
            else if(n==4)
            {
                System.out.println("Enter the name of student you want to delete from table:");
                sc.nextLine();
                String delStud = sc.nextLine();
                String sql= "delete from students where name = ?";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1,delStud);
                int rowsAffected = pstmt.executeUpdate();
                System.out.println("rows affected were:"+ rowsAffected);


            }
            else if(n==5)
            {
                String sql= "select count(*) as total from students";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery();
                int total=0;
                if(rs.next())
                {
                    total = rs.getInt("total");
                }
                System.out.println("The number of students in the database is:"+ total);

            }

            else if (n == 6)
            {
                sc.close();
                conn.close();
                System.out.println("GOODBYE");
                break;
            }
            else
            {
                System.out.println("Invalid Choice");
            }
        }

    }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
