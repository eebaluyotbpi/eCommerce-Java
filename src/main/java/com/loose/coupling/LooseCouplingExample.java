package com.loose.coupling;

public class LooseCouplingExample {
     static void main(String[] args) {


         UserDataProvider databaseProvider = new UserDatabaseProvider();
         UserManager userManagerWithDB = new UserManager(databaseProvider);
         System.out.println(databaseProvider.getUserDetails());

         // Web service

        UserDataProvider wsp = new WebServiceProvider();
        UserManager userManagerWithWSP = new UserManager(wsp);
        System.out.println(wsp.getUserDetails());
        // New DB
        UserDataProvider newDb = new NewDataBase();
        UserManager userManagerWithNewDB = new UserManager(newDb);
         System.out.println(newDb.getUserDetails());
    }
}
