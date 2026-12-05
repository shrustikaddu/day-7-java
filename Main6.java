import java.util.ArrayList;
public class Main6{
    public static void main(String args[]){
        ArrayList names = new ArrayList();
        names.add("srush");
        names.add("salsh");
        System.out.println(names.get(0));

        names.set(1,"keeri");
    names.remove("keeri");
        System.out.println("Total: " +names.size());
        


    }
}