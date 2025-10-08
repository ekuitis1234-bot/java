class a{
    static int a = 5;
    static{

        System.out.println("class loaded");
    }
    int b=10;
    static void abc(a object){
        System.out.println("hI there");
        System.out.println(object.b);
       
    }
    void efg(){
      abc(null);
    }
}
class b extends a{

}
class c extends a{

}
public class static_practice {
    public static void main(String[] args) {
        b obj1 = new b();
        c obj2 = new c();
        System.out.println(b.a);
        b.a=10;
        System.out.println(obj2.a);
        a.abc(obj1);

    }
}
