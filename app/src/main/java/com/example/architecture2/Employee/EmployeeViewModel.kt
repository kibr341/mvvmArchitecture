package com.example.architecture2.Employee
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

class EmployeeViewModel(private val employeeRepository: EmployeeRepository): ViewModel() {
    private val _employees= MutableStateFlow<List<Employee>>(emptyList())
    val employees =_employees.asStateFlow()

    fun fetchEmployees() {
        viewModelScope.launch {
//            val response: List<Employee> =employeeRepository.employeeApi
            _employees.update {
                employeeRepository.getAllEmployee()
            }
        }
    }
}