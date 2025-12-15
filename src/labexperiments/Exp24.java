package labexperiments;
class ElectricityBill {
    String customerName;
    int units;

    ElectricityBill(String customerName, int units) {
        this.customerName = customerName;
        this.units = units;
    }

    double calculateBill() {
        double amount;
        if (units <= 100) {
            amount = units * 1.5;
        } else if (units <= 200) {
            amount = 100 * 1.5 + (units - 100) * 2.0;
        } else {
            amount = 100 * 1.5 + 100 * 2.0 + (units - 200) * 3.0;
        }
        return amount;
    }

    void displayBill() {
        System.out.println("Customer: " + customerName);
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: Rs. " + calculateBill());
    }
}

public class Exp24 {
    public static void main(String[] args) {
        ElectricityBill bill1 = new ElectricityBill("Vishal", 250);
        bill1.displayBill();
    }
}