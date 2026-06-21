package com.nihalramtripathi.oauthplayground;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserDetailsController {


    @GetMapping("/")
    public String defaultHomePageMethod(){
        return "Hello, you are logged in";
    }

    @GetMapping("/users")
    public String getUserDetails(){
        return "fetched the details of successfully";
    }
}
