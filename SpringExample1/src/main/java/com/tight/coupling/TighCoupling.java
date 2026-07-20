package com.tight.coupling;

public class TighCoupling {

    public static void main(String[] args) {
        UserManager userManager = new UserManager();
        System.out.println(userManager.getUserDetails());
    }
}
