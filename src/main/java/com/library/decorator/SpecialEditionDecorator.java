package com.library.decorator;

public class SpecialEditionDecorator extends BorrowDecorator {

    public SpecialEditionDecorator(BorrowService service) {
        super(service);
    }

    @Override
    public void borrow() {
        super.borrow();
        System.out.print(" + Phiên bản đặc biệt");
    }
}
