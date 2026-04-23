package com.example.architecture2.Employee

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create


const val BASE_URL = "https://dummy.restapiexample.com/api/v1/"


object Network {

    val retrofit = Retrofit
        .Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    val employeeApi = retrofit.create<EmployeeApi>()


}