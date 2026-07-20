package com.loose.coupling;

public class UserWebServiceProvider implements UserProvider{

    @Override
    public String getUserDetails() {
        return "User details from web service";
    }

}
