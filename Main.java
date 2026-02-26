
abstract class Objects{
   
    abstract void showShape();
    public void shape(){
        System.out.println("I'm form abstract class");
    }
}

class Sphere extends Objects{

    void showShape() {
        System.out.println("Object type is Sphere.");
    }
}

class Cuboid extends Objects{
    
    void showShape() {
        System.out.println("Object type is Cuboid ");
    }
}

class prism extends Objects{
    
    void showShape() {
        System.out.println("Object type is Prism ");
    }
}

public class Main{
    public static void main(String args[]){
        Objects S = new Sphere();
        Objects C = new Cuboid();
        Objects P = new prism();

        S.showShape();
        S.shape();

        C.showShape();
        C.shape();

        P.showShape();
        P.shape();