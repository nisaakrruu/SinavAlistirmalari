public class AsalSayi {
    
    public static void main(String[] args) {
        int number = 1;
        int remainder = number % 2;
        //System.out.println("Remainder");
        boolean isPrime = true;

        if (number == 1) {
            System.out.println("The number is not prime.");
            return;
        }

        if (number < 1) {
            System.out.println("The number is gecersiz.");
        }

    for (int i = 2; i <= number; i++) {
        if (number % i == 0) {
            isPrime = false;
        }
    }

    if (isPrime) {
        System.out.println("The number is prime.");
    } else {
        System.out.println("The number is not prime.");
    }
}
}