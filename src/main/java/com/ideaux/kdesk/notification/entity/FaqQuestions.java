package com.ideaux.kdesk.notification.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FaqQuestions {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "faq_id", nullable = false)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID faqId;

    private String question;
    private String answer;


}
