package com.loose.coupling;

public class LooseCoupling {

    public static void main(String[] args) {
        // using database to fetch user details
       UserProvider userDatabaseProvider = new UserDatabaseProvider();
       UserManager userManagerwithdb = new UserManager(userDatabaseProvider);
       System.out.println(userManagerwithdb.getUserDetails());

       UserProvider userWebServiceProvider = new UserWebServiceProvider();
       UserManager userManagerWithWebService = new UserManager(userWebServiceProvider);
       System.out.println(userManagerWithWebService.getUserDetails());

       UserProvider userNewDatabaseProvider = new UserNewDataBaseProvider();
       UserManager userManagerWithNewDatabase = new UserManager(userNewDatabaseProvider);
       System.out.println(userManagerWithNewDatabase.getUserDetails());
    }
}
