package com.tight.coupling;

// A - MySQL, PostgreSQL
// B - MongoDB,

public class UserDatabase {
    public String getUserDetails(){
        // Direct Access from DB
        return "Details from DB";
    }
}
