public class SayiBulma {
    
    public static void main(String[] args) {
        int[] sayilar = {15, 22, 8, 19, 31, 44, 7, 10, 3};
        int aranacak = 19;
        boolean bulundu = false;

        for (int sayi : sayilar) {
            if (sayi == aranacak) {
                bulundu = true;
                break;
            }
        }

        if (bulundu) {
            System.out.println(aranacak + " sayısı dizide bulunmaktadır.");
        } else {
            System.out.println(aranacak + " sayısı dizide bulunmamaktadır.");
        }
    }
}
