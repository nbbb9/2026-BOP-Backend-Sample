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

        if ( example.getIsDelete() ) {
            throw new CustomException(ErrorCode.RESOURCE_NOT_FOUND);
        }

        return ExampleResponse.toResponse(example);
    }

    /**
     * 등록
     * @param exampleRequest
     * @return Example
     */
    @Transactional
    public Example createExample(ExampleRequest exampleRequest) {
        Example example = new Example();
        example.save(exampleRequest);
        return exampleRepository.save(example);
    }

    /**
     * 수정
     * @param exId
     * @param exampleRequest
     */
    @Transactional
    public void updateExample(String exId, ExampleRequest exampleRequest) {
        UUID transId = baseService.StringToUuid(exId);

        // 조회 데이터 영속화
        Example example = exampleRepository.findById(transId)
                .orElseThrow(() -> new CustomException(ErrorCode.RESOURCE_NOT_FOUND));

        // Dirty Check의 대상
        example.update(exampleRequest);
        // JPA의 영속성으로 exampleRepository.save(example)이 필요없이 자동으로 업데이트 수행
    }

    /**
     * 삭제(Soft Delete)
     * @param exId
     */
    @Transactional
    public void softDeleteExample(String exId) {
        UUID transId = baseService.StringToUuid(exId);

        Example example = exampleRepository.findById(transId)
                .orElseThrow(() -> new CustomException(ErrorCode.RESOURCE_NOT_FOUND));

        example.softDelete();
    }

}
