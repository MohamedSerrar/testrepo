package com.recruitment.backend_app.repositories;

import com.recruitment.backend_app.Models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private UserRepository userRepository;

    private User activeRecruiter;
    private User activeApplicant;
    private User inactiveRecruiter;
    private User inactiveApplicant;

    @BeforeEach
    void setUp() {
        activeRecruiter = new User();
        activeRecruiter.setEmail("recruiter@test.com");
        activeRecruiter.setRole(User.UserRole.RECRUITER);
        activeRecruiter.setIsActive(true);
        
        activeApplicant = new User();
        activeApplicant.setEmail("applicant@test.com");
        activeApplicant.setRole(User.UserRole.APPLICANT);
        activeApplicant.setIsActive(true);
        
        inactiveRecruiter = new User();
        inactiveRecruiter.setEmail("inactive.recruiter@test.com");
        inactiveRecruiter.setRole(User.UserRole.RECRUITER);
        inactiveRecruiter.setIsActive(false);
        
        inactiveApplicant = new User();
        inactiveApplicant.setEmail("inactive.applicant@test.com");
        inactiveApplicant.setRole(User.UserRole.APPLICANT);
        inactiveApplicant.setIsActive(false);

        entityManager.persistAndFlush(activeRecruiter);
        entityManager.persistAndFlush(activeApplicant);
        entityManager.persistAndFlush(inactiveRecruiter);
        entityManager.persistAndFlush(inactiveApplicant);
    }

    @Test
    void findByEmail_WhenUserExists_ShouldReturnUser() {
        Optional<User> result = userRepository.findByEmail("recruiter@test.com");
        
        assertThat(result).isPresent();
        assertThat(result.get().getEmail()).isEqualTo("recruiter@test.com");
        assertThat(result.get().getRole()).isEqualTo(User.UserRole.RECRUITER);
    }

    @Test
    void findByEmail_WhenUserDoesNotExist_ShouldReturnEmpty() {
        Optional<User> result = userRepository.findByEmail("nonexistent@test.com");
        
        assertThat(result).isEmpty();
    }

    @Test
    void existsByEmail_WhenUserExists_ShouldReturnTrue() {
        boolean exists = userRepository.existsByEmail("recruiter@test.com");
        
        assertThat(exists).isTrue();
    }

    @Test
    void existsByEmail_WhenUserDoesNotExist_ShouldReturnFalse() {
        boolean exists = userRepository.existsByEmail("nonexistent@test.com");
        
        assertThat(exists).isFalse();
    }

    @Test
    void findByRole_List_ShouldReturnUsersWithSpecificRole() {
        List<User> recruiters = userRepository.findByRole(User.UserRole.RECRUITER);
        
        assertThat(recruiters).hasSize(2);
        assertThat(recruiters).allMatch(user -> user.getRole() == User.UserRole.RECRUITER);
    }

    @Test
    void findByRole_Page_ShouldReturnPagedUsersWithSpecificRole() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<User> recruiters = userRepository.findByRole(User.UserRole.RECRUITER, pageable);
        
        assertThat(recruiters.getContent()).hasSize(2);
        assertThat(recruiters.getTotalElements()).isEqualTo(2);
        assertThat(recruiters.getContent()).allMatch(user -> user.getRole() == User.UserRole.RECRUITER);
    }

    @Test
    void findAllActiveUsers_List_ShouldReturnOnlyActiveUsers() {
        List<User> activeUsers = userRepository.findAllActiveUsers();
        
        assertThat(activeUsers).hasSize(2);
        assertThat(activeUsers).allMatch(User::getIsActive);
    }

    @Test
    void findAllActiveUsers_Page_ShouldReturnPagedActiveUsers() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<User> activeUsers = userRepository.findAllActiveUsers(pageable);
        
        assertThat(activeUsers.getContent()).hasSize(2);
        assertThat(activeUsers.getTotalElements()).isEqualTo(2);
        assertThat(activeUsers.getContent()).allMatch(User::getIsActive);
    }

    @Test
    void findActiveUsersByRole_List_ShouldReturnActiveUsersWithSpecificRole() {
        List<User> activeRecruiters = userRepository.findActiveUsersByRole(User.UserRole.RECRUITER);
        
        assertThat(activeRecruiters).hasSize(1);
        assertThat(activeRecruiters.get(0).getEmail()).isEqualTo("recruiter@test.com");
        assertThat(activeRecruiters.get(0).getIsActive()).isTrue();
    }

    @Test
    void findActiveUsersByRole_Page_ShouldReturnPagedActiveUsersWithSpecificRole() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<User> activeRecruiters = userRepository.findActiveUsersByRole(User.UserRole.RECRUITER, pageable);
        
        assertThat(activeRecruiters.getContent()).hasSize(1);
        assertThat(activeRecruiters.getTotalElements()).isEqualTo(1);
        assertThat(activeRecruiters.getContent().get(0).getIsActive()).isTrue();
    }

    @Test
    void searchUsers_ShouldReturnUsersMatchingKeyword() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<User> result = userRepository.searchUsers("recruiter", pageable);
        
        assertThat(result.getContent()).hasSize(2);
        assertThat(result.getContent()).allMatch(user -> 
            user.getEmail().toLowerCase().contains("recruiter"));
    }

    @Test
    void searchUsers_WithNonMatchingKeyword_ShouldReturnEmptyPage() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<User> result = userRepository.searchUsers("nonexistent", pageable);
        
        assertThat(result.getContent()).isEmpty();
        assertThat(result.getTotalElements()).isEqualTo(0);
    }

    @Test
    void countByRole_ShouldReturnCorrectCount() {
        long recruiterCount = userRepository.countByRole(User.UserRole.RECRUITER);
        long applicantCount = userRepository.countByRole(User.UserRole.APPLICANT);
        
        assertThat(recruiterCount).isEqualTo(2);
        assertThat(applicantCount).isEqualTo(2);
    }

    @Test
    void countActiveUsers_ShouldReturnCorrectCount() {
        long activeCount = userRepository.countActiveUsers();
        
        assertThat(activeCount).isEqualTo(2);
    }

    @Test
    void updateActiveStatus_ShouldUpdateUserStatus() {
        Long userId = activeRecruiter.getId();
        
        userRepository.updateActiveStatus(userId, false);
        entityManager.flush();
        entityManager.clear();
        
        User updatedUser = entityManager.find(User.class, userId);
        assertThat(updatedUser.getIsActive()).isFalse();
    }

    @Test
    void deactivateUser_ShouldSetUserToInactive() {
        Long userId = activeApplicant.getId();
        
        userRepository.deactivateUser(userId);
        entityManager.flush();
        entityManager.clear();
        
        User updatedUser = entityManager.find(User.class, userId);
        assertThat(updatedUser.getIsActive()).isFalse();
    }

    @Test
    void findEmailsByRole_ShouldReturnEmailsForSpecificRole() {
        List<String> recruiterEmails = userRepository.findEmailsByRole(User.UserRole.RECRUITER);
        
        assertThat(recruiterEmails).hasSize(2);
        assertThat(recruiterEmails).contains("recruiter@test.com", "inactive.recruiter@test.com");
    }

    @Test
    void findAllRecruiterEmails_ShouldReturnAllRecruiterEmails() {
        List<String> emails = userRepository.findAllRecruiterEmails();
        
        assertThat(emails).hasSize(2);
        assertThat(emails).contains("recruiter@test.com", "inactive.recruiter@test.com");
    }

    @Test
    void findAllApplicantEmails_ShouldReturnAllApplicantEmails() {
        List<String> emails = userRepository.findAllApplicantEmails();
        
        assertThat(emails).hasSize(2);
        assertThat(emails).contains("applicant@test.com", "inactive.applicant@test.com");
    }

    @Test
    void findAllBasicInfo_ShouldReturnBasicInfoForAllUsers() {
        List<UserRepository.UserBasicInfo> basicInfoList = userRepository.findAllBasicInfo();
        
        assertThat(basicInfoList).hasSize(4);
        assertThat(basicInfoList.get(0).getId()).isNotNull();
        assertThat(basicInfoList.get(0).getEmail()).isNotNull();
        assertThat(basicInfoList.get(0).getRole()).isNotNull();
        assertThat(basicInfoList.get(0).getIsActive()).isNotNull();
    }

    @Test
    void findBasicInfoByRole_ShouldReturnBasicInfoForSpecificRole() {
        List<UserRepository.UserBasicInfo> basicInfoList = 
            userRepository.findBasicInfoByRole(User.UserRole.RECRUITER);
        
        assertThat(basicInfoList).hasSize(2);
        assertThat(basicInfoList).allMatch(info -> info.getRole() == User.UserRole.RECRUITER);
    }

    @Test
    void findBasicInfoByRole_WithNonExistentRole_ShouldReturnEmptyList() {
        User.UserRole nonExistentRole = User.UserRole.valueOf("ADMIN");
        List<UserRepository.UserBasicInfo> basicInfoList = 
            userRepository.findBasicInfoByRole(nonExistentRole);
        
        assertThat(basicInfoList).isEmpty();
    }
}