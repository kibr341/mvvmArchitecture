package com.example.architecture2

import com.example.architecture2.Employee.Network
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.architecture2.Employee.EmployeeList
import com.example.architecture2.Employee.EmployeeRepository
import com.example.architecture2.Employee.EmployeeViewModel
import com.example.architecture2.ui.theme.Architecture2Theme
import kotlin.getValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Architecture2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val employeeViewModel by viewModels<EmployeeViewModel>(
                        factoryProducer = {
                            object : ViewModelProvider.Factory {
                                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                                    return EmployeeViewModel(EmployeeRepository(Network.employeeApi)) as T
                                }
                            }
                        }
                    )

                    LaunchedEffect(Unit) {
                        employeeViewModel.fetchEmployees()
                    }

                    val employees by employeeViewModel.employees.collectAsStateWithLifecycle()

                    EmployeeList(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                        employees = employees
                    )
                }
            }
        }
    }
}

