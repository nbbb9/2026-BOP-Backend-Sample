package org.bop.api.example;

import lombok.RequiredArgsConstructor;
import org.bop.api.base.enums.ErrorCode;
import org.bop.api.base.exceptions.CustomException;
import org.bop.api.base.services.BaseService;
import org.bop.api.example.dto.ExampleRequest;
import org.bop.api.example.dto.ExampleResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ExampleService {

    private final ExampleRepository exampleRepository;
    private final BaseService baseService;

    /**
     * 리스트 조회
     * @return List<ExampleResponse>
     */
    public List<ExampleResponse> getExamples() {
        return exampleRepository.findAllByIsDeleteFalse().stream()
                .map(ExampleResponse::toResponse).toList();

        // 데이터가 많을 경우 느려질 수 있음
//        return exampleRepository.findAll().stream()
//                .filter(ex -> !ex.getIsDelete()) // 삭제된것 필터링
//                .map(ExampleResponse::toResponse).toList();
    }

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

    /**
     * 삭제(Hard Delete)
     * @param exId
     */
    @Transactional
    public void hardDeleteExample(String exId) {
        UUID transId = baseService.StringToUuid(exId);

        Example example = exampleRepository.findById(transId)
                .orElseThrow(() -> new CustomException(ErrorCode.RESOURCE_NOT_FOUND));

        exampleRepository.delete(example);

        // 조회 과정 없이 바로 삭제하는 방법
        // exampleRepository.deleteById(transId);
    }

}
