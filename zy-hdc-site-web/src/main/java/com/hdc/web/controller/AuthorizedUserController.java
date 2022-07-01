package com.hdc.web.controller;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.hdc.web.service.AuthorizedUserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;

@Controller
@RequestMapping("/authorizeduser")
public class AuthorizedUserController {

    @Autowired
    private AuthorizedUserService authorizedUserService;

    @PostMapping("/verifypermissions")
    @ResponseBody
    public DataResult<HashMap<String, Boolean>> verifyPermissions(@RequestBody VerifyPermissionsRequest request) {
        return authorizedUserService.verifyPermissions(request);
    }
}
