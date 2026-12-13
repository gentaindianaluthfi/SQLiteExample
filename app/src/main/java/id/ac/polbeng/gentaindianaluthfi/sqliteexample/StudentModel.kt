package id.ac.polbeng.gentaindianaluthfi.sqliteexample

import java.io.Serializable

data class StudentModel (
    val nim: String,
    val name: String,
    val age: String
) : Serializable
