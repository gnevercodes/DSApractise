import java.util.ArrayList; 
public class practise{
    public static void main(String[] args) {
        System.out.println("hello world");
        doesNothing("ganesh suckssss a fat one "); 

    }
    public static void doesNothing(String var){
        String name = var ; 
        System.out.println("just printing this thing %n" + name);
        int value = name.length(); 
        
        int value1 = (int)Math.random() ;
        
        objectExample one = new objectExample() ; 
        one.age = 23 ; 
        one.name= "a" ; 
        ArrayList<Integer> exampleOne = new ArrayList<Integer>() ; 
        Integer onish = 5 ; 
        exampleOne.add(onish) ; 
        boolean isThere = exampleOne.contains(onish) ; 
        System.out.println(isThere);
        int[] newone = new int[5]; 
        ArrayList<Integer> newOne1 = new ArrayList<Integer>(5) ; 
        // * access modifieres . 
        // ! public , private , protected and default . 



    }
}
class objectExample{
    static int age;  // instance variables 
    static String name ;  // methods ; 
    public static String studentDetails(){
        String details = name + age ; 
        return details ; 
        // byte short int long float double. 

    }
}
// * encapsulation 
class GoodDob {
    private int size ; 
    public int getSize(){
        return size ; // getter. 
    }
    public void setSize(int s){
        size = s ; 
    }
}
class inheritenceExample { 
    public int name ; 
    public int id ; 
    public String address ; 
    private int bankNumber ; 

    public void detailsOfAccountHolder(){
        System.out.println(
            "name of the account holder" + name + "id of the following holder:" + id + "address listed on the account " + address 
        );
    }
}
class creditLineExtensionCheck extends inheritenceExample{

    public boolean isCreditExtensionTrue(int name , int id){
        
        return true; 
    }
    
}
// * static binding and dynamic dispatch. 
// ! with polymorphism , the reference type can be superclass of the actual object type. 
// ! rules for overriding : arguments and return types must  be same. and the method can't be less accessible. 

// * the reason for using abstract methods is that when there is a need for a proper inheritable methods and also you can't think of any meaningful code to be put inside of the methods that we put in the super class. 

// the compiler checks mainly the type of the reference class , not the object type to see if it can call the method using the reference. 

abstract class poopo {
    abstract void shitting() ; 
}
class shitting extends poopo{

    int numberofPoops ; 
    @Override
    void shitting(){
        System.out.println("this is the actual shitting mechanism");
    }
}


absract class Report {
    void runReport() {

    }
    void printReport(){

    }
}
class SpecificReport extends Report {
    void runReport(){
        super.runReport(); 
        
    }
}

