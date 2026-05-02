package com.xyz.endpoint;

import com.xyz.helper.StringUtil;
import com.xyz.repo.UserRepository;

public class UserController {
    private UserRepository userRepository = new UserRepository();

    public String getUser(String id) {
        return "Response: " + StringUtil.capitalize(id);
    }

    public String getUser2() { return userRepository.findUser2("2",this); }

    public String getUser3() { return userRepository.findUser3("3",this); }

}
