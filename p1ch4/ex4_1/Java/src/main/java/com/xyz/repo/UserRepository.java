package com.xyzsample.repo;

import com.xyzsample.helper.StringUtil;

public class UserRepository {
    public String findUser(String id) {
        return "User: " + StringUtil.capitalize(id);
    }
}
