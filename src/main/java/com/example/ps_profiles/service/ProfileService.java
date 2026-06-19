package com.example.ps_profiles.service;

import com.example.ps_profiles.entity.Profile;
import com.example.ps_profiles.repository.ProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileService {
    private final ProfileRepository profileRepository; //accessed within same class and constant

    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public Profile createProfile(Profile profile) {
        return profileRepository.save(profile);
    }
    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }
    public Profile getProfileById(Long id) {
        return profileRepository.findById(id).orElse(null);
    }
}
