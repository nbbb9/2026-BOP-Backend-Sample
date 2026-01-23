package org.bop.api.example;

import lombok.RequiredArgsConstructor;
import org.bop.api.base.enums.ErrorCode;
import org.bop.api.base.exceptions.CustomException;
import org.bop.api.base.services.BaseService;
import org.bop.api.example.dto.ExampleRequest;
import org.bop.api.example.dto.ExampleResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ExampleService {

    private final ExampleRepository exampleRepository;
    private final BaseService baseService;

    /**
     * 아이디를 통한 단건조회
     * @param exId
     * @return ExampleResponse
     */
    public ExampleResponse getExampleById(String exId) {
        UUID transId = baseService.StringToUuid(exId);

        Example example =  exampleRepository.findById(transId)
                .orElseThrow(() -> new CustomException(ErrorCode.RESOURCE_NOT_FOUND));

        return ExampleResponse.toResponse(example);
    }

    /**
     * 등록
     * @param exampleRequest
     * @return
     */
    @Transactional
    public Example postExample(ExampleRequest exampleRequest) {
        Example example = new Example();
        example.save(exampleRequest);
        return exampleRepository.save(example);
    }

}
