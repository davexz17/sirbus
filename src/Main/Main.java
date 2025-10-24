package Main;

import Config.config;
import java.util.*;

public class Main {
    
     public static void viewUsers() {
        String votersQuery = "SELECT * FROM tbl_user";
        String[] votersHeaders = {"User_id", "User_name", "User_email", "User_role", "User_status"};
        String[] votersColumns = {"User_id", "User_name", "User_email", "User_role", "User_status"};
        db.viewRecords(votersQuery, votersHeaders, votersColumns);
    }


    public static void main(String[] args) {
         try (Scanner sc = new Scanner(System.in)) {
            config database = new config();
            config.connectDB();
            char cont = 0;
        do {
            System.out.println("\n===== FASTFOOD INVENTORY SYSTEM =====");
            System.out.println("1. Login User");
            System.out.println("2. Register User");
            System.out.println("3. View User");
            System.out.println("4. Update User");
            System.out.println("5. Delete User");
            System.out.println("6. Exit");
            
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                    case 1:
                        System.out.print("Enter Email: ");
                        String email = sc.next();
                        System.out.print("Enter Password: ");
                        String pass = sc.next();

                        String hashPass = database.hashPass(pass);

                        while (true) {  
                            String qry = "SELECT * FROM tbl_user WHERE Email = ? AND Password = ?";
                            java.util.List<java.util.Map<String, Object>> result = database.fetchRecords(qry, email, hashPass);

                            if (result.isEmpty()) {
                                System.out.println("INVALID CREDENTIALS");
                                break;
                            } else {
                                java.util.Map<String, Object> user = result.get(0);
                                String stat = user.get("Status").toString();
                                String type = user.get("Role").toString();

                                if (stat.equals("Pending")) {
                                    System.out.println("Account is Pending, Contact the Admin!");
                                    break;
                                } else {
                                    System.out.println("LOGIN SUCCESS!");

                                   if (type.equals("Admin")) {
                                    System.out.println("Welcome, Admin!");
                                       
                                    break;
                                } else if (type.equals("Staff") || type.equalsIgnoreCase("Customer")) {
                                    System.out.println("Welcome, Staff!");                                    
                                     
                                    break;

                                } else {
                                    System.out.println("Unknown user role: " + type);
                                    break;
                                }

                                    
                                }
                            }
                        }
                        break;

                    case 2: {
                        config con = new config();

                        System.out.print("Enter User Name: ");
                        String name = sc.next();

                        String regEmail;
                        while (true) {
                            System.out.print("Enter User Email: ");
                            regEmail = sc.next();

                            String qry = "SELECT * FROM tbl_user WHERE Email = ?";
                            java.util.List<java.util.Map<String, Object>> result = con.fetchRecords(qry, regEmail);

                            if (result.isEmpty()) {
                                break;
                            } else {
                                System.out.println("Email already exists, please enter another.");
                            }
                        }

                       
                        String role = "";
                    OUTER:
                    while (true) {
                        System.out.print("Enter role (1 - Admin / 2 - Staff): ");
                        String roleInput = sc.next();
                        switch (roleInput) {
                            case "1":
                                role = "Admin";
                                break OUTER;
                            case "2":
                                role = "Staff";
                                break OUTER;
                            default:
                                System.out.println("Invalid input! Please enter 1 for Admin or 2 for Staff.");
                                break;
                        }
                    }

                        System.out.print("Enter password: ");
                        String password = sc.next();

                        String hashedPassword = database.hashPass(password);
                        String status = "Pending";

                        String insertSQL = "INSERT INTO tbl_user (User_name, User_email, User_pass, User_role, User_status) VALUES (?, ?, ?, ?)";
                        con.addRecord(insertSQL, name, regEmail,role, hashedPassword);

                        System.out.println("Registration successful! Please wait for Admin approval.");
                        break;
                    }

               case 3:
                        viewUsers();
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        int Id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Your Name: ");
                        String Uname = sc.next();
                        System.out.print("Enter Your Email: ");
                        String Uemail = sc.next();
                        System.out.print("Enter Contact Number: ");
                        String Unumber = sc.next();
                        System.out.print("Role (Admin/Staff): ");
                        String Urole = sc.next();
                        System.out.print("Enter Your Password: ");
                        String Upass = sc.next();

                        String sqlUpdate = "UPDATE tbl_user SET User_name = ?, User_email = ?, User_Role = ?, User_pass = ? WHERE User_id = ?";
                        database.updateRecord(sqlUpdate, Uname, Uemail, Unumber, Urole, Upass, Id);
                        System.out.println("User updated successfully!");
                        break;

                    case 5:
                        System.out.print("Enter ID to DELETE: ");
                        int deleteId = sc.nextInt();
                        String sqlDelete = "DELETE FROM tbl_user WHERE User_id = ?";
                        database.deleteRecord(sqlDelete, deleteId);
                        System.out.println("User deleted successfully!");
                        break;

                    case 6:
                    System.out.println("Exiting...");
                        System.out.println("Thank you! Program ended.");
                    System.exit(0);

                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
                }
                if (choice != 6) {
                    System.out.print("Do you want to continue? (Y/N): ");
                    cont = sc.next().charAt(0);
                }

                } while (cont == 'Y' || cont == 'y');
       }
    }
  
}