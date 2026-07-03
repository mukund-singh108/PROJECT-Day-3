package com.example.demo.reposatory;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.demo.entity.Login;

public interface LoginRepo extends JpaRepository<Login, String>{

}