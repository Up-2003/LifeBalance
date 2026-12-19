package com.balance.utils.exceptions;

import java.time.LocalDateTime;

public record ErrorResponse(

        boolean success,
        String message,
        //String path,
        LocalDateTime timestamp

) {}