package com.ideaux.kdesk.notification.service;

import com.ideaux.kdesk.notification.entity.FaqQuestions;
import com.ideaux.kdesk.notification.model.FaqDto;
import com.ideaux.kdesk.notification.repository.FaqRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FaqService {
    private final FaqRepository faqRepository;
    private final ModelMapper modelMapper;

    public FaqDto createQuestion(FaqDto dto){

        return modelMapper.map(
                faqRepository.save(modelMapper.map(dto, FaqQuestions.class)),
                FaqDto.class);
    }

    public FaqDto getById(UUID id){

        return modelMapper.map(
                faqRepository.findById(id),
                FaqDto.class);
    }

    public List<FaqDto> getAllFaq(){

        return faqRepository.findAll().stream()
                .map(entity->modelMapper.map(entity,FaqDto.class))
                .toList();
    }

    public void deleteById(UUID faqId){
        faqRepository.deleteById(faqId);
    }

}
