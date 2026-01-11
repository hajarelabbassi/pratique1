package com.example.pratiquen1.Web;

import com.example.pratiquen1.entities.Bankaccount;
import com.example.pratiquen1.repositories.BankAccountRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class AccountRestController {
    private BankAccountRepository bankAccountRepository;
    public AccountRestController(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }
    @GetMapping("/bankaccounts")
    public List<Bankaccount> getBankaccounts(){
        return bankAccountRepository.findAll();
    }
    @GetMapping("/bankaccounts/{id}")
    public Bankaccount bankaccount (@PathVariable String id){
        return bankAccountRepository.findById(id)
                .orElseThrow(()->new RuntimeException(String.format("Bankaccount with id %s not found",id)));
    }
    @PostMapping("/bankaccounts")
    public Bankaccount save(@RequestBody Bankaccount bankaccount){
       if(bankaccount.getId()==null) bankaccount.setId(UUID.randomUUID().toString());

        return bankAccountRepository.save(bankaccount);
    }
    @PutMapping("/bankaccounts/{id}")
    public Bankaccount bankaccount (@PathVariable String id, @RequestBody Bankaccount bankaccount){
        Bankaccount account=bankAccountRepository.findById(id).orElseThrow();
        if (bankaccount.getBalance()!=null) account.setBalance(bankaccount.getBalance());
        if (bankaccount.getCreatedAt()!=null) account.setCreatedAt(new Date());
        if (bankaccount.getType()!=null) account.setType(bankaccount.getType());
        if (bankaccount.getCurrency()!=null) account.setCurrency(bankaccount.getCurrency());
        return bankAccountRepository.save(bankaccount);


    }
    @DeleteMapping("/bankaccounts/{id}")
    public void deleteBankaccount(@PathVariable String id){
         bankAccountRepository.deleteById(id);
    }
}
