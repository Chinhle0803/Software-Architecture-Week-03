package com.library.decorator;

public class BasicBorrow implements BorrowService {

    @Override
    public void borrow() {
        System.out.print("Mượn sách cơ bản");
    }
}
