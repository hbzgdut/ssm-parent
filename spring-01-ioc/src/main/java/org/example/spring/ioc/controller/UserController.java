package org.example.spring.ioc.controller;

import lombok.Data;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
@Data
@ToString
public class UserController {
    @Autowired//自动注解
    UserController userController;
}
