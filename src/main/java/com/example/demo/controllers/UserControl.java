package com.example.demo.controllers;

import com.example.demo.models.CpfDto;
import com.example.demo.models.User;
import com.example.demo.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "user")
public class UserControl {

    @Autowired
    UserService userService;

    @GetMapping(path = "{cpf}")
    public ResponseEntity<?> getUser(@Valid @PathVariable Long   cpf){
     return new ResponseEntity<>(userService.getUserByCpf(cpf), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addUser(@Valid @RequestBody User data){
       CpfDto cpf = userService.validatedCpf(data.getCpf());
       if(cpf.valid()){
           userService.createUser(data);
           return new ResponseEntity<>(HttpStatus.OK);
       }else{
           return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
       }
    }

}
