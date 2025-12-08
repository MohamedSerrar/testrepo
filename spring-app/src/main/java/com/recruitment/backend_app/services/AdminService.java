package com.recruitment.backend_app.services;

public interface AdminService {
    Object systemStatistics();
    void deleteUserPermanently(Long userId);
    void deactivateUser(Long userId);
}
