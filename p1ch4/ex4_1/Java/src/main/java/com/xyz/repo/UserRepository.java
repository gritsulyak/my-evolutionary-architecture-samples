package com.xyz.repo;

import com.xyz.endpoint.UserController;
import com.xyz.helper.StringUtil;

public class UserRepository {

    UserController userControllerInside = new UserController();

    public String findUser(String id) {
        return "User: " + StringUtil.capitalize(id);
    }

    public String findUser2(String id, UserController userController) {
        return "id" + id + " " + userController.getClass().getName();
    }

    public String findUser3(String id, UserController userController) {
        return "id" + id + " " + userController.getUser3();
    }

}
