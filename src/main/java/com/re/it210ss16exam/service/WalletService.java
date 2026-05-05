package com.re.it210ss16exam.service;

import com.re.it210ss16exam.model.entity.Wallet;
import com.re.it210ss16exam.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WalletService {
    @Autowired
    private WalletRepository walletRepository;

    @Transactional
    public void transferMoney(Long fromId, Long toId, Double amount) {
        Wallet fromWallet = walletRepository.findById(fromId).get();
        fromWallet.setBalance(fromWallet.getBalance() - amount);
        walletRepository.save(fromWallet);

        if(true) {
            throw new RuntimeException("Có lỗi xảy ra");
        }

        Wallet toWallet = walletRepository.findById(toId).get();
        toWallet.setBalance(toWallet.getBalance() + amount);
        walletRepository.save(toWallet);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message){
        System.out.println("Log hệ thống: " + message);
    }
}
