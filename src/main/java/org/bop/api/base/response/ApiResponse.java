package org.bop.api.base.response;

import lombok.Getter;
import org.bop.api.base.enums.ErrorCode;

@Getter
public class ApiResponse<T> {

    private final String message;
    private final T data;

    // 생성자는 private으로 막고, static 메서드로만 생성하게 함 (팩토리 패턴)
    private ApiResponse(String message, T data) {
        this.message = message;
        this.data = data;
    }

    // 성공 시 응답 생성 메서드
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(
                ErrorCode.SUCCESS.getMessage(),
                data
        );
    }

    // 데이터 없는 성공 응답 (예: 삭제 성공)
    public static <T> ApiResponse<T> success() {
        return success(null);
    }

    // 실패 시 응답 생성 메서드
    public static <T> ApiResponse<T> fail(ErrorCode errorCode) {
        return new ApiResponse<>(
                errorCode.getMessage(),
                null
        );
    }

    // 실패 시 메시지를 커스텀하고 싶을 때
    public static <T> ApiResponse<T> fail(ErrorCode errorCode, String customMessage) {
        return new ApiResponse<>(
                customMessage,
                null
        );
    }
}