class parent{
    private static String name="Pravin";
    parent()
    {
        System.out.println(name);
    }
}
public class note extends parent {
    note()
    {

    }
    public static void main(String[] args) {
        note na=new note();
    }
}
