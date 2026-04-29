package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.entity.UserInformation;

public interface UserRepository extends JpaRepository<UserInformation, Integer> {

}
