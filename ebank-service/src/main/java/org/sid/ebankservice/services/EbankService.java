package org.sid.ebankservice.services;

import org.sid.ebankservice.entities.BankAccount;
import org.sid.ebankservice.feign.CustomerRestClient;
import org.sid.ebankservice.model.Customer;
import org.sid.ebankservice.repository.BankAccountRepository;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class EbankService {

  private BankAccountRepository bankAccountRepository;
  private CustomerRestClient customerRestClient;

    public EbankService(BankAccountRepository bankAccountRepository, CustomerRestClient customerRestClient) {
        this.bankAccountRepository = bankAccountRepository;
        this.customerRestClient = customerRestClient;
    }


@McpTool(description = "Get all bank accounts")
    public List<BankAccount> getAllBankAccount(){

        return bankAccountRepository.findAll();
    }
@McpTool(description = "Get bank account by id")
public BankAccount getBankAccountById(@McpToolParam(description = "the bank account id") String id){

       BankAccount bankAccount=bankAccountRepository.findById(id).orElseThrow(()->new RuntimeException("Account not find"));
Customer customer=customerRestClient.getCustomerById(bankAccount.getCustomerId());
bankAccount.setCustomer(customer);
    return bankAccount;
    }
@McpTool(description="save a new bank account")
public BankAccount save(@McpToolParam(description = "a bank account to save(balance,type, customerId)") BankAccount bankAccount){
        bankAccount.setId(UUID.randomUUID().toString());
        bankAccount.setCreateDat(new Date());
        return bankAccountRepository.save(bankAccount);
}


}