package LibraryManagement;

import java.sql.*;
import java.util.Scanner;

public class LibraryDAO {

    static Connection con;

    LibraryDAO() throws Exception {
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/libraryDB",
            "root",
            "your_password"
        );
    }

    void addBook(Book b) throws Exception {
        String sql = "INSERT INTO books VALUES(?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, b.bookId);
        ps.setString(2, b.bookName);
        ps.setString(3, b.author);
        ps.setInt(4, b.availableCopies);

        ps.executeUpdate();
        System.out.println("Book Added Successfully");
    }

    void displayBooks() throws Exception {
        String sql = "SELECT * FROM books";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getInt("bookId") + " " +
                rs.getString("bookName") + " " +
                rs.getString("author") + " " +
                rs.getInt("availableCopies")
            );
        }
    }

    void registerMember(LibraryMember m) throws Exception {
        String type = m instanceof StudentMember ? "Student" : "Faculty";

        String sql = "INSERT INTO members VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, m.memberId);
        ps.setString(2, m.memberName);
        ps.setString(3, type);

        ps.executeUpdate();
        System.out.println("Member Registered Successfully");
        System.out.println("Borrow Limit: " + m.calculateBorrowLimit());
    }

    void searchBook(int id) throws Exception {
        String sql = "SELECT * FROM books WHERE bookId=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println(
                rs.getInt("bookId") + " " +
                rs.getString("bookName") + " " +
                rs.getString("author") + " " +
                rs.getInt("availableCopies")
            );
        } else {
            System.out.println("Book Not Found");
        }
    }

    void updateCopies(int id, int copies) throws Exception {
        String sql = "UPDATE books SET availableCopies = availableCopies + ? WHERE bookId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, copies);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Copies Updated Successfully");
        else
            System.out.println("Book Not Found");
    }

    void displayAvailableBooks() throws Exception {
        String sql = "SELECT * FROM books WHERE availableCopies > 0";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getInt("bookId") + " " +
                rs.getString("bookName") + " " +
                rs.getString("author") + " " +
                rs.getInt("availableCopies")
            );
        }
    }

    public static void main(String[] args) throws Exception {
        LibraryDAO dao = new LibraryDAO();
        Scanner sc = new Scanner(System.in);

        System.out.println("1.Add Book");
        System.out.println("2.Display Books");
        System.out.println("3.Register Student");
        System.out.println("4.Register Faculty");
        System.out.println("5.Search Book");
        System.out.println("6.Issue Book");
        System.out.println("7.Return Book");
        System.out.println("8.Available Books");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Book ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Book Name: ");
                String name = sc.nextLine();

                System.out.print("Author: ");
                String author = sc.nextLine();

                System.out.print("Copies: ");
                int copies = sc.nextInt();

                dao.addBook(new Book(id, name, author, copies));
                break;

            case 2:
                dao.displayBooks();
                break;

            case 3:
                System.out.print("Member ID: ");
                int sid = sc.nextInt();
                sc.nextLine();

                System.out.print("Member Name: ");
                String sname = sc.nextLine();

                dao.registerMember(new StudentMember(sid, sname));
                break;

            case 4:
                System.out.print("Member ID: ");
                int fid = sc.nextInt();
                sc.nextLine();

                System.out.print("Member Name: ");
                String fname = sc.nextLine();

                dao.registerMember(new FacultyMember(fid, fname));
                break;

            case 5:
                System.out.print("Enter Book ID: ");
                dao.searchBook(sc.nextInt());
                break;

            case 6:
                System.out.print("Enter Book ID: ");
                dao.updateCopies(sc.nextInt(), -1);
                break;

            case 7:
                System.out.print("Enter Book ID: ");
                dao.updateCopies(sc.nextInt(), 1);
                break;

            case 8:
                dao.displayAvailableBooks();
                break;

            default:
                System.out.println("Invalid Choice");
        }

        con.close();
        sc.close();
    }
}
