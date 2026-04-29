package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.entity.AdminLogin;


public interface AdminRepository extends JpaRepository<AdminLogin, Integer> {

}
