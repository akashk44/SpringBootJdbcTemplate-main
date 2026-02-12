package in.ashokit.runner;

import in.ashokit.model.Employee;
import in.ashokit.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MyApplicationRunner implements ApplicationRunner {

    @Autowired
    private EmployeeService employeeService;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        // call save(Employee)
        Employee employee = new Employee();
        employee.setEmpno(12345);
        employee.setEname("ashokit");
        employee.setSal(5000);
        employee.setDeptno(20);
        employeeService.save(employee);
        System.out.println("==**==".repeat(10));

        // call getById(empno)
        Employee employee1 = employeeService.getById(7788);
        System.out.println(employee1);
        System.out.println("==**==".repeat(10));

        // call getAll()
        List<Employee> employees = employeeService.getAll();
        employees.forEach(System.out::println);

    }
}
