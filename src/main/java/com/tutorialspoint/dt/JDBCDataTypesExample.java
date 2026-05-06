package com.tutorialspoint.dt;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
public class JDBCDataTypesExample {
    static final String DB_URL = "jdbc:mysql://localhost/TUTORIALSPOINT";
    static final String USER = "root";
    static final String PASS = "010306";
    static final String QUERY = "SELECT off_id, name, salary, dept FROM Officers";
    static final String UPDATE_QUERY ="UPDATE Officers set salary=? WHERE off_id=?";

    public static void main(String args[]) {

        // prepare the database connection and PreparedStatement using connection
        try(Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
            PreparedStatement pstmt = conn.prepareStatement(UPDATE_QUERY);
        ){
            // set a float value
            pstmt.setFloat( 1, (float)15000.00);
            // set an int value
            pstmt.setInt(2,2 );
            // execute the update query
            pstmt.executeUpdate();

            System.out.println("Update successfully executed.....");

            ResultSet rs = pstmt.executeQuery(QUERY);
            System.out.println("-----------------------------------");
            System.out.println("Showing results from updated table.....");
            while(rs.next()){
                // get the int value in int variable
                int off_id = rs.getInt("off_id");
                System.out.print(off_id + ",");
                // get the varchar value in String variable
                String name =rs.getString("name");
                System.out.print(name + ",");
                // get the float value in float variable
                float sal = rs.getFloat("salary");
                System.out.print(sal + ",");
                String dept = rs.getString("dept");
                System.out.print(dept +"\n");
            }
            System.out.print("------------------------------");
        } catch( SQLException e){
            e.printStackTrace();
        }
    }
}
