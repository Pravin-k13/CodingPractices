package TCSDigital;
public class Alloopsconcept extends Aclass { // inheritence
    int cal(int a,int b)
    {
        return a+b;
    }
    public static void main(String[] args) {
        Alloopsconcept obj=new Alloopsconcept();
        obj.num();
        System.out.println(obj.cal(10,20));
        obj.num(100);
    }
} 
class Bclass { 
    void num()
    {
        System.out.println(10);
    }
    void num(int x)
    {
        System.out.println("ans (compalie time poliymorphsim)"+x);
    }
}
abstract class Aclass extends Bclass{ //abstraction
    abstract int cal(int a,int b);
}
