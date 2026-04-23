package com.example.architecture2.Employee

class EmployeeRepository(val employeeApi: EmployeeApi) {

    suspend fun getAllEmployee(): List<Employee> {

        return employeeApi.getEmployee()
    }
}