package com.max.bank.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.max.bank.dto.apiresponse.APIContent;
import com.max.bank.dto.apiresponse.APIResponse;
import com.max.bank.dto.UserInformationDTO;
import com.max.bank.dto.UserTransactionDTO;
import com.max.bank.mapper.AdminMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final AdminMapper adminMapper;

    public AdminService(AdminMapper adminMapper) {
        this.adminMapper = adminMapper;
    }

    public ResponseEntity<APIContent<PageInfo>> getAllUser (int page, int size){
        PageHelper.startPage(page, size);
        List<UserInformationDTO> userInformationDTOList = adminMapper.getAllUser();
        PageInfo<UserInformationDTO> GetAllUserPaginatedResponse = new PageInfo<>(userInformationDTOList);
        return APIResponse.ok(GetAllUserPaginatedResponse, "Get all user successful!");
    }

    public ResponseEntity<APIContent<PageInfo>> getAllUserTransaction(int page, int size){
        PageHelper.startPage(page, size);
        List<UserTransactionDTO> userTransactionDTOList = adminMapper.getAllUserTransaction();
        PageInfo<UserTransactionDTO> GetAllUserTransactionPaginatedResponse = new PageInfo<>(userTransactionDTOList);
        return APIResponse.ok(GetAllUserTransactionPaginatedResponse, "Get all user transaction history successful!");
    }
}
