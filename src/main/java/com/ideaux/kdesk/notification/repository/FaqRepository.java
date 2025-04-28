package com.ideaux.kdesk.notification.repository;

import com.ideaux.kdesk.notification.entity.FaqQuestions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface FaqRepository extends JpaRepository<FaqQuestions, UUID> {

}
