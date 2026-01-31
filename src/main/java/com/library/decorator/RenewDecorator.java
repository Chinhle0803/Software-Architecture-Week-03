package com.library.decorator;

public class RenewDecorator extends BorrowDecorator {

    public RenewDecorator(BorrowService service) {
        super(service);
    }

    @Override
    public void borrow() {
        super.borrow();
        System.out.print(" + Gia hạn thêm 7 ngày");
    }
}
