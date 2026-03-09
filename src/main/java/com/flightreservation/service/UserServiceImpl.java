package com.flightreservation.service;

import com.flightreservation.dao.UserDao;
import com.flightreservation.model.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flightreservation.exception.EmailAlreadyExistsException;

// BCrypt import
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public void register(User user) {

        if(userDao.findByEmail(user.getEmail()) != null){
            throw new EmailAlreadyExistsException("Email already exists");
        }

        
        String hashedPassword = passwordEncoder.encode(user.getPassword());

        user.setPassword(hashedPassword);

        userDao.save(user);
    }

    @Override
    public User login(String email,String password) {

        
        User user = userDao.findByEmail(email);

        if(user == null){
            return null;
        }

        
        if(passwordEncoder.matches(password, user.getPassword())){
            return user;
        }

        return null;
    }

    @Override
    public boolean emailExists(String email) {
        return userDao.findByEmail(email) != null;
    }
}