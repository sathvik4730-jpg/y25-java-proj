package labexperiments;
class CurrencyConverter {
    double inrToUsd(double inr) {
        return inr / 83.0; // example rate
    }

    double usdToInr(double usd) {
        return usd * 83.0;
    }

    double inrToEur(double inr) {
        return inr / 90.0; // example rate
    }

    double eurToInr(double eur) {
        return eur * 90.0;
    }
}

public class Exp25 {
    public static void main(String[] args) {
        CurrencyConverter converter = new CurrencyConverter();

        double inrAmount = 1000;
        System.out.println(inrAmount + " INR = " + converter.inrToUsd(inrAmount) + " USD");
        System.out.println(inrAmount + " INR = " + converter.inrToEur(inrAmount) + " EUR");

        double usdAmount = 50;
        System.out.println(usdAmount + " USD = " + converter.usdToInr(usdAmount) + " INR");

        double eurAmount = 20;
        System.out.println(eurAmount + " EUR = " + converter.eurToInr(eurAmount) + " INR");
    }
}