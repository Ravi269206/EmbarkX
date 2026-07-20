package com.loose.coupling;

public class UserDatabaseProvider implements UserProvider{

    @Override
    public String getUserDetails() {
        return "User details from database";
    }
}
