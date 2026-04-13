      //it is only useful for definition no coding quetions can be asked 
      // java developer write 1 st letter of class name as capital

// public class oops {

//     public static void main(String args[]){
//         Pen p1 = new Pen();
//         p1.setcolor("blue");
//         System.out.println(p1.color);
//         p1.serSize(5);
//         System.out.println(p1.size);

//         Bankaccount mybank  =  new Bankaccount();
//         mybank.username = "lakshman";
//         // mybank.password = "lakshman@466";          which was not possible

//         mybank.setpassword("lakshman@466");   // here we can set but neither we access
//          //  System.out.println(mybank.password);      which is not possible


//         // by default when we create an class then getters and setters fuction has
//         // to be created by convention


//     }

    
// }

// class Bankaccount{
//     public String username;        // refer to access modifier table
//     private String password;

//     void setpassword(String newpasw){
//         password = newpasw;
//     }

// }

// class Pen{ 
//     String color;
//     int size;

//     void setcolor(String newcolor){
//         color = newcolor;
//     }

//     void serSize(int newSize){
//         size = newSize;
//     }

// }



// class Student{

//     String name;
//     int age;
//     float percentage;

//     void setname(String newname){
//         name = newname;
//     }
//     void setage(int newage){
//         age = newage;
//     }
//     void findPercentage(int math,int phy,int che){
//         percentage = (math+phy+che) / 3;
//     }


// }





// public class oops {

//     public static void main(String args[]){
       
       
//         Pen p1 = new Pen();
// //        p1.color = "blue";        here can't use directly due to access modifier
//         System.out.println(p1.getcolor());    
//         p1.setcolor("yellow");
//         System.out.println(p1.getcolor());    

//         p1.setSize(10);
//         System.out.println(p1.getsize());


//     }
   
// }


// class Pen{ 
//     private String color;
//     private int size;

//     String getcolor(){
//         return this.color;
//     }

//     int getsize(){
//         return this.size;              // this is used to represent the object which is called
//     }

//     void setcolor(String newcolor){
//         color = newcolor;
//     }

//     void setSize(int newSize){
//         size = newSize;
//     }

// }




// these four concepts are pillars of oops   --> definitions must to remember
// Encapsulation
// Inheritance
// Abstraction
// Polymorphism 


// 1. Encapsulation = the wrapping up of data and methods under a single unit.
//                    it also implements data hiding.
//            eg : class,.. etc


// constructor --> refer notes, must watch video about constructor


// public class Oops{
//     public static void main(String args[]){

//         Student s1 = new Student();

        
//     }
// }


// class Student{
//     String name;
//     int age;

//     Student(){
//         System.out.println("Constuctor is called....");
//     }
// }


// public class Oops{
//     public static void main(String args[]){

//         Student s1 = new Student("lakshman",18);
//         System.out.println(s1.name);
//         System.out.println(s1.age);
        
//     }
// }


// class Student{
//     String name;
//     int age;

//     Student(String name,int age){
//         this.name = name;
//         this.age = age;
//         System.out.println("Constuctor is called....");
//     }
// }


// constructor overloading = calling the repective constructors when we
//                           call the object 



// public class Oops{
//     public static void main(String args[]){

//         //Student s1 = new Student(); // automatic constructor called will be stopped
//                                     // when we create our own constructor
//         Student s2 = new Student("lakshman");
//         Student s3 = new Student(989);
// //   Student s4 = new Student("ramudu",466);  // constructor didn't created
        
//     }
// }


// class Student{
//     String name;
//     int age;

// //     Student(){
// //       System.out.println("consructor is called : ");
// //     }

//     Student(String name){
//       this.name = name;

//     }
//     Student(int age){
//       this.age = age;
//     }


    
// }





























