package datatypes;
public class Test{
    public static void main(String[] args) {
        String name = "patil";
        String name2 = "patil1";
        String name3 = new String("patil");
//        System.out.println(name == name2);
//        System.out.println(name2==name3);
//
        int len= name.length();
        System.out.println(len);
        char c = name.charAt(2);
        System.out.println(c);


        int a= name.compareTo(name2);
        System.out.println(a);


        String aa = "newName";
        String b = "NEWNAME";
        System.out.println(aa.compareTo(b ));
        System.out.println(aa.compareToIgnoreCase(b));
    }
}