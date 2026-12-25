package com.example.sample_CI_CD.Controller;


import org.springframework.web.bind.annotation.*;


@RestController
public class StudentController {

    @GetMapping("/wish")
    public String greeting(){
        return " Merry Christmas";
    }

}
