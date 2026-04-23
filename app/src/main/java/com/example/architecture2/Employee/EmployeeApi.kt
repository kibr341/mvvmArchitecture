package com.example.architecture2.Employee

import retrofit2.http.GET

interface EmployeeApi {
    @GET("employees")
    suspend fun getEmployee(): List<Employee>
}