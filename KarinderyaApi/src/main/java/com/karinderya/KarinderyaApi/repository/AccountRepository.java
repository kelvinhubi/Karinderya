package com.karinderya.KarinderyaApi.repository;

import com.karinderya.KarinderyaApi.model.entity.Accounts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Accounts, Long> {
    List<Accounts> findByUsernameAndPassword(String username, String password);

    boolean existsByUsernameAndPassword(String username, String password);
}
