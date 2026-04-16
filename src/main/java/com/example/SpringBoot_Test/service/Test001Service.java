package com.example.SpringBoot_Test.service;

import com.example.SpringBoot_Test.dto.Test001Request;
import com.example.SpringBoot_Test.dto.Test001Response;

public interface Test001Service {

    Test001Response submit(Test001Request request);
}
