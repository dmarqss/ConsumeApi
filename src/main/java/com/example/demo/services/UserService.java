package com.example.demo.services;

import com.example.demo.configs.ApiProperties;
import com.example.demo.models.CpfDto;
import com.example.demo.models.User;
import com.example.demo.repositorys.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;


@Service
public class UserService {
    @Autowired
    UserRepository userRepository;


    @Value("${api.token}")
    private String token;

    @Autowired
    WebClient webClient;


    public User getUserByCpf(Long cpf){
        return userRepository.findByCpf(cpf);
    }

    public void createUser(User data){
        userRepository.save(data);
    }

    public CpfDto validatedCpf(Long cpf){
        String url = "https://api.invertexto.com/v1/validator?token=%s&value=%s&type=cpf";
        return webClient
                .get()
                .uri(String.format(url, token, cpf))
                .retrieve()
                .bodyToMono(CpfDto.class)
                .block();
    }
}
