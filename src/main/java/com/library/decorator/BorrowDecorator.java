package com.library.decorator;

public abstract class BorrowDecorator implements BorrowService {

    protected BorrowService service;

    public BorrowDecorator(BorrowService service) {
        this.service = service;
    }

    @Override
    public void borrow() {
        service.borrow();
    }
}
