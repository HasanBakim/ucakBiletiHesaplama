import java.util.Scanner;
public class UcakBiletiHesaplama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int age, km, type;
        double price = 0.10;
        
        System.out.print("Mesafeyi km Türünden Giriniz:");
        km = input.nextInt();
        System.out.print("Yaşınızı Giriniz:");
        age = input.nextInt();
        System.out.print("Yolculuk Tipini Giriniz:");
        type = input.nextInt();

        double normalTutar = km * price;
        if((km >= 1) && (km <= 1000000)){
            switch(type){
                case 1:
                    if(age < 12){
                        double yasIndirimi = normalTutar * 0.50;
                        double indirimliTutar = normalTutar - yasIndirimi;
                        System.out.print("Toplam Tutar" + indirimliTutar);
                    } else if((age >= 12) && (age <= 24)) {
                        double yasIndirimi = normalTutar * 0.10;
                        double indirimliTutar = normalTutar - yasIndirimi;
                        System.out.print("Toplam Tutar:" + indirimliTutar);
                    } else if(age > 65){
                        double yasIndirimi = normalTutar * 0.30;
                        double indirimliTutar = normalTutar - yasIndirimi;
                        System.out.print("Toplam Tutar:" + indirimliTutar);
                    } else{
                        System.out.print("Toplam Tutar:" + normalTutar);
                    }
                    break;
                case 2:
                    if(age < 12){
                        double yasIndirimi = normalTutar * 0.50;
                        double indirimliTutar = normalTutar - yasIndirimi;
                        double gidisGelisIndirimi = indirimliTutar * 0.20;
                        double sonTutar = (indirimliTutar - gidisGelisIndirimi) * 2;
                        System.out.print("Toplam Tutar:" + sonTutar);
                    } else if((age >= 12) && (age <= 24)){
                        double yasIndirimi = normalTutar * 0.10;
                        double indirimliTutar = normalTutar - yasIndirimi;
                        double gidisGelisIndirimi = indirimliTutar * 0.20;
                        double sonTutar = (indirimliTutar - gidisGelisIndirimi) * 2;
                        System.out.print("Toplam Tutar:" + sonTutar);
                    } else if(age > 65){
                        double yasIndirimi = normalTutar * 0.30;
                        double indirimliTutar = normalTutar - yasIndirimi;
                        double gidisGelisIndirimi = indirimliTutar * 0.20;
                        double sonTutar = (indirimliTutar - gidisGelisIndirimi) * 2;
                        System.out.print("Toplam Tutar:" + sonTutar);
                    } else{
                        double gidisGelisIndirimi = normalTutar * 0.20;
                        double sonTutar = (normalTutar - gidisGelisIndirimi) * 2;
                        System.out.print("Toplam Tutar:" + sonTutar);
                    }
                    break;
                default:
                    System.out.print("Hatalı Tip Seçimi!");
            }
        } else{
            System.out.print("Hatalı km Bilgisi!");
        }
    }
    
}
