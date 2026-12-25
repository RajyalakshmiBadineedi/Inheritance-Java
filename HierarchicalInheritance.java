class Vechile{
String Brand;
String Speed;
 void DisplayVechicle(String brand,String speed){
 this.Brand=brand;
 this.Speed=speed;
 System.out.println(brand);
 System.out.println(speed);
 }
 }
class Car extends Vechile{
    int doors;
   void  DispalyCar(int Doors){
        this.doors=Doors;
        System.out.println(Doors);
    }
}
class Bike extends Vechile{
    int types;
    void DisplayBike(int Types){
        this.types=Types;
        System.out.println(types);
    }
}
public class HierarchicalInheritance {
    public static void main(String[] args) {
        Car c=new Car();
        c.DispalyCar(4);
        c.DisplayVechicle("Bench","120km/hr");
        Bike b=new Bike();
        b.DisplayBike(2);
        b.DisplayVechicle("KTM","10km/hr");
    }
}
