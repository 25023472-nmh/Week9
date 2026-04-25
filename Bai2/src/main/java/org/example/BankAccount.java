package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Lớp đại diện cho tài khoản ngân hàng trong hệ thống.
 * Đã được tái cấu trúc tuân thủ Google Java Style.
 */
public class BankAccount {

    private static final Logger logger = LoggerFactory.getLogger(BankAccount.class);

    private String accountNumber;
    private double balance;

    /**
     * Constructor khởi tạo tài khoản.
     * @param accountNumber Số tài khoản
     * @param initialBalance Số dư ban đầu
     */
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        logger.info("Tạo tài khoản thành công: ID = {}", accountNumber);
    }

    /**
     * Hàm rút tiền có ghi log hệ thống.
     * @param amount Số tiền cần rút
     * @return true nếu rút thành công, false nếu thất bại
     */
    public boolean withdraw(double amount) {
        logger.debug("Yêu cầu rút {} từ tài khoản {}", amount, accountNumber);

        if (amount <= 0) {
            logger.warn("Cảnh báo: Số tiền rút <= 0 tại tài khoản {}", accountNumber);
            return false;
        }

        if (balance >= amount) {
            balance -= amount;
            logger.info("Rút thành công {}. Số dư hiện tại của TK {} là {}", amount, accountNumber, balance);
            return true;
        } else {
            logger.error("Lỗi giao dịch: Số dư không đủ để rút {} từ TK {}", amount, accountNumber);
            return false;
        }
    }

    public double getBalance() {
        return balance;
    }
}