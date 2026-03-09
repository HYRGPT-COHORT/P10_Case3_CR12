package com.flightreservation.controller;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import com.flightreservation.exception.EmailAlreadyExistsException;
import com.flightreservation.model.User;
import com.flightreservation.service.UserService;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RunWith(org.mockito.junit.MockitoJUnitRunner.class)
public class AuthControllerSignupTest {

    @InjectMocks
    private AuthController authController;

    @Mock
    private UserService userService;

    @Mock
    private BindingResult bindingResult;

    @Mock
    private Model model;

    @Mock
    private RedirectAttributes redirectAttributes;

    private User user;

    @Before
    public void setup(){
        MockitoAnnotations.openMocks(this);
        user = new User();
    }

    // TEST SIGNUP SUCCESS
    @Test
    public void testSignupSuccess(){

        user.setEmail("new@gmail.com");
        user.setPassword("Password@123");
        user.setRole("USER");

        when(bindingResult.hasErrors()).thenReturn(false);
        when(userService.emailExists("new@gmail.com")).thenReturn(false);

        String view = authController.register(user, bindingResult, model, redirectAttributes);

        assertEquals("redirect:/login", view);
    }

    // TEST DUPLICATE EMAIL
//    @Test(expected = EmailAlreadyExistsException.class)
    @Test
    public void testDuplicateEmail(){

        user.setEmail("existing@gmail.com");
        user.setPassword("Password@123");

        when(bindingResult.hasErrors()).thenReturn(false);
        when(userService.emailExists("existing@gmail.com")).thenReturn(true);

        String view = authController.register(user, bindingResult, model, redirectAttributes);

        assertEquals("signup", view);
        
        //authController.register(user, bindingResult, model, redirectAttributes);
    }

    // TEST INVALID PASSWORD FORMAT
    @Test
    public void testInvalidPassword(){

        user.setEmail("test@gmail.com");
        user.setPassword("123");

        when(bindingResult.hasErrors()).thenReturn(false);

        String view = authController.register(user, bindingResult, model, redirectAttributes);

        assertEquals("signup", view);
    }

}