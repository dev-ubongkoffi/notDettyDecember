
public class DinnerMenu1 {

    public static int ridersPay(int deliveries) {

        int amount;

        if (deliveries >= 70) {
            amount = 500;
        } else if (deliveries >= 60) {
            amount = 250;
        } else if (deliveries >= 50) {
            amount = 200;
        } else {
            amount = 160;
        }

        return (deliveries * amount) + 5000;
    }

    public static void main(String[] args) {

        System.out.println(ridersPay(80));
        System.out.println(ridersPay(25));

    }
}

