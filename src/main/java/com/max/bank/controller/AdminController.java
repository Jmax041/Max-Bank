package com.max.bank.controller;

import com.github.pagehelper.PageInfo;
import com.max.bank.dto.apiresponse.APIContent;
import com.max.bank.dto.apiresponse.APIResponse;
import com.max.bank.dto.UserInformationDTO;
import com.max.bank.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/test")
    public ResponseEntity<APIContent<String>> test(){
        return APIResponse.ok("Admin test!");
    }

    @GetMapping("/users")
    public ResponseEntity<APIContent<PageInfo>> getAllUser(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size){
        return adminService.getAllUser(page, size);
    }

    @GetMapping("/transactions")
    public ResponseEntity<APIContent<PageInfo>> getAllUserTransaction(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size){
        return adminService.getAllUserTransaction(page, size);
    }


}
