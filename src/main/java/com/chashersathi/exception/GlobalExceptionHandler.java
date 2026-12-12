
package com.chashersathi.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidCropDataException.class)
    public String handleInvalidCropData(
            InvalidCropDataException exception, Model model) {

        model.addAttribute("errorMessage", exception.getMessage());
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneralException(Exception exception, Model model) {

        model.addAttribute("errorMessage", "দুঃখিত, একটি সমস্যা হয়েছে। আবার চেষ্টা করো।");
        return "error";
    }
}
