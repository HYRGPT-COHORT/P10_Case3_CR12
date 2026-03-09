package com.flightreservation.controller;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import javax.servlet.http.HttpSession;

import com.flightreservation.model.User;
import com.flightreservation.service.UserService;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;


import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RunWith(org.mockito.junit.MockitoJUnitRunner.class)
public class AuthControllerLoginTest {

    @InjectMocks
    private AuthController authController;

    @Mock
    private UserService userService;

    @Mock
    private Model model;

    @Mock
    private HttpSession session;

    @Mock
    private RedirectAttributes redirectAttributes;

    private User user;

    @Before
    public void setup() {
        
        user = new User();
    }

    // admin login
    @Test
    public void testAdminLoginSuccess(){

        user.setEmail("admin@gmail.com");
        user.setPassword("Password@123");

        User dbUser = new User();
        dbUser.setRole("ADMIN");

        when(userService.login("admin@gmail.com","Password@123")).thenReturn(dbUser);

        String view = authController.login(user, session, model, redirectAttributes);

        assertEquals("redirect:/admin/dashboard", view);
    }

    // user login
    @Test
    public void testUserLoginSuccess(){

        user.setEmail("user@gmail.com");
        user.setPassword("Password@123");

        User dbUser = new User();
        dbUser.setRole("USER");

        when(userService.login("user@gmail.com","Password@123")).thenReturn(dbUser);

        String view = authController.login(user, session, model, redirectAttributes);

        assertEquals("redirect:/user-dashboard", view);
    }

    // invalid login
    @Test
    public void testInvalidLogin(){

        user.setEmail("wrong@gmail.com");
        user.setPassword("wrong");

        when(userService.login("wrong@gmail.com","wrong")).thenReturn(null);

        String view = authController.login(user, session, model, redirectAttributes);

        assertEquals("login", view);
    }

    // empty email
    @Test
    public void testEmptyEmail(){

        user.setEmail("");
        user.setPassword("Password@123");

        String view = authController.login(user, session, model, redirectAttributes);

        assertEquals("login", view);
        
        verify(model).addAttribute("emailError", "Email is required");
    }
    
  //Empty Password

    @Test
    public void testEmptyPassword(){

        user.setEmail("test@gmail.com");
        user.setPassword("");

        String view = authController.login(user, session, model, redirectAttributes);

        assertEquals("login", view);

        verify(model).addAttribute("passwordError", "Password is required");
    }

    //Test Both Email and Password Empty

    @Test
    public void testEmailAndPasswordEmpty(){

        user.setEmail("");
        user.setPassword("");

        String view = authController.login(user, session, model, redirectAttributes);

        assertEquals("login", view);

        verify(model).addAttribute("emailError", "Email is required");
        verify(model).addAttribute("passwordError", "Password is required");
    }




}