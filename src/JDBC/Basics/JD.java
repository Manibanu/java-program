package JDBC.Basics;


import java.sql.*;

public class JD {
    private static final String url="jdbc:mysql://localhost:3306/SMS3";
    private static final String userName="root";
    private static final String password ="Bhanurb@2005";

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                url, userName, password
        );
        Statement st=con.createStatement();//there are 2type for curd operations;   executequery(queryname)--for retrieving    ececuteupdate(queryname);--for delete,update,read,create
       /* String query="SELECT * FROM  students";
        ResultSet rs=st.executeQuery(query);

        while(rs.next()){
            int id=rs.getInt("id");
            String name=rs.getString("name");
            String email=rs.getString("email");
            int marks=rs.getInt("marks");

            System.out.println(id);
            System.out.println(name);
            System.out.println(email);
            System.out.println(marks);
        }*/
        // Inserting values//

       /* String query=String.format("insert into students (id,name,email,marks) values (%d,'%s','%s',%d)",2,"venne","k",98);
        int myRes=st.executeUpdate(query);

        if(myRes>0){
            System.out.println("success");

        }else {
            System.out.println("fail");
        }
        */
        //update
        /*String query = String.format("Update Students SET marks =%d where id=%d",90,2);
        int res=st.executeUpdate(query);
        if(res>0){
            System.out.println("success");
        } else{
            System.out.println("fail");
        }*/
        //delete

      //  String query=String.format("Delete from students where id=%d",2);
        String query = "DELETE FROM students WHERE id=2";
        st.executeUpdate(query);
//        String query = "DELETE FROM students WHERE id=2";
//        DELETE FROM students WHERE id = 2;
        int rowsFull=st.executeUpdate(query);
        if(rowsFull>0){
            System.out.println("Deleted");
        }else {
            System.out.println("Not Deleted");
        }
    }
}
