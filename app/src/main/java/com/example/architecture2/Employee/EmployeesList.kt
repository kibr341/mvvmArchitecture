package com.example.architecture2.Employee
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import coil3.compose.AsyncImage

@Composable
fun EmployeeList( modifier: Modifier = Modifier, employees: List<Employee>) {
    LazyColumn(
        modifier.fillMaxSize()

    ) {

        items(employees) { emp ->
            EmployeeItem(employee = emp)

        }
    }
}
@Composable
fun EmployeeItem( modifier: Modifier= Modifier,  employee: Employee ){
    Card( Modifier.fillMaxSize()){
        ConstraintLayout(Modifier.fillMaxWidth()) {
            val (imgRef, nameRef, ageRef, salRef, idRef) = createRefs()
            AsyncImage(model= employee.profileImage,
                contentDescription = "Employee image",
                modifier = Modifier.
                size(80.dp).
                constrainAs(imgRef) {
                start.linkTo(parent.start, margin = 16 .dp)
                    top.linkTo(parent.top, margin = 16.dp)
            }

            )
            Text("employee.employeeName",
            modifier= Modifier.constrainAs(nameRef){
                start.linkTo(imgRef.end, margin = 8.dp)
                top.linkTo(parent.top, margin = 16.dp)
            }) //
            Text(employee.employeeSalary,
                modifier= Modifier.constrainAs(salRef) {
                    start.linkTo(imgRef.end, margin = 8.dp)
                    top.linkTo(parent.bottom, margin = 4.dp)
                })
            Text(employee.employeeAge,
                modifier= Modifier.constrainAs(ageRef) {
                    start.linkTo(imgRef.end, margin = 8.dp)
                    top.linkTo(parent.top, margin = 16.dp)
                })


            Text("Usd${employee.employeeSalary}",modifier= Modifier.constrainAs(idRef) {
                start.linkTo(imgRef.end, margin = 8.dp)
                top.linkTo(parent.top, margin = 16.dp)
                end.linkTo(parent.end, margin = 16.dp)
            })
        }
    }
}
