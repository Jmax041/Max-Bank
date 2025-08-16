package com.max.bank.controller;

import com.github.pagehelper.PageInfo;
import com.max.bank.dto.UserTransactionDTO;
import com.max.bank.dto.apiresponse.APIContent;
import com.max.bank.dto.apiresponse.APIResponse;
import com.max.bank.dto.request.*;
import com.max.bank.dto.response.*;
import com.max.bank.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/test")
    public ResponseEntity<APIContent<String>> test(){
        return APIResponse.ok("User test!");
    }

    @PostMapping("/signup")
    public ResponseEntity<APIContent<String>> signUp(@RequestBody @Valid SignUpRequest signUpRequest){
        return accountService.signUp(signUpRequest);
    }

    @PostMapping("/login")
    public ResponseEntity<APIContent<LogInResponse>> logIn(@RequestBody @Valid LogInRequest logInRequest){
        return accountService.logIn(logInRequest);
    }

    @PostMapping("/home")
    public ResponseEntity<APIContent<HomeResponse>> home(){
        return accountService.home();
    }

    @PostMapping("/deposit")
    public ResponseEntity<APIContent<TransactionResponse>> deposit(@RequestHeader("Authorization") String token, @RequestBody @Valid TransactionRequest transactionRequest){
        return accountService.deposit(token, transactionRequest);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<APIContent<TransactionResponse>> withdraw(@RequestHeader("Authorization") String token, @RequestBody @Valid TransactionRequest transactionRequest){
        return accountService.withdraw(token, transactionRequest);
    }

    @GetMapping("/balance")
    public ResponseEntity<APIContent<GetUserNameBalanceResponse>> getUserBalance(@RequestHeader("Authorization") String token){
        return accountService.getUserBalance(token);
    }

    @GetMapping("/transactions")
    public ResponseEntity<APIContent<PageInfo>> getUserTransaction(@RequestHeader("Authorization") String token, @RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size){
        return accountService.getUserTransaction(token, page, size);
    }

    @PostMapping("/recipient")
    public ResponseEntity<APIContent<GetUserNameContactResponse>> getRecipientFullName(@RequestHeader("Authorization") String token, @RequestBody @Valid GetUserDataByContactNumberRequest getUserDataByContactNumberRequest){
        return accountService.getRecipientFullName(token, getUserDataByContactNumberRequest);
    }

    @PostMapping("/send")
    public ResponseEntity<APIContent<SendMoneyResponse>> sendMoneyToRecipient(@RequestHeader("Authorization") String token, @RequestBody @Valid SendMoneyRequest sendMoneyRequest){
        return accountService.sendMoneyToRecipient(token, sendMoneyRequest);
    }

    @PatchMapping("/password")
    public ResponseEntity<APIContent<String>> changeUserPassword(@RequestHeader("Authorization") String token, @RequestBody @Valid ChangePasswordRequest changePasswordRequest){
        return accountService.changeUserPassword(token, changePasswordRequest);
    }
}
