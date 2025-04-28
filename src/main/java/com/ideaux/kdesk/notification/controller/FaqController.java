package com.ideaux.kdesk.notification.controller;

import com.ideaux.kdesk.notification.model.FaqDto;
import com.ideaux.kdesk.notification.service.FaqService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/faq")
@RequiredArgsConstructor
public class FaqController {

    private final FaqService faqService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FaqDto createFaq(
            @RequestBody FaqDto requestBody
    ){
        return faqService.createQuestion(requestBody);
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<FaqDto> getAll(){
        return faqService.getAllFaq();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public FaqDto getById(
            @PathVariable("id")UUID id
            ){
        return faqService.getById(id);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public String deleteById(
            @PathVariable("id")UUID id
    ){
         faqService.getById(id);
         return "Removed Successfully";
    }
}
