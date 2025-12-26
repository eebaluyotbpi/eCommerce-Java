package com.tight.coupling;

public class UserManager {
//    Tight coupling is happening here

    private final UserDatabase userDatabase = new UserDatabase();

    public String getUserInfo() {
        return userDatabase.getUserDetails();
    }
}
