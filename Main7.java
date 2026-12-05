class Box<T>{
    T value;
    void setvalue(T value){
        this.value = value;
    }
    T getvalue(){
        return value;
    }

}
public class Main7{
    public static void main(String args[]){
        Box<String> b1 = new Box<>();
        b1.setvalue("srushti");
        System.out.println(b1.getvalue());

        Box<Integer> b2 = new Box<>();
        b2.setvalue(100);
        System.out.println(b2.getvalue());
        
    }
}