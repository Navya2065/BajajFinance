package com.example.BajajFinance.service;

import java.util.*;

import com.example.BajajFinance.dto.BFHLRequest;
import com.example.BajajFinance.dto.BFHLResponse;
import org.springframework.stereotype.Service;

@Service
public class BFHLServiceImpl implements BFHLService {

    @Override
    public BFHLResponse processData(BFHLRequest request) {

        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        StringBuilder allLetters = new StringBuilder();

        long sum = 0;

        for (String item : request.getData()) {

            // Number
            if (item.matches("\\d+")) {

                long number = Long.parseLong(item);
                sum += number;

                if (number % 2 == 0)
                    evenNumbers.add(item);
                else
                    oddNumbers.add(item);
            }

            // Alphabet/String
            else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                allLetters.append(item);

            }

            // Special Character
            else {

                specialCharacters.add(item);

            }
        }

        BFHLResponse response = new BFHLResponse();

        response.setIs_success(true);


        response.setUser_id("navya_bhatia_18092003");
        response.setEmail("navya@gmail.com");
        response.setRoll_number("221099xxxx");
        response.setEven_numbers(evenNumbers);
        response.setOdd_numbers(oddNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialCharacters);

        response.setSum(String.valueOf(sum));

        response.setConcat_string(makeAlternate(allLetters.toString()));

        return response;
    }
    private String makeAlternate(String text) {

        String reversed = new StringBuilder(text).reverse().toString();

        StringBuilder answer = new StringBuilder();

        boolean upper = true;

        for (char ch : reversed.toCharArray()) {

            if (Character.isLetter(ch)) {

                if (upper)
                    answer.append(Character.toUpperCase(ch));
                else
                    answer.append(Character.toLowerCase(ch));

                upper = !upper;
            }
        }

        return answer.toString();
    }
}