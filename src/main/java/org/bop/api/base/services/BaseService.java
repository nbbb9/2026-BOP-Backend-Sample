package org.bop.api.base.services;

import org.bop.api.base.enums.ErrorCode;
import org.bop.api.base.exceptions.CustomException;
import org.springframework.stereotype.Service;
import java.util.regex.Pattern;
import java.util.UUID;

@Service
public class BaseService {

    /**
     * 문자열 아이디를 UUID로 변환합니다.
     * @param inputId
     * @return UUID
     */
    public UUID StringToUuid(String inputId){

        String regex = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$";

        if (inputId == null || !Pattern.matches(regex, inputId)) {
            throw new CustomException(ErrorCode.INVALID_PARAMETER);
        }

        return UUID.fromString(inputId);
    }

}