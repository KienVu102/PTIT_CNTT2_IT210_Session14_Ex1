package com.example.session14_ex1;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public void processPayment(Long orderId, Long walletId, double totalAmount) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            System.out.println("=> 1. Dang cap nhat trang thai don hang...");
            Order order = session.get(Order.class, orderId);
            if (order != null) {
                order.setStatus("PAID");
                session.merge(order);
            }

            System.out.println("=> Giả lập lỗi mạng bất ngờ...");
            if (true) {
                throw new RuntimeException("Kết nối đến cổng thanh toán thất bại!");
            }

            System.out.println("=> 2. Tru tien trong vi khach hang...");
            Wallet wallet = session.get(Wallet.class, walletId);
            if (wallet != null) {
                wallet.setBalance(wallet.getBalance() - totalAmount);
                session.merge(wallet);
            }

            transaction.commit();
            System.out.println("=> Thanh toan thanh cong!");

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
                System.out.println("=> ĐÃ ROLLBACK: Huy thao tac luu don hang, bao toan du lieu!");
            }
            System.out.println("=> Lỗi hệ thống: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}