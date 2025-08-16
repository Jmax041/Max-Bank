package com.max.bank.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.max.bank.config.LockManager;
import com.max.bank.dto.UserTransactionDTO;
import com.max.bank.dto.apiresponse.APIContent;
import com.max.bank.dto.apiresponse.APIResponse;
import com.max.bank.dto.request.*;
import com.max.bank.dto.response.*;
import com.max.bank.mapper.AccountMapper;
import com.max.bank.model.User;
import com.max.bank.model.UserInformation;
import com.max.bank.model.UserTransaction;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccountService {

    private final AccountMapper accountMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final LockManager lockManager;

    public AccountService(AccountMapper accountMapper, PasswordEncoder passwordEncoder, JwtService jwtService, LockManager lockManager) {
        this.accountMapper = accountMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.lockManager = lockManager;
    }

    public ResponseEntity<APIContent<String>> signUp(SignUpRequest signUpRequest){
        String lowerCaseEmail = signUpRequest.getEmail().toLowerCase();
        String encodedPassword = passwordEncoder.encode(signUpRequest.getPassword());
        if(accountMapper.checkIfUserExistsByEmail(lowerCaseEmail) > 0){
            return APIResponse.conflict("This email is already used");
        }

        if(accountMapper.checkIfUserExistsByUserName(signUpRequest.getUserName()) > 0){
            return APIResponse.conflict("This username is already taken");
        }

        if(accountMapper.checkIfUserExistsByContactNumber(signUpRequest.getContactNumber()) > 0){
            return APIResponse.conflict("This contact number is already used");
        }

        // Add email confirmation functions

        User user = new User(lowerCaseEmail, encodedPassword, "USER");
        accountMapper.signUp(user);
        UserInformation userInformation = new UserInformation(user.getId(), signUpRequest.getUserName(), signUpRequest.getFullName(), signUpRequest.getAddress(), signUpRequest.getContactNumber(), 0.00);
        accountMapper.inputUserInfo(userInformation);
        return APIResponse.created("Account creation successful");
    }

    public ResponseEntity<APIContent<LogInResponse>> logIn(LogInRequest logInRequest){
        String lowerCaseEmail = logInRequest.getEmail().toLowerCase();
        if(accountMapper.checkIfUserExistsByEmail(lowerCaseEmail) == 0){
            return APIResponse.bad("Invalid email or password");
        }

        User user = accountMapper.getUserByEmail(lowerCaseEmail);
        if(passwordEncoder.matches(logInRequest.getPassword(), user.getPassword())){

            String jwtToken = jwtService.generateToken(user.getId(), user);
            // Display token content
//            Claims claims = jwtService.extractAllClaims(jwtToken);
//            System.out.println("Full Token Claims: " + claims);

            LogInResponse logInResponse = new LogInResponse(jwtToken);
            return APIResponse.ok(logInResponse, "Login successful");
        }
        return APIResponse.bad("Invalid email or password");
    }

    public ResponseEntity<APIContent<HomeResponse>> home(){
        HomeResponse homeResponse = new HomeResponse(LocalDateTime.now());
        return APIResponse.ok(homeResponse);
    }

    public ResponseEntity<APIContent<TransactionResponse>> deposit(String token, TransactionRequest transactionRequest){
        Long id = extractIdFromToken(token);
        Double userBalance = accountMapper.getUserBalanceById(id);
        Double newBalance = userBalance + transactionRequest.getAmount();

        UpdateUserBalanceRequest updateUserBalanceRequest = new UpdateUserBalanceRequest(id, newBalance);
        accountMapper.updateUserBalance(updateUserBalanceRequest);
        LocalDateTime transactionTime = LocalDateTime.now();

        Double updatedUserBalance = accountMapper.getUserBalanceById(id);
        UserTransaction userTransaction = new UserTransaction(id, userBalance, transactionRequest.getAmount(), updatedUserBalance, transactionTime, "Deposit", "");

        accountMapper.newTransaction(userTransaction);
        TransactionResponse transactionResponse = accountMapper.getLatestTransactionByUserId(id);
        return APIResponse.ok(transactionResponse, "Deposit transaction successful!");
    }

    public ResponseEntity<APIContent<TransactionResponse>> withdraw(String token, TransactionRequest transactionRequest){
        Long id = extractIdFromToken(token);
        Double userBalance = accountMapper.getUserBalanceById(id);
        if(userBalance < transactionRequest.getAmount()){
            return APIResponse.bad("Insufficient Balance!");
        }
        Double newBalance = userBalance - transactionRequest.getAmount();

        UpdateUserBalanceRequest updateUserBalanceRequest = new UpdateUserBalanceRequest(id, newBalance);
        accountMapper.updateUserBalance(updateUserBalanceRequest);
        LocalDateTime transactionTime = LocalDateTime.now();

        Double updatedUserBalance = accountMapper.getUserBalanceById(id);
        UserTransaction userTransaction = new UserTransaction(id, userBalance, transactionRequest.getAmount(), updatedUserBalance, transactionTime, "Withdraw", "");

        accountMapper.newTransaction(userTransaction);
        TransactionResponse transactionResponse = accountMapper.getLatestTransactionByUserId(id);
        return APIResponse.ok(transactionResponse, "Withdraw transaction successful!");
    }

    public ResponseEntity<APIContent<GetUserNameBalanceResponse>> getUserBalance(String token){
        Long id = extractIdFromToken(token);
        GetUserNameBalanceResponse getUserNameBalanceResponse = accountMapper.getUserInformationById(id);
        return APIResponse.ok(getUserNameBalanceResponse, "Get user balance successful!");
    }

    public ResponseEntity<APIContent<PageInfo>> getUserTransaction(String token, int page, int size){
        Long id = extractIdFromToken(token);
        PageHelper.startPage(page, size);
        List<UserTransactionDTO> userTransactionDTOList = accountMapper.getUserTransactionByUserId(id);
        PageInfo<UserTransactionDTO> GetUserTransactionPaginatedResponse = new PageInfo<>(userTransactionDTOList);
        return APIResponse.ok(GetUserTransactionPaginatedResponse, "Get user transaction history successful!");
    }

    public ResponseEntity<APIContent<GetUserNameContactResponse>> getRecipientFullName(String token, GetUserDataByContactNumberRequest getUserDataByContactNumberRequest){
        Long senderId = extractIdFromToken(token);
        String senderContactNumber = accountMapper.getUserContactById(senderId);

        if(senderContactNumber.equals(getUserDataByContactNumberRequest.getContactNumber())){
            return APIResponse.bad("Cannot send money to yourself");
        }

        if(accountMapper.checkIfUserExistsByContactNumber(getUserDataByContactNumberRequest.getContactNumber()) == 0){
            return APIResponse.notFound("Recipient not found!");
        }
        String recipientFullName = accountMapper.getUserNameByContactNumber(getUserDataByContactNumberRequest.getContactNumber());
        String maskedFullName = maskName(recipientFullName);
        GetUserNameContactResponse getUserNameContactResponse = new GetUserNameContactResponse(maskedFullName, getUserDataByContactNumberRequest.getContactNumber());
        return APIResponse.ok(getUserNameContactResponse, "Recipient found!");
    }

    public ResponseEntity<APIContent<SendMoneyResponse>> sendMoneyToRecipient(String token, SendMoneyRequest sendMoneyRequest) {
        Long senderId = extractIdFromToken(token);
        String senderContactNumber = accountMapper.getUserContactById(senderId);

        // Finding Recipient
        if(accountMapper.checkIfUserExistsByContactNumber(sendMoneyRequest.getRecipientContactNumber()) == 0){
            return APIResponse.notFound("Recipient not found!");
        }
        String recipientFullName = accountMapper.getUserNameByContactNumber(sendMoneyRequest.getRecipientContactNumber());
        String maskedFullName = maskName(recipientFullName);
        GetUserIdByNameContactRequest getUserIdByNameContactRequest = new GetUserIdByNameContactRequest(recipientFullName, sendMoneyRequest.getRecipientContactNumber());
        Long recipientId = accountMapper.getUserIdByNameContact(getUserIdByNameContactRequest);

        // Implement lock mechanism
        if (!lockManager.tryLock(senderId, recipientId)) {
            return APIResponse.conflict("One of the users is in another transaction. Try again later");
        }

        LocalDateTime transactionTime = LocalDateTime.now();

        // Deduct money from sender
        Double senderBalance = accountMapper.getUserBalanceById(senderId);
        if(senderBalance < sendMoneyRequest.getAmount()){
            lockManager.unlock(senderId, recipientId);
            return APIResponse.bad("Insufficient Balance!");
        }
        Double senderNewBalance = senderBalance - sendMoneyRequest.getAmount();

        UpdateUserBalanceRequest updateSenderBalanceRequest = new UpdateUserBalanceRequest(senderId, senderNewBalance);
        accountMapper.updateUserBalance(updateSenderBalanceRequest);

        Double updatedSenderBalance = accountMapper.getUserBalanceById(senderId);
        UserTransaction sendTransaction = new UserTransaction(senderId, senderBalance,
                sendMoneyRequest.getAmount(), updatedSenderBalance, transactionTime, "Send Money",
                "Sent money to " + sendMoneyRequest.getRecipientContactNumber());
        accountMapper.newTransaction(sendTransaction);

        // Add money to recipient
        Double recipientBalance = accountMapper.getUserBalanceById(recipientId);
        Double recipientNewBalance = recipientBalance + sendMoneyRequest.getAmount();

        UpdateUserBalanceRequest updateRecipientBalanceRequest = new UpdateUserBalanceRequest(recipientId, recipientNewBalance);
        accountMapper.updateUserBalance(updateRecipientBalanceRequest);

        Double updatedRecipientBalance = accountMapper.getUserBalanceById(recipientId);
        UserTransaction receiveTransaction = new UserTransaction(recipientId, recipientBalance, sendMoneyRequest.getAmount(),
                updatedRecipientBalance, transactionTime, "Receive Money", "Received money from " + senderContactNumber);
        accountMapper.newTransaction(receiveTransaction);

        Long sendTransactionId = accountMapper.getLatestTransactionIdBySenderId(senderId);
        SendMoneyResponse sendMoneyResponse = new SendMoneyResponse(sendTransactionId, maskedFullName,
                sendMoneyRequest.getRecipientContactNumber(), sendMoneyRequest.getAmount(), transactionTime, "Send Money");

        lockManager.unlock(senderId, recipientId);
        return APIResponse.ok(sendMoneyResponse, "Send money transaction successful!");
    }

    public ResponseEntity<APIContent<String>> changeUserPassword(String token, ChangePasswordRequest changePasswordRequest){
        Long id = extractIdFromToken(token);
        String oldPasswordInput = changePasswordRequest.getOldPassword();
        String encodedOldPasswordDB = accountMapper.getUserPasswordById(id);

        if(!passwordEncoder.matches(oldPasswordInput, encodedOldPasswordDB)){
            return APIResponse.bad("Your current password is incorrect!");
        }

        if(passwordEncoder.matches(changePasswordRequest.getNewPassword(), encodedOldPasswordDB)){
            return APIResponse.bad("Your new password cannot match your current password!");
        }

        String encodedNewPassword = passwordEncoder.encode(changePasswordRequest.getNewPassword());
        UpdateUserPasswordByIdRequest updateUserPasswordByIdRequest = new UpdateUserPasswordByIdRequest(id, encodedNewPassword);
        accountMapper.updateUserPasswordById(updateUserPasswordByIdRequest);
        return APIResponse.ok("User password updated successfully");
    }

    public Long extractIdFromToken(String token){
        // Remove "Bearer " prefix
        String jwtToken = token.substring(7);
        return jwtService.extractUserIdFromToken(jwtToken);
    }

    public static String maskName(String name){
        StringBuilder result = new StringBuilder();

        for(int i =0; i < name.length(); i++){
            char x = name.charAt(i);

            if(x == ' '){ // If character is space, keep
                result.append(' ');
            }

            else if(x % 2 == 1){ // Else if replace every 2nd character
                result.append('*');
            }

            else { // Keep the remaining characters
                result.append(x);
            }
        }
        return result.toString();
    }
}
