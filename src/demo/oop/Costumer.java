package demo.oop;

public class Costumer {
    static void main() {

//        Car car1 = new Car();
//        car1.brand = "mersedes";
//        car1.model = "clk";
//        car1.year = 2009;
//
//        car1.start();


        Calculator calculator1=new Calculator();
        calculator1.masinQiymeti=50000;
        calculator1.komissiya=100;
        calculator1.topla(calculator1.masinQiymeti, calculator1.komissiya);
        calculator1.cixma(calculator1.masinQiymeti, calculator1.komissiya);
    }
}
