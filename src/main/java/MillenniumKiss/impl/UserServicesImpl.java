package MillenniumKiss.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import MillenniumKiss.entity.User;
import MillenniumKiss.repository.UserRepository;
import MillenniumKiss.services.UserServices;

@Service
public class UserServicesImpl implements UserServices{
	@Autowired
    private UserRepository userRepository;

    @Override
    public User login(String username, String password) {

        return userRepository.findByUsernameAndPassword(username, password);
    }

   
	@Override
	public User saveuser(User user) {
		return userRepository.save(user);

}


}