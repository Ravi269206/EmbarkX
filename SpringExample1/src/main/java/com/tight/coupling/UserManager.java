package com.tight.coupling;

public class UserManager {

    private UserDataProvider userDataProvider = new UserDataProvider();

    public String getUserDetails(){
        String userData = userDataProvider.getUserData();
        return userData;
    }
}
