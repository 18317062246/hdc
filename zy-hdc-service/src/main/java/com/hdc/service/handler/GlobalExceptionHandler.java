package com.hdc.service.handler;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletResponse;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ResponseBody
    @ExceptionHandler(Exception.class)
    public DataResult<Object> globalException(HttpServletResponse response, Exception ex) {
        if (ex instanceof RuntimeException) {
            if (ex.getCause() == null) {
                log.info("RuntimeException" + ex.getMessage());
                log.info("错误代码：" + response.getStatus());
                ResultCode message = ResultCode.getMsgByCode(Integer.parseInt(ex.getMessage()));
                return DataResult.Fail(message, null);
            } else {
                ResultCode message = ResultCode.getMsgByCode(Integer.parseInt(ex.getMessage()));
                return DataResult.Fail(message.getCode(), ex.getCause().getMessage(), null);
            }
        }
        log.info("GlobalExceptionHandler" + ex.getMessage());
        log.info("错误代码：" + response.getStatus());
        return DataResult.Fail(ResultCode.GlobalException, "GlobalExceptionHandler:" + ex.getMessage());
    }
}