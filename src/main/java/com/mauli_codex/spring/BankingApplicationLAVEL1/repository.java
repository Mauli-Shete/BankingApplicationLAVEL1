package com.mauli_codex.spring.BankingApplicationLAVEL1;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;
import org.springframework.stereotype.Repository;

@Repository
public interface  repository extends JpaRepository<Account, Long> {

} 
    

