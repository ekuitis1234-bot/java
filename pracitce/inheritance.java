class parent{
   static int num =10;
}
class child extends parent{

}
public class inheritance {
    public static void main(String[] args) {
        child a = new child();
        a.num=20;
        System.out.println(a.num);
        child b = new child();
        System.out.println(b.num);
    }
}
