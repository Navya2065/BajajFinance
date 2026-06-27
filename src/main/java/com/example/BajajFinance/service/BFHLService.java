package com.example.BajajFinance.service;



import com.example.BajajFinance.dto.BFHLRequest;
import com.example.BajajFinance.dto.BFHLResponse;

public interface BFHLService {

    BFHLResponse processData(BFHLRequest request);

}