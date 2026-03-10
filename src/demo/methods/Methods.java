package demo.methods;

public class Methods {
    /*
    bir metod yaz, men veren butun reqemleri 15 e vursun
     */


    static void main () {
        hesablayici(20);
        hesablama(600);
hesabla(2000);

    }

    static void hesablayici(int vurmaemeliyyati){
        System.out.println(vurmaemeliyyati *15);
    }

    static void hesablama(int bolmeEmeliyyati){
        System.out.println(bolmeEmeliyyati/15);
    }
    static void hesabla(int toplamaemeliyyati){
        System.out.println(toplamaemeliyyati+50);
    }
}

