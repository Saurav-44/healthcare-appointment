package com.medibook.healthcare_appointment.repository;

import com.medibook.healthcare_appointment.enums.AuthProviderType;
import com.medibook.healthcare_appointment.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {


  Optional<User> findByUsername(String username);

  Optional<User> findByProviderIdAndProviderType(String providerId, AuthProviderType providerType);
}