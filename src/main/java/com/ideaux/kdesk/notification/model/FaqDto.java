package com.ideaux.kdesk.notification.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FaqDto {
    private UUID faqId;
    private String question;
    private String answer;
}
