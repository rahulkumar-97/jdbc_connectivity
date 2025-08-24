import java.sql.*;

public class JdbcConnection {
    public static void main(String[] args) throws Exception {
        /*
            import the package
            load and register
            create connection
            create statement
            execute the statement/ process the results
            close
            */
        String url = "jdbc:postgresql://localhost:5432/demo";
        String uname = "postgres";
        String pass = "root";
        String query = "select * from student";

        System.out.println("Connection Established");

        Class.forName("org.postgresql.Driver"); // this statement is optional now.
        Connection con = DriverManager.getConnection(url,uname,pass);  // create connection
        Statement st = con.createStatement();  // create a statement
        ResultSet rs = st.executeQuery(query);  // execute the statement
//        rs.next();  this line puts the pointer at the start of new row.
//        String name = rs.getString("sname");
//        System.out.println("Name of a student is " + name );

        while(rs.next()){
            System.out.print(rs.getInt(1) + " - ");
            System.out.print(rs.getString(2) + " - ");
            System.out.println(rs.getInt(3));
        }

        con.close();
        System.out.println("Connection Closed");




    }
}