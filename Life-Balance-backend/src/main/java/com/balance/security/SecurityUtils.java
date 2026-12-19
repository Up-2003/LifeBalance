package com.balance.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


public class SecurityUtils {


    // For authenticated user
    public static Long getCurrentUserId(){


        Long userId = getNullableUserId();


        if(userId == null){

            throw new RuntimeException(
                    "User not authenticated"
            );

        }


        return userId;

    }



    // For optional authentication
    public static Long getNullableUserId(){


        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();



        if(authentication == null){
            return null;
        }



        if(!authentication.isAuthenticated()){
            return null;
        }



        Object principal =
                authentication.getPrincipal();



        if(principal instanceof UserPrincipal user){


            return user
                    .getAccount()
                    .getId();

        }


        return null;

    }

}