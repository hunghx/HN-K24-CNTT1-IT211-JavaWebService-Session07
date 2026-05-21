package com.bank.digital.transaction.service;

import org.springframework.stereotype.Service;



@Service

public class TransactionService {

    public boolean processPayment(String accountNumber, double amount) {

        System.out.println("SERVICE: Đang xử lý thanh toán cho tài khoản " + accountNumber);

        try { Thread.sleep(150); } catch (InterruptedException e) {

        }

        return true;

    }

//    Chỉ ra việc chèn code tính thời gian thủ công vi phạm nguyên tắc thiết kế nào trong lập trình?
    // OOAD(Phân tích thiết kế hướng đối tượng) - SOLID(5 nguyên tắc)

}