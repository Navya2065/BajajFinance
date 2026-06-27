package com.example.BajajFinance.controller;


import com.example.BajajFinance.dto.BFHLRequest;
import com.example.BajajFinance.dto.BFHLResponse;
import com.example.BajajFinance.service.BFHLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BFHLController {

    @Autowired
    private BFHLService bfhlService;

    @PostMapping
    public ResponseEntity<BFHLResponse> processData(@RequestBody BFHLRequest request) {

        BFHLResponse response = bfhlService.processData(request);

        return ResponseEntity.ok(response);
    }
}