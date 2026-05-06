package com.projectcuagiang.services;

import com.projectcuagiang.payload.SingIn;
import com.projectcuagiang.payload.UserDto;

public interface UserService {

    UserDto CreateUser(UserDto userDto);

    SingIn SingIn(SingIn singIn);
}
