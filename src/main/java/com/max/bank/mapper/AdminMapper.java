package com.max.bank.mapper;

import com.max.bank.dto.UserInformationDTO;
import com.max.bank.dto.UserTransactionDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AdminMapper {
    List<UserInformationDTO> getAllUser();
    List<UserTransactionDTO> getAllUserTransaction();
}
