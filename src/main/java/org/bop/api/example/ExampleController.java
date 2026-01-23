package org.bop.api.example;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bop.api.base.response.ApiResponse;
import org.bop.api.example.dto.ExampleRequest;
import org.bop.api.example.dto.ExampleResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/v1/example")
@RestController
@RequiredArgsConstructor
public class ExampleController {

    private final ExampleService exampleService;

    @GetMapping("/get-list")
    public ApiResponse<List<ExampleResponse>> getExamples() {
        return ApiResponse.success(exampleService.getExamples());
    }

    @GetMapping("/get-single")
    public ApiResponse<ExampleResponse> getExample(
            @RequestParam String exId
    ){
        return ApiResponse.success(exampleService.getExampleById(exId));
    }

    @PostMapping("/post")
    public ApiResponse postExample(
            @RequestBody ExampleRequest exampleRequest
    ){
        exampleService.createExample(exampleRequest);
        return ApiResponse.success();
    }

    @PutMapping("/put")
    public ApiResponse putExample(
            @RequestParam String exId,
            @RequestBody ExampleRequest exampleRequest
    ) {
        exampleService.updateExample(exId, exampleRequest);
        return ApiResponse.success();
    }

    @DeleteMapping("/soft-delete")
    public ApiResponse softDeleteExample(
            @RequestParam String exId
    ) {
        exampleService.softDeleteExample(exId);
        return ApiResponse.success();
    }

    @DeleteMapping("/hard-delete")
    public ApiResponse hardDeleteExample(
            @RequestParam String exId
    ) {
        exampleService.hardDeleteExample(exId);
        return ApiResponse.success();
    }

}