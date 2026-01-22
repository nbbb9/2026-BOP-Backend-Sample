package org.bop.api.base.exceptions;

import lombok.Getter;
import org.bop.api.base.enums.ErrorCode;

@Getter
public class CustomException extends RuntimeException {

    private final ErrorCode errorCode;

    // 생성자: ErrorCode를 받아서 부모(RuntimeException)에게 메시지를 넘김
    public CustomException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    // (선택) 메시지를 직접 커스텀하고 싶을 때 쓰는 생성자
    public CustomException(ErrorCode errorCode, String customMessage) {
        super(customMessage);
        this.errorCode = errorCode;
    }
}