package com.example.ps_profiles.repository;

import com.example.ps_profiles.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

}