package com.example.architecture2.Employee

import com.google.gson.annotations.SerializedName

data class Employee (
    @SerializedName("employee_id")
  val  id: String,
  @SerializedName("employee_name")
val employeeName: String,
  @SerializedName("employee_salary")
    val employeeSalary: String,
  @SerializedName("employee_Age")
    val employeeAge: String,
  @SerializedName("employee_profileImage")
    val profileImage: String
)
