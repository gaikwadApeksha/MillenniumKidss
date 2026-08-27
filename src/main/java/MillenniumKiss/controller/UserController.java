package MillenniumKiss.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import MillenniumKiss.entity.User;
import MillenniumKiss.services.UserServices;

@RestController
@RequestMapping("/api/users")
// @CrossOrigin(origins="http://localhost:5173")
public class UserController {

	 @Autowired
	    private UserServices userServices;

	    @PostMapping("/login")
	    public User login(@RequestBody User user) {

	        return userServices.login(
	                user.getUsername(),
	                user.getPassword()
	        );
	    }

}
