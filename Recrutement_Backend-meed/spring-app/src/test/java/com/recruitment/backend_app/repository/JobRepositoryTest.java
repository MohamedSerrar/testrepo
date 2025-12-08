package com.recruitment.backend_app.repository;

import com.recruitment.backend_app.model.Job;
import com.recruitment.backend_app.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class JobRepositoryTest {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    private User recruiter;

    @BeforeEach
    void setUp() {
        recruiter = new User();
        recruiter.setEmail("recruiter@example.com");
        recruiter.setPassword("password123");
        recruiter.setFirstName("Jane");
        recruiter.setLastName("Smith");
        recruiter.setRole(User.Role.RECRUITER);
        recruiter = userRepository.save(recruiter);

        Job job1 = new Job();
        job1.setTitle("Java Developer");
        job1.setDescription("Looking for Java developers");
        job1.setRecruiter(recruiter);
        job1.setStatus(Job.Status.OPEN);
        jobRepository.save(job1);

        Job job2 = new Job();
        job2.setTitle("Python Developer");
        job2.setDescription("Looking for Python developers");
        job2.setRecruiter(recruiter);
        job2.setStatus(Job.Status.OPEN);
        jobRepository.save(job2);
    }

    @Test
    void findByStatus_ReturnsOpenJobs() {
        Page<Job> jobs = jobRepository.findByStatus(Job.Status.OPEN, PageRequest.of(0, 10));
        
        assertThat(jobs.getContent()).hasSize(2);
    }

    @Test
    void findByRecruiter_ReturnsRecruiterJobs() {
        Page<Job> jobs = jobRepository.findByRecruiter(recruiter, PageRequest.of(0, 10));
        
        assertThat(jobs.getContent()).hasSize(2);
    }

    @Test
    void searchByKeyword_FindsMatchingJobs() {
        Page<Job> jobs = jobRepository.searchByKeyword("Java", PageRequest.of(0, 10));
        
        assertThat(jobs.getContent()).hasSize(1);
        assertThat(jobs.getContent().get(0).getTitle()).contains("Java");
    }

    @Test
    void findByRecruiterId_ReturnsCorrectJobs() {
        List<Job> jobs = jobRepository.findByRecruiterId(recruiter.getId());
        
        assertThat(jobs).hasSize(2);
    }
}
