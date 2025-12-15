package com.recruitment.backend_app.repository;

import com.recruitment.backend_app.model.Conversation;
import com.recruitment.backend_app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConversationRepository extends JpaRepository<Conversation, Long> {

    @Query("SELECT c FROM Conversation c WHERE c.applicant = :user OR c.recruiter = :user ORDER BY c.lastMessageAt DESC")
    List<Conversation> findByUser(@Param("user") User user);

    @Query("SELECT c FROM Conversation c WHERE c.applicant = :applicant AND c.recruiter = :recruiter")
    Optional<Conversation> findByApplicantAndRecruiter(@Param("applicant") User applicant, @Param("recruiter") User recruiter);
}
