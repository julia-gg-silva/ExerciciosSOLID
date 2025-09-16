interface DiscountCalculator {
    double calc (double amount);
}
class blackFriday implements DiscountCalculator{
    @Override
    public double calc(double amount) {
        return amount * 0.3;
    }
}

class coupon10 implements DiscountCalculator{

    @Override
    public double calc(double amount) {
        return amount * 0.1;
    }
}

class vip implements DiscountCalculator{

    @Override
    public double calc(double amount) {
        return amount * 0.2;
    }
}

class Main2{
    public static void main(String[] args) {

        blackFriday blackFriday = new blackFriday();
        coupon10 coupon10 = new coupon10();
        vip vip = new vip();

        int amout = 100;

        System.out.println( blackFriday.calc(amout));
        System.out.println(coupon10.calc(amout));
        System.out.println(vip.calc(amout));


    }
}
