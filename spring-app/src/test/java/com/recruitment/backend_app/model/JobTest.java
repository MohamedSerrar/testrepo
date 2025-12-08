package com.recruitment.backend_app.model;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

class JobTest {

    @Test
    void job_CanBeCreated() {
        User recruiter = new User();
        recruiter.setId(1L);
        
        Job job = new Job();
        job.setTitle("Java Developer");
        job.setDescription("Looking for Java developers");
        job.setLocation("Remote");
        job.setType(Job.JobType.FULL_TIME);
        job.setRequiredSkills(Arrays.asList("Java", "Spring"));
        job.setRecruiter(recruiter);

        assertThat(job.getTitle()).isEqualTo("Java Developer");
        assertThat(job.getType()).isEqualTo(Job.JobType.FULL_TIME);
        assertThat(job.getRequiredSkills()).hasSize(2);
    }

    @Test
    void job_DefaultStatus_IsOpen() {
        Job job = new Job();
        
        assertThat(job.getStatus()).isEqualTo(Job.Status.OPEN);
    }
}
