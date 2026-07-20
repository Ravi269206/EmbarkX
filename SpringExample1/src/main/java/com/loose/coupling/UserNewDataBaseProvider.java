package com.loose.coupling;

public class UserNewDataBaseProvider implements UserProvider{

    @Override
    public String getUserDetails() {
        return "User details from new database";
    }
}
