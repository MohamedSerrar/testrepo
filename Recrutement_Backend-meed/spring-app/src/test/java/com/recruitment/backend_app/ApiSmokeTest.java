package com.recruitment.backend_app;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.recruitment.backend_app.model.Job;
import com.recruitment.backend_app.model.User;
import com.recruitment.backend_app.repository.ApplicationRepository;
import com.recruitment.backend_app.repository.JobRepository;
import com.recruitment.backend_app.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.greaterThan;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ApiSmokeTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    private User recruiter;
    private User applicant;
    private Job job;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setupData() {
        applicationRepository.deleteAll();
        jobRepository.deleteAll();
        userRepository.deleteAll();

        recruiter = new User();
        recruiter.setEmail("recruiter@test.com");
        recruiter.setPassword("password");
        recruiter.setFirstName("Rita");
        recruiter.setLastName("Recruiter");
        recruiter.setRole(User.Role.RECRUITER);
        recruiter = userRepository.save(recruiter);

        applicant = new User();
        applicant.setEmail("applicant@test.com");
        applicant.setPassword("password");
        applicant.setFirstName("Alice");
        applicant.setLastName("Applicant");
        applicant.setRole(User.Role.APPLICANT);
        applicant = userRepository.save(applicant);

        job = new Job();
        job.setTitle("Java Developer");
        job.setDescription("Build APIs");
        job.setLocation("Remote");
        job.setType(Job.JobType.FULL_TIME);
        job.setStatus(Job.Status.OPEN);
        job.setRecruiter(recruiter);
        job = jobRepository.save(job);
    }

    @Test
    void getOpenJobs_returnsJobs() throws Exception {
        mockMvc.perform(get("/api/jobs").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(greaterThan(0)))
                .andExpect(content().string(containsString("Java Developer")));
    }

    @Test
    void applyToJob_createsApplication() throws Exception {
        record ApplyRequest(Long jobId, String coverLetter, String cvPath) {}
        ApplyRequest request = new ApplyRequest(job.getId(), "I am a great fit", "/cvs/test.pdf");

        mockMvc.perform(post("/api/applications")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-User-Id", applicant.getId())
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.jobTitle").value("Java Developer"))
                .andExpect(jsonPath("$.applicantId").value(applicant.getId()));
    }
}
