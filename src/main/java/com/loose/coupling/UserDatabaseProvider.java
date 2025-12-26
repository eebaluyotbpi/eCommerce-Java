package com.loose.coupling;

// A - MySQL, PostgreSQL
// B - MongoDB,

public class UserDatabaseProvider implements UserDataProvider {
    @Override
    public String getUserDetails(){
        // Direct Access from DB
        return "Details from DB Mongo";
    }
}
