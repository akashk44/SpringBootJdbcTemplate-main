package in.ashokit.repository;

import in.ashokit.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void save(Employee employee) {
        String sql = "INSERT INTO EMP VALUES(?, ?, ?, ?)";
        jdbcTemplate.update(sql, employee.getEmpno(), employee.getEname(), employee.getSal(), employee.getDeptno());
        System.out.println("Employee has saved successfully");
    }

    public Employee findById(int empno) {

        String sql = "SELECT * FROM EMP WHERE empno = ?";

        RowMapper<Employee> rowMapper = (rs, rowNum) -> {
            Employee employee = new Employee();
            employee.setEmpno(rs.getInt("empno"));
            employee.setEname(rs.getString("ename"));
            employee.setSal(rs.getInt("sal"));
            employee.setDeptno(rs.getInt("deptno"));
            return employee;
        };

       List<Employee> list = jdbcTemplate.query(sql, rowMapper, empno);
       return list.get(0);
    }

    public List<Employee> findAll() {
        String sql = "SELECT * FROM EMP";

        RowMapper<Employee> rowMapper = (rs, rowNum) -> {
            Employee employee = new Employee();
            employee.setEmpno(rs.getInt("empno"));
            employee.setEname(rs.getString("ename"));
            employee.setSal(rs.getInt("sal"));
            employee.setDeptno(rs.getInt("deptno"));
            return employee;
        };

        return jdbcTemplate.query(sql, rowMapper);

    }
}
