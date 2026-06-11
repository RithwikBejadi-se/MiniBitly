package com.minibitly.MiniBitly.controller;


import com.minibitly.MiniBitly.service.LoanApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loan")
@RequiredArgsConstructor
public class LoanController {
    private final LoanApplicationService service;
    @PostMapping("/add")
    public ResponseEntity<String> processCommands(@RequestBody String rawInput){
        String finale = service.processRawInput(rawInput);
        return ResponseEntity.ok(finale);
    }
}
