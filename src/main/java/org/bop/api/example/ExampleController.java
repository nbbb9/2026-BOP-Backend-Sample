package org.bop.api.example;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bop.api.base.response.ApiResponse;
import org.bop.api.example.dto.ExampleRequest;
import org.bop.api.example.dto.ExampleResponse;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequestMapping("/v1/example")
@RestController
@RequiredArgsConstructor
public class ExampleController {

    private final ExampleService exampleService;

    @GetMapping("/get")
    public ApiResponse<ExampleResponse> getExampleData(
            @RequestParam String exId
    ){
        return ApiResponse.success(exampleService.getExampleById(exId));
    }

    @PostMapping("/post")
    public ApiResponse postExample(
            @RequestBody ExampleRequest exampleRequest
            ){
        exampleService.postExample(exampleRequest);
        return ApiResponse.success();
    }

}