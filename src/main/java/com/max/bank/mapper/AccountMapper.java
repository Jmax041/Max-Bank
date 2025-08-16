package com.max.bank.mapper;

import com.max.bank.dto.request.GetUserIdByNameContactRequest;
import com.max.bank.dto.request.UpdateUserBalanceRequest;
import com.max.bank.dto.request.UpdateUserPasswordByIdRequest;
import com.max.bank.dto.response.GetUserNameBalanceResponse;
import com.max.bank.dto.UserTransactionDTO;
import com.max.bank.dto.response.TransactionResponse;
import com.max.bank.model.User;
import com.max.bank.model.UserInformation;
import com.max.bank.model.UserTransaction;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AccountMapper {
    void signUp(User user);
    int checkIfUserExistsByEmail(String email);
    void inputUserInfo(UserInformation userInformation);
    int checkIfUserExistsById(Long id);
    int checkIfUserExistsByUserName(String userName);
    int checkIfUserExistsByContactNumber(String contactNumber);
    User getUserByEmail(String email);
    Double getUserBalanceById(Long id);
    GetUserNameBalanceResponse getUserInformationById(Long id);
    List<UserTransactionDTO> getUserTransactionByUserId(Long id);
    void updateUserBalance(UpdateUserBalanceRequest userBalanceRequest);
    void newTransaction(UserTransaction userTransaction);
    TransactionResponse getLatestTransactionByUserId(Long id);
    Long getLatestTransactionIdBySenderId(Long id);
    String getUserNameByContactNumber(String contactNumber);
    Long getUserIdByNameContact(GetUserIdByNameContactRequest getUserIdByNameContactRequest);
    String getUserContactById(Long id);
    String getUserPasswordById(Long id);
    void updateUserPasswordById(UpdateUserPasswordByIdRequest updateUserPasswordByIdRequest);
}
