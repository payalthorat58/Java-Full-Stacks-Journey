//WORA: Write once, run anywhere.

//Multidimensional Array in Java


// import java.util.*;
// public class course {
//     public static void main(String[] args) {
//     int num[][]=new int[3][4];
//     for (int i=0;i<3;i++){
//         for (int j=0;j<4;j++){
//             Scanner sc=new Scanner(System.in);
//             System.out.println("Enter element:");
//             num[i][j]=sc.nextInt();
//         }
//     }
//      for (int i=0;i<3;i++){
//         for (int j=0;j<4;j++){
//             System.out.print(num[i][j] + " ");
//         }
//         System.out.println();
//     }
    
//     }
// }



//Jagged Array in Java

// import java.util.*;
// public class course {
//     public static void main(String[] args) {
//     int num[][]=new int[3][];
//     num[0]=new int[5];
//     num[1]=new int[3];
//     num[2]=new int[2];
//     for (int i=0;i<3;i++){
//         for (int j=0;j<(num[i].length);j++){
//             Scanner sc=new Scanner(System.in);
//             System.out.println("Enter element:");
//             num[i][j]=sc.nextInt();
//         }
//     }
//      for (int i=0;i<3;i++){
//         for (int j=0;j<(num[i].length);j++){
//             System.out.print(num[i][j] + " ");
//         }
//         System.out.println();
//     }
    
//     }
// }

//Array of Objects

// import java.util.*;
// class student{
//     int roll_no;
//     String name;
// }

// class course{
//     public static void main(String [] args){
//         student std_arr[]=new student[5];
//         for(int i=0;i<std_arr.length;i++){
//             std_arr[i]=new student();
//         }

//         for(int i=0;i<std_arr.length;i++){
//             Scanner sc=new Scanner(System.in);
//             System.out.println("Enter Student Name: ");
//             std_arr[i].name=sc.nextLine();
//             System.out.println("Enter Student Roll no.:");
//             std_arr[i].roll_no=sc.nextInt();
//         }

//         for(int i=0;i<std_arr.length;i++){
//             System.out.print(std_arr[i].roll_no + " " + std_arr[i].name);
//             System.out.println();
//         }
//     }
// }

//For each loop

// import java.util.*;
// class student{
//     int roll_no;
//     String name;
// }

// class course{
//     public static void main(String [] args){
//         student std_arr[]=new student[5];
//         for(int i=0;i<std_arr.length;i++){
//             std_arr[i]=new student();
//         } 
//         for (student s:std_arr){
//             Scanner sc=new Scanner(System.in);
//             System.out.println("Enter Student Roll Number: ");
//             s.roll_no=sc.nextInt();
//             System.out.println("Enter Student Name: ");
//             s.name=sc.next();

//         }
//         for (student s:std_arr){
//             System.out.print(s.roll_no + " " + s.name + "\n");
//         }

        
//     }
// }

//StringBuffer class - mutable strings using append method, StringBuffer class has many methods

//Encapsulation - Binding of data and methods together, keeping the class instances private and class methods public, and using public methods to set and get info.
//Right click - source action, generate getters and setters, select variables and you will get auto generated methods
//this keyword - differentiate between instance variable and local variable
//passing object as parameters
//constructors - initialize the objects
//constructor overloading - same constructor name but different parameters or different number of parameters
//java provided by default constructors
//static keyword - static keyword means the instance or method belongs to the class itself
//static instance is same for all objects
//you can call static methods and instances using class name itself, objects are not required to call them
//static methods can only have static variables, they can't have local variables
//if you pass objects to static methods, you can access local variables using object
//static block
// static{
//     name="phone";
//     System.out.println("Static block");
// }
//to load a class without creating any objects, we use class Class e.g. Class.forName(className:"");

//Naming Conventions
//class, constructor and interface - start with captial letters
//variables and methods - start with small letters
//constants - all capital
//Inheritance - Realtionship between two classes (is-a realtionship). Using instances and methods of one class in another class.
//parent/super/base class and child/sub/derived class
//Types of Inheritence
//1.Single level inheritance (Parent -- Child)
//2.Multi level inheritance (Grandparent -- Parent -- Child)
//3.Multiple inheritance ( Parent -- Child -- Parent) - using Interfaces
//When we implement inheritance bet two classes, let's say A and B, and we create object only of B, but still it will implement constructors of both the classes
//It's because every constructor has a method called super() by default
//Every class in java extends object class
//using this() method inside a constructor will call another constructor of same class first
//Method overriding - Same method name in different inherited classes with different implementation
//Packages in Java - folders in Java
//Java by default imports java.lang.* i.e. lang package
//.* only imports all the files of that particular package, but if the package consists of another package with some files to import that:
//import package1.package2.*;
//Access Modifiers  
// 1. default - in same package
// 2. public - everywhere
// 3. private - only within the class
// 4. protected - only within class and subclass (used only inside inherited)
//Polymorphism
// 1. Compile Time Polymorphism - method overloading
// 2. RunTime Polyorphism - method overriding
//final variable - whose value cannot be changed later on
//final class - class cannot be inherited
//final method - final method cannot be overridden e.g. public final void display(){};

//Object Class
//When we print a object, .toString method is called automatically, which returns the string of the object address
//e.g. public String toString(){
// System.out.println("This is a by default toString method")}
//Java can generate equals method to check if two objects are same, based on their hashcodes and attributes
//Right click - source action, generate and further process

//Upcasting - Same as type casting but for objects, changing the type of sub class to super class

// class A{
//     public void show(){
//         System.out.println("Method of A");
//     }
// }
// class B extends A{
//     public void display(){
//         System.out.println("Method of B");
//     }
// }
// public class course{
//     public static void main(String[] args){
//         A objA = (A) new B(); //Upcasting done implicitly
//         objA.show();
        
//     }
// }

//Downcasting - Changing the type of parent class to child class

// class A{
//     public void show(){
//         System.out.println("Method of A");
//     }
// }
// class B extends A{
//     public void show(){
//         System.out.println("Show method of B");
//     }
//     public void display(){
//         System.out.println("Method of B");
//     }
// }
// public class course{
//     public static void main(String[] args){
//         A objA = new B(); //Upcasting done implicitly
//         objA.show();
//         //obj A couldn't call display method of class B because it's a REFERENCE of class A
//         //Although while method overriding, it will call method of B cuz the object is created of B, not A
//         B objB= (B) objA; //Downcasting done explicitly
//         objB.display();
//         //assigned obj A to REFERENCE of B by downcasting, i.e. changing it's type to class A
        
//     }
// }

//Wrapper Classes - all the primitive data types can be considered as classes itself, whose objects can be created
// public class course{
//     int a = 5; //variable / autoboxing
//     Integer b = 6; //object
//     int c = b; //auto-unboxing
// }

//Conversion of String to Integer
//Integer class has a method int n = Integer.parseInt(string_name) which converts string to an integer

// Abstract Keyword: (Used for implementing interfaces in Java)
// Abstract method - Only declares methods, does not define them / need method to be abstract as well / all the abstract methods must be defined in inherited class
// Abstract class - Can have both abstract and normal methods, cannot create object of abstract class

//Inner Class - A class inside a class

// class A{
//     void show(){
//         System.out.println("Halloww");
//     }
//     class B{
//         public void display(){
//             System.out.println("bleh");
//         }
//     }
// }

// class course{
//     public static void main(String[] args){
//         A objA = new A();
//         objA.show();

//         A.B objB = objA.new B(); //To call class inside a class, ref of A is necessary
//         objB.display();
//     }
// }

// Anonymours Inner Class - gives different implementation to the class methods, can also be used with abstract class
// class A{
//     void display(){
//         System.out.println("bleh");
//     }
// }
// class course{
//     public static void main(String[] args){
//         //A obj = new A(); //normal creation of objects
//         A obj = new A() //different implementation without method overriding
//         {
//             void display()
//             {
//         System.out.println("ahahahah");
//             }
//         };
//         obj.display();

//     }
// }

//Interfaces - A class which has only abstract methods even if you don't mention public abstract
// to inherit the inferface, we use implements keyword, all methods of interface must be defined in the inherited class
// variables of the interface are by default final and static

//enum in Java - It's a class. A special data type which is used to define multiple constants

// enum Status{
//     Running, Failed, Successfull;
// }

// class course{
//     public static void main(String[] args){
//         Status [] s= Status.values();
//         for (Status ss: s){
//             System.out.println(ss + " "+ ss.ordinal()) ;

//         }
//     }
// }

//Annotations - @override

//Types of Interface
// 1. Normal
// 2. SAM - Functional/Single Abstract Method - has one method
// 3. Marker - blank Interface - update smtg to the compiler, concept of serialization/deserialization
//Lambda expression and functional interface
// @FunctionalInterface
// interface A{
//     void show(int i);
// }
// class course{
//     public static void main(String[]args){
//         A a1= (int i) ->
//         {
//             System.out.println("Hallow " + i);
//         };
        
        
        
//         a1.show(5);
//     }
// }

// @FunctionalInterface
// interface A{
//     int add(int i,int j);
// }
// class course{
//     public static void main(String[]args){
//         A a1= (int i, int j) -> i+j;
        
        
        
//         System.out.println(a1.add(4,5));
//     }
// }

// Exceptions - Run time errors are called as exceptions
//Exception Handling
// When an exception occurs, the execution of the code stops, so it is very important to handle the exceptions
// class course{
//     public static void main(String [] args){
//         int i=0;
//         // int j=0;
//         try{
//         int j=4/i;
//         System.out.println(j);}
//         catch(Exception e){
//             System.out.println("Cannot divide by zero!");
//         }
//         System.out.println("bleh");
        
//     }
// }


// Unchecked Exceptions - Not necessary to handle them
// e.g. ArithemeticException, ArrayIndexOu
// Checked Exceptions - Compulsorily needs to be handled

class course{
    public static void main(String[] args){
        try{
            int arr[]=new int[3];
            System.out.println(arr[3]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Please enter a valid array index");
        }
    }
}