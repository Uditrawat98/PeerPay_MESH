package com.demo.upimesh.model;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}
// this file provide me the feature to work with database as 
// jpa-repo provides ready made operation such as ..
// save(account), findall(), findbyid, deletebyid, existsbyid
