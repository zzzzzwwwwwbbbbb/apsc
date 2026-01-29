package com.demo.controller;

import com.demo.config.AppConfig;
import com.demo.entity.constants.Constants;
import com.demo.entity.dto.SessionUserAdminDto;
import com.demo.entity.vo.ResponseVO;

import com.demo.entity.enums.ResponseCodeEnum;
import com.demo.utils.StringTools;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;


public class ABaseController {

    @Resource
    private AppConfig appConfig;

    protected static final String STATUS_SUCCESS = "success";
    protected static final String STATUS_ERROR = "error";

    protected <T> ResponseVO getSuccessResponseVO(T t) {
        ResponseVO<T> responseVO = new ResponseVO<T>();
        responseVO.setStatus(STATUS_SUCCESS);
        responseVO.setCode(ResponseCodeEnum.CODE_200.getCode());
        responseVO.setInfo(ResponseCodeEnum.CODE_200.getMsg());
        responseVO.setData(t);
        return responseVO;
    }

    //从seesion 中获取数据
    protected SessionUserAdminDto getUserAdminFromSession(HttpSession session) {
        SessionUserAdminDto sessionUserAdminDto = (SessionUserAdminDto) session.getAttribute(Constants.SESSION_KEY);
        return sessionUserAdminDto;
    }
}
