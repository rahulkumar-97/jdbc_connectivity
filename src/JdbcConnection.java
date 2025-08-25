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
        String query1 = "select * from student";  // read query
        String query2 = "insert into student values ('5','John Wick','94' )"; // create query
        String query3 = "update student set sname='Rahul' where sno='5'"; // update query
        String query4 = "delete from student where sno='5'"; // delete query
        System.out.println("Connection Established");

        Class.forName("org.postgresql.Driver"); // this statement is optional now.
        Connection con = DriverManager.getConnection(url,uname,pass);  // create connection
        Statement st = con.createStatement();  // create a statement
        ResultSet rs = st.executeQuery(query1);  // here executeQuery method will fetch from db

//        rs.next();  this line puts the pointer at the start of new row.
//        String name = rs.getString("sname");
//        System.out.println("Name of a student is " + name );

       /* //Read query
       while(rs.next()){
            System.out.print(rs.getInt(1) + " - ");
            System.out.print(rs.getString(2) + " - ");
            System.out.println(rs.getInt(3));
        }*/


       /* //Create query
        st.execute(query2);  //new row is added into db
       */

       /* //Update query
        st.execute(query3);  // row 5 is updated
       */

       /* //delete query
       st.execute(query4); // row is deleted
       */



        con.close();
        System.out.println("Connection Closed");




    }
}