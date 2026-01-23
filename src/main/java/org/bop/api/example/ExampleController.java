package org.bop.api.example;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Example API", description = "2026 BOP API Example")
public class ExampleController {

    private final ExampleService exampleService;

    @GetMapping("/get-list")
    @Operation(summary = "목록 조회 예시", description = "목록 조회 예시입니다.")
    public ApiResponse<List<ExampleResponse>> getExamples() {
        return ApiResponse.success(exampleService.getExamples());
    }

    @GetMapping("/get-single")
    @Operation(summary = "단건 조회 예시", description = "단건 조회 예시입니다.")
    public ApiResponse<ExampleResponse> getExample(
            @Parameter(name = "exId", description = "단건 조회할 데이터의 ID", example = "d3c7d5e3-db5b-44b3-a768-18b4646f43f8")
            @RequestParam String exId
    ){
        return ApiResponse.success(exampleService.getExampleById(exId));
    }

    @PostMapping("/post")
    @Operation(summary = "등록 예시", description = "등록 예시입니다.")
    public ApiResponse postExample(
            @RequestBody ExampleRequest exampleRequest
    ){
        exampleService.createExample(exampleRequest);
        return ApiResponse.success();
    }

    @PutMapping("/put")
    @Operation(summary = "수정 예시", description = "수정 예시입니다.")
    public ApiResponse putExample(
            @Parameter(description = "수정할 데이터의 ID", required = true, example = "d3c7d5e3-db5b-44b3-a768-18b4646f43f8")
            @RequestParam String exId,
            @RequestBody ExampleRequest exampleRequest
    ) {
        exampleService.updateExample(exId, exampleRequest);
        return ApiResponse.success();
    }

    @DeleteMapping("/soft-delete")
    @Operation(summary = "소프트 삭제 예시", description = "소프트 삭제 예시입니다.")
    public ApiResponse softDeleteExample(
            @Parameter(description = "삭제할 데이터의 ID", required = true)
            @RequestParam String exId
    ) {
        exampleService.softDeleteExample(exId);
        return ApiResponse.success();
    }

    @DeleteMapping("/hard-delete")
    @Operation(summary = "하드 삭제 예시", description = "하드 삭제 예시입니다.")
    public ApiResponse hardDeleteExample(
            @Parameter(description = "삭제할 데이터의 ID", required = true, example = "d3c7d5e3-db5b-44b3-a768-18b4646f43f8")
            @RequestParam String exId
    ) {
        exampleService.hardDeleteExample(exId);
        return ApiResponse.success();
    }

}