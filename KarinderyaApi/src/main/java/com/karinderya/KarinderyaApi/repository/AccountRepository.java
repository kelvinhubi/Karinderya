package com.karinderya.KarinderyaApi.repository;

import com.karinderya.KarinderyaApi.model.entity.Accounts;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Accounts, Long> {
    List<Accounts> findByUsernameAndPassword(String username, String password);

    boolean existsByUsernameAndPassword(String username, String password);

    Optional<Accounts> findFirstByUsernameAndPassword(String username, String password);
}
