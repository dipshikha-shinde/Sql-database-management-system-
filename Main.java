import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Main {

    static final String URL =
            "jdbc:mysql://localhost:3306/skillswap";

    static final String USER = "root";

    static final String PASSWORD = "DipsMySQL2001@";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );
                
            while (true) {

                System.out.println("\n===== SkillSwap Menu =====");

                System.out.println("1. Register User");
                System.out.println("2. View Users");
                System.out.println("3. Delete User");
                System.out.println("4. Update User");
                System.out.println("5. Add Skill To User");


                System.out.println("4. Exit");

                System.out.print("Enter Choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                // REGISTER USER
                if (choice == 1) {

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    System.out.print("Enter City: ");
                    String city = sc.nextLine();

                    String query =
                            "INSERT INTO users(full_name,email,password,city) VALUES(?,?,?,?)";

                    PreparedStatement pst =
                            con.prepareStatement(query);

                    pst.setString(1, name);
                    pst.setString(2, email);
                    pst.setString(3, password);
                    pst.setString(4, city);

                    pst.executeUpdate();

                    System.out.println(
                            "\nUser Registered Successfully!"
                    );
                }

                // VIEW USERS
                else if (choice == 2) {

                    String query =
                            "SELECT * FROM users";

                    PreparedStatement pst =
                            con.prepareStatement(query);

                    ResultSet rs =
                            pst.executeQuery();

                    System.out.println("\n===== USERS =====");

                    while (rs.next()) {

                        System.out.println(
                                rs.getInt("id") + " | " +
                                rs.getString("full_name") + " | " +
                                rs.getString("email") + " | " +
                                rs.getString("city")
                        );
                    }
                }
// DELETE USER
else if (choice == 3) {

    System.out.print("Enter User ID to Delete: ");

    int id = sc.nextInt();

    String query =
            "DELETE FROM users WHERE id=?";

    PreparedStatement pst =
            con.prepareStatement(query);

    pst.setInt(1, id);

    int rows = pst.executeUpdate();

    if (rows > 0) {

        System.out.println(
                "\nUser Deleted Successfully!"
        );

    } else {

        System.out.println(
                "\nUser Not Found!"
        );
    }
}
// UPDATE USER
else if (choice == 4) {

    System.out.print("Enter User ID to Update: ");

    int id = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter New Name: ");
    String name = sc.nextLine();

    System.out.print("Enter New City: ");
    String city = sc.nextLine();

    String query =
            "UPDATE users SET full_name=?, city=? WHERE id=?";

    PreparedStatement pst =
            con.prepareStatement(query);

    pst.setString(1, name);
    pst.setString(2, city);
    pst.setInt(3, id);

    int rows = pst.executeUpdate();

    if (rows > 0) {

        System.out.println(
                "\nUser Updated Successfully!"
        );

    } else {

        System.out.println(
                "\nUser Not Found!"
        );
    }
}
// ADD SKILL TO USER
else if (choice == 5) {

    System.out.print("Enter User ID: ");
    int userId = sc.nextInt();

    System.out.print("Enter Skill ID: ");
    int skillId = sc.nextInt();

    String query =
            "INSERT INTO user_skills(user_id, skill_id) VALUES(?,?)";

    PreparedStatement pst =
            con.prepareStatement(query);

    pst.setInt(1, userId);
    pst.setInt(2, skillId);

    pst.executeUpdate();

    System.out.println(
            "\nSkill Added To User Successfully!"
    );
}
                // EXIT
                else if (choice == 6) {

                    System.out.println("Thank You!");

                    break;
                }
                  
                else {

                    System.out.println("Invalid Choice!");
                }
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}