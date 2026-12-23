package com.example.lab6.Controller;

import com.example.lab6.Api.ApiResponse;
import com.example.lab6.Model.Employee;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    //Create new Array List
    ArrayList<Employee> employees = new ArrayList<>();

    //point 1:Get all
    @GetMapping("/get")
    public ResponseEntity<?> getEmployees(){
        return ResponseEntity.status(200).body(employees);
    }

    //point 2:Add new Employee
    @PostMapping("/add")
    public ResponseEntity<?> addEmployees(@RequestBody @Valid Employee employee, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        employees.add(employee);
        return ResponseEntity.status(200).body(new ApiResponse("add employee successfully"));
    }

    //point 3:Update exist employee
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Integer id, @RequestBody @Valid Employee employee, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        for(Employee e : employees){
            if(e.getId().equals(id)){
                employees.set(employees.indexOf(e), employee);
                return ResponseEntity.status(200).body(new ApiResponse("update employee successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }

    //point 4:Delete exist employee
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Integer id){
        for(Employee employee : employees){
            if(employee.getId().equals(id)){
                employees.remove(employee);
                return ResponseEntity.status(200).body(new ApiResponse("delete employee successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }

    //point 5:Search employee by position
    @GetMapping("/search/{position}")
    public ResponseEntity<?> search(@PathVariable String position){
        if(!position.equals("supervisor") && !position.equals("coordinator")){
            return ResponseEntity.status(400).body(new ApiResponse("Position must be supervisor or coordinator only"));
        }
        ArrayList<Employee> resultPosition = new ArrayList<>();
        for(Employee employee : employees){
            if(employee.getPosition().equals(position)){
                resultPosition.add(employee);
            }
        }
        if(resultPosition.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no employee in this position"));
        }
        return ResponseEntity.status(200).body(resultPosition);
    }

    //point 6:Get employee by age Range
    @GetMapping("/age/{min}/{max}")
    public ResponseEntity<?> getByAge(@PathVariable int min, @PathVariable int max){
        if(min < 0 || min > max){
            return ResponseEntity.status(400).body(new ApiResponse("min and max age must be valid"));
        }
        ArrayList<Employee> resultAge = new ArrayList<>();
        for(Employee employee : employees){
            if(employee.getAge() >= min && employee.getAge() <= max){
                resultAge.add(employee);
            }
        }
        if(resultAge.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no employee in this range of age"));
        }
        return ResponseEntity.status(200).body(resultAge);
    }

    //point 7:Apply for Annual leave
    @PutMapping("/apply-leave/{id}")
    public ResponseEntity<?> applyLeave(@PathVariable Integer id){
        for(Employee employee : employees){
            if(employee.getId().equals(id)){
                if(employee.isOnLeave()){
                    return ResponseEntity.status(400).body(new ApiResponse("Employee is already on leave"));
                }
                if(employee.getAnnualLeave() < 1){
                    return ResponseEntity.status(400).body(new ApiResponse("Employee has no annual leave"));
                }
                employee.setOnLeave(true);
                employee.setAnnualLeave(employee.getAnnualLeave() - 1);
                return ResponseEntity.status(200).body(new ApiResponse("apply for annual leave successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }

    //point 8:Get employee with no annual leave
    @GetMapping("/no-leave")
    public ResponseEntity<?> getNoAnnualLeave(){
        ArrayList<Employee> resultLeave = new ArrayList<>();
        for(Employee employee : employees){
            if(employee.getAnnualLeave() == 0){
                resultLeave.add(employee);
            }
        }
        if(resultLeave.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no employee with no annual leave"));
        }
        return ResponseEntity.status(200).body(resultLeave);
    }

//point 9:Promote employee
    @PutMapping("/promote/{supervisorId}/{employeeId}")
    public ResponseEntity<?> promoteEmployee(@PathVariable Integer supervisorId, @PathVariable Integer employeeId){
        boolean isSupervisor = false;
        for(Employee employee : employees){
            if(employee.getId().equals(supervisorId) && employee.getPosition().equals("supervisor")){
                isSupervisor = true;
            }
        }
        if(!isSupervisor){
            return ResponseEntity.status(400).body(new ApiResponse("Only supervisor can promote employee"));
        }
        for(Employee employee : employees){
            if(employee.getId().equals(employeeId)){
                if(employee.getPosition().equals("coordinator")){
                    if(employee.getAge() < 30){
                        return ResponseEntity.status(400).body(new ApiResponse("Employee age must be at least 30"));
                    }
                    if(employee.isOnLeave()){
                        return ResponseEntity.status(400).body(new ApiResponse("Employee is on leave"));
                    }
                    employee.setPosition("supervisor");
                    return ResponseEntity.status(200).body(new ApiResponse("promote employee successfully"));
                }
                return ResponseEntity.status(400).body(new ApiResponse("Employee is already supervisor"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }
}
