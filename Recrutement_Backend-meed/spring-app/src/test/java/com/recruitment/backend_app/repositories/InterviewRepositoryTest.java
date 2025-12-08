package com.recruitment.backend_app.repositories;

import com.recruitment.backend_app.Models.Application;
import com.recruitment.backend_app.Models.Interview;
import com.recruitment.backend_app.Models.Interview.InterviewStatus;
import com.recruitment.backend_app.Models.Job;
import com.recruitment.backend_app.Models.ApplicantProfile;
import com.recruitment.backend_app.Models.RecruiterProfile;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class InterviewRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private InterviewRepository interviewRepository;

    private Application application1;
    private Application application2;
    private Interview scheduledInterview;
    private Interview completedInterview;
    private Interview cancelledInterview;
    private RecruiterProfile recruiterProfile;
    private ApplicantProfile applicantProfile1;
    private ApplicantProfile applicantProfile2;
    private Job job;

    @BeforeEach
    void setUp() {
        recruiterProfile = new RecruiterProfile();
        entityManager.persistAndFlush(recruiterProfile);

        applicantProfile1 = new ApplicantProfile();
        entityManager.persistAndFlush(applicantProfile1);

        applicantProfile2 = new ApplicantProfile();
        entityManager.persistAndFlush(applicantProfile2);

        job = new Job();
        job.setRecruiterProfile(recruiterProfile);
        entityManager.persistAndFlush(job);

        application1 = new Application();
        application1.setJob(job);
        application1.setApplicantProfile(applicantProfile1);
        entityManager.persistAndFlush(application1);

        application2 = new Application();
        application2.setJob(job);
        application2.setApplicantProfile(applicantProfile2);
        entityManager.persistAndFlush(application2);

        scheduledInterview = new Interview();
        scheduledInterview.setApplication(application1);
        scheduledInterview.setStatus(InterviewStatus.SCHEDULED);
        scheduledInterview.setScheduledAt(LocalDateTime.now().plusDays(1));
        entityManager.persistAndFlush(scheduledInterview);

        completedInterview = new Interview();
        completedInterview.setApplication(application2);
        completedInterview.setStatus(InterviewStatus.COMPLETED);
        completedInterview.setScheduledAt(LocalDateTime.now().minusDays(1));
        entityManager.persistAndFlush(completedInterview);

        cancelledInterview = new Interview();
        cancelledInterview.setStatus(InterviewStatus.CANCELLED);
        cancelledInterview.setScheduledAt(LocalDateTime.now().plusHours(2));
        entityManager.persistAndFlush(cancelledInterview);
    }

    @Test
    void findByApplication_WhenExists_ReturnsInterview() {
        Optional<Interview> result = interviewRepository.findByApplication(application1);

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(scheduledInterview.getId());
    }

    @Test
    void findByApplication_WhenNotExists_ReturnsEmpty() {
        Application newApplication = new Application();
        entityManager.persistAndFlush(newApplication);

        Optional<Interview> result = interviewRepository.findByApplication(newApplication);

        assertThat(result).isEmpty();
    }

    @Test
    void findByApplicationId_WhenExists_ReturnsInterview() {
        Optional<Interview> result = interviewRepository.findByApplicationId(application1.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(scheduledInterview.getId());
    }

    @Test
    void findByApplicationId_WhenNotExists_ReturnsEmpty() {
        Optional<Interview> result = interviewRepository.findByApplicationId(999L);

        assertThat(result).isEmpty();
    }

    @Test
    void existsByApplicationId_WhenExists_ReturnsTrue() {
        boolean result = interviewRepository.existsByApplicationId(application1.getId());

        assertThat(result).isTrue();
    }

    @Test
    void existsByApplicationId_WhenNotExists_ReturnsFalse() {
        boolean result = interviewRepository.existsByApplicationId(999L);

        assertThat(result).isFalse();
    }

    @Test
    void findByStatus_WithPageable_ReturnsPageOfInterviews() {
        Pageable pageable = PageRequest.of(0, 10);

        Page<Interview> result = interviewRepository.findByStatus(InterviewStatus.SCHEDULED, pageable);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getId()).isEqualTo(scheduledInterview.getId());
    }

    @Test
    void findByStatus_WithList_ReturnsListOfInterviews() {
        List<Interview> result = interviewRepository.findByStatus(InterviewStatus.COMPLETED);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(completedInterview.getId());
    }

//     @Test
//     void findByStatus_WhenNoMatches_ReturnsEmptyList() {
//         List<Interview> result = interviewRepository.findByStatus(InterviewStatus.PENDING);
// 
//         assertThat(result).isEmpty();
//     }

    @Test
    void findByStatusOrderByScheduledAtAsc_ReturnsOrderedList() {
        Interview earlyInterview = new Interview();
        earlyInterview.setStatus(InterviewStatus.SCHEDULED);
        earlyInterview.setScheduledAt(LocalDateTime.now().plusHours(1));
        entityManager.persistAndFlush(earlyInterview);

        List<Interview> result = interviewRepository.findByStatusOrderByScheduledAtAsc(InterviewStatus.SCHEDULED);

        assertThat(result).hasSize(2);
        assertThat(result.get(0).getScheduledAt()).isBefore(result.get(1).getScheduledAt());
    }

    @Test
    void findScheduledBetween_ReturnsInterviewsInRange() {
        LocalDateTime from = LocalDateTime.now().minusHours(1);
        LocalDateTime to = LocalDateTime.now().plusHours(3);

        List<Interview> result = interviewRepository.findScheduledBetween(from, to);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(cancelledInterview.getId());
    }

    @Test
    void findScheduledBetween_WhenNoMatches_ReturnsEmptyList() {
        LocalDateTime from = LocalDateTime.now().plusDays(5);
        LocalDateTime to = LocalDateTime.now().plusDays(6);

        List<Interview> result = interviewRepository.findScheduledBetween(from, to);

        assertThat(result).isEmpty();
    }

    @Test
    void findUpcomingFrom_ReturnsUpcomingInterviews() {
        LocalDateTime from = LocalDateTime.now();

        List<Interview> result = interviewRepository.findUpcomingFrom(from);

        assertThat(result).hasSize(2);
    }

    @Test
    void findUpcomingInterviews_ReturnsScheduledUpcomingInterviews() {
        List<Interview> result = interviewRepository.findUpcomingInterviews();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(scheduledInterview.getId());
    }

    @Test
    void findOverdueInterviews_ReturnsOverdueScheduledInterviews() {
        Interview overdueInterview = new Interview();
        overdueInterview.setStatus(InterviewStatus.SCHEDULED);
        overdueInterview.setScheduledAt(LocalDateTime.now().minusHours(1));
        entityManager.persistAndFlush(overdueInterview);

        List<Interview> result = interviewRepository.findOverdueInterviews();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(overdueInterview.getId());
    }

    @Test
    void findByRecruiterId_ReturnsRecruiterInterviews() {
        List<Interview> result = interviewRepository.findByRecruiterId(recruiterProfile.getId());

        assertThat(result).hasSize(2);
    }

    @Test
    void findByRecruiterId_WhenNoMatches_ReturnsEmptyList() {
        List<Interview> result = interviewRepository.findByRecruiterId(999L);

        assertThat(result).isEmpty();
    }

    @Test
    void findUpcomingByRecruiterId_ReturnsUpcomingRecruiterInterviews() {
        List<Interview> result = interviewRepository.findUpcomingByRecruiterId(recruiterProfile.getId());

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(scheduledInterview.getId());
    }

    @Test
    void findByApplicantId_ReturnsApplicantInterviews() {
        List<Interview> result = interviewRepository.findByApplicantId(applicantProfile1.getId());

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(scheduledInterview.getId());
    }

    @Test
    void findByApplicantId_WhenNoMatches_ReturnsEmptyList() {
        List<Interview> result = interviewRepository.findByApplicantId(999L);

        assertThat(result).isEmpty();
    }

    @Test
    void findUpcomingByApplicantId_ReturnsUpcomingApplicantInterviews() {
        List<Interview> result = interviewRepository.findUpcomingByApplicantId(applicantProfile1.getId());

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(scheduledInterview.getId());
    }

    @Test
    void countAllByRecruiter_ReturnsCorrectCount() {
        long result = interviewRepository.countAllByRecruiter(recruiterProfile.getId());

        assertThat(result).isEqualTo(2);
    }

    @Test
    void countByStatus_ReturnsCorrectCount() {
        long result = interviewRepository.countByStatus(InterviewStatus.SCHEDULED);

        assertThat(result).isEqualTo(1);
    }

    @Test
    void countInterviewsToday_ReturnsCorrectCount() {
        Interview todayInterview = new Interview();
        todayInterview.setScheduledAt(LocalDateTime.now());
        entityManager.persistAndFlush(todayInterview);

        long result = interviewRepository.countInterviewsToday();

        assertThat(result).isEqualTo(1);
    }

    @Test
    void findInterviewsForReminder_ReturnsInterviewsInTimeRange() {
        LocalDateTime endTime = LocalDateTime.now().plusHours(3);

        List<Interview> result = interviewRepository.findInterviewsForReminder(endTime);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(cancelledInterview.getId());
    }

    @Test
    void updateStatus_UpdatesInterviewStatus() {
        interviewRepository.updateStatus(scheduledInterview.getId(), InterviewStatus.COMPLETED);
        entityManager.flush();
        entityManager.clear();

        Interview updated = entityManager.find(Interview.class, scheduledInterview.getId());
        assertThat(updated.getStatus()).isEqualTo(InterviewStatus.COMPLETED);
    }

    @Test
    void reschedule_UpdatesScheduleAndStatus() {
        LocalDateTime newDate = LocalDateTime.now().plusDays(2);
        InterviewStatus newStatus = InterviewStatus.RESCHEDULED;

        interviewRepository.reschedule(scheduledInterview.getId(), newDate, newStatus);
        entityManager.flush();
        entityManager.clear();

        Interview updated = entityManager.find(Interview.class, scheduledInterview.getId());
        assertThat(updated.getScheduledAt()).isEqualTo(newDate);
        assertThat(updated.getStatus()).isEqualTo(newStatus);
    }

    @Test
    void updateNotes_UpdatesInterviewNotes() {
        String notes = "Updated notes";

        interviewRepository.updateNotes(scheduledInterview.getId(), notes);
        entityManager.flush();
        entityManager.clear();

        Interview updated = entityManager.find(Interview.class, scheduledInterview.getId());
        assertThat(updated.getNotes()).isEqualTo(notes);
    }

    @Test
    void markAsCompleted_UpdatesStatusToCompleted() {
        interviewRepository.markAsCompleted(scheduledInterview.getId());
        entityManager.flush();
        entityManager.clear();

        Interview updated = entityManager.find(Interview.class, scheduledInterview.getId());
        assertThat(updated.getStatus()).isEqualTo(InterviewStatus.COMPLETED);
    }

    @Test
    void deleteByApplication_DeletesInterview() {
        interviewRepository.deleteByApplication(application1);
        entityManager.flush();

        Optional<Interview> deleted = interviewRepository.findByApplication(application1);
        assertThat(deleted).isEmpty();
    }

    @Test
    void countAllInterviews_ReturnsCorrectCount() {
        long result = interviewRepository.countAllInterviews();

        assertThat(result).isEqualTo(3);
    }

    @Test
    void countInterviewsInPeriod_ReturnsCorrectCount() {
        LocalDateTime startDate = LocalDateTime.now().minusDays(2);
        LocalDateTime endDate = LocalDateTime.now().plusDays(2);

        long result = interviewRepository.countInterviewsInPeriod(startDate, endDate);

        assertThat(result).isEqualTo(3);
    }

    @Test
    void countInterviewsInPeriod_WhenNoMatches_ReturnsZero() {
        LocalDateTime startDate = LocalDateTime.now().plusDays(5);
        LocalDateTime endDate = LocalDateTime.now().plusDays(6);

        long result = interviewRepository.countInterviewsInPeriod(startDate, endDate);

        assertThat(result).isEqualTo(0);
    }
}