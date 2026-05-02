package com.xyzsample.endpoint;

import com.xyzsample.helper.StringUtil;

public class UserController {
    public String getUser(String id) {
        return "Response: " + StringUtil.capitalize(id);
    }
}
