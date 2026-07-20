package com.loose.coupling;

public class UserManager {

    private UserProvider userProvider;

    public UserManager(UserProvider userProvider)
    {
        this.userProvider = userProvider;
    }
    public String getUserDetails(){
        String userData = userProvider.getUserDetails();
        return userData;
    }
}
