package com.email.writer.Service.Users;


import com.email.writer.ExceptionHandling.Exceptions.SessionInvalidException;
import com.email.writer.Models.EmailRequest;
import com.email.writer.Repository.UserRepository;
import com.email.writer.Service.Auth.RedisAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserStyleService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    RedisAuthService redisAuthService;

    @Transactional
    public void setUserStyle(EmailRequest emailRequest,String passcode){
        String userEmail = redisAuthService.getEmail(passcode);
        if(userEmail==null){throw new SessionInvalidException("Please login");}


        userRepository.updateUserStyleByEmail(userEmail,emailRequest.getUserInput());

        redisAuthService.saveStyle(userEmail,emailRequest.getUserInput());

    }

    }



