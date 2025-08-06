package utilities;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class JDBCTest2 {
    public static void main(String[] args) throws SQLException {
        JDBCUtils.connectToDB(
                "jdbc:postgresql://localhost:5432/HR_production",
                "postgres",
                "ADMIN"
        );
        String queryToAddNewDepartment = "insert into departments (department_id, department_name, location_id) values (22, 'TestDepartment', 1800)";
        String queryToDeleteDepartment = "delete from departments where department_name = 'TestDepartment'";
        String queryToUpdateDepartment = "update departments set department_name = 'Information Technology'";
        String queryToGetFNameLNameForLessThan5000 = "select first_name, last_name from employees where salary < 5000";


        List< Map<String, Object>> myData = JDBCUtils.executeQuery("select employees.first_name, employees.salary, departments.department_name\n" +
                "from employees\n" +
                "join departments\n" +
                "on employees.department_id = departments.department_id\n" +
                "where salary > 10000");

        for(Map<String, Object> el : myData){
            System.out.println(el);
        }

        System.out.println("_________________________________________________________________________________________");

        for(Map<String, Object> el : myData){
            if(el.get("department_name").toString().equals("Executive")) System.out.println(el.get("first_name").toString());
        }


    }

}
