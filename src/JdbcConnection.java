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

//        here starts PreparedStatement tutorial

        int sid = 101;  // these variable names can be different from column names in db, just the type of variable should match with db.
        String sname = "Bella";
        int marks = 65;

        String url = "jdbc:postgresql://localhost:5432/demo";
        String uname = "postgres";
        String pass = "root";
        String query = "insert into student values(?,?,?)";

        Connection con = DriverManager.getConnection(url,uname,pass);

        PreparedStatement st = con.prepareStatement(query);
        st.setInt(1, sid);  // this takes column number and variable name
        st.setString(2, sname);
        st.setInt(3, marks);

        st.execute();

        con.close();




    }
}