# Backend Learning Notes with Java

Welcome to my backend development repository!
This project serves as a comprehensive collection of notes, 
code snippets, and key concepts 
I've learned while mastering backend engineering with Java.


 ## 1. Basic Syntax 
Basic syntax in Java defines the set of rules and symbols that determine
how programs are written and interpreted by the compiler. 
It includes the structure of classes and methods, the usage of keywords, case sensitivity,
and the implementation of statements terminated by semicolons.

 **Syntax** = language ke rules jinke according hume code likhna hota hai.

int = age 25;  In-correct

int age = 25; Correct

Java compiler ke paas kuch strict rules hain:
- int keyword hai
- age identifier hai
- = assignment operator hai
- 25 literal hai
- ;  statement terminator hai

    
    Compiler in sabko rules ke according analyze karta hai.


## 2. Lifecycle of a Program
The lifecycle of a Java program describes the sequence of stages a source file undergoes to become an executable application.
It begins with writing code in a .java file, which is then compiled by the javac compiler into platform-independent 
bytecode stored in a .class file. This bytecode is subsequently loaded into the Java Virtual Machine (JVM), 
where it is verified and executed by the interpreter or the Just-In-Time (JIT) compiler to perform the intended tasks.

**_.java file human-readable source code contain karti hai_.**
Ab .java file ko Java compiler compile karta hai.

Command - **javac Main.java**

    Main.java
    │
    │ javac
    ▼
    Main.class
**_.class file mein Java bytecode hota hai._** Bytecode ek intermediate instruction format hai jo JVM ke liye designed hai.

Ye theoretically different operating systems par same bytecode ho sakta hai:because actual platform-specific execution JVM handle karti hai.

### Yahi Java ka famous concept hai: **_Write Once, Run Anywhere_**


                 Main.java
                 │
                 ▼
              javac
                 │
                 ▼
             Main.class
              Bytecode
                 │
       ┌─────────┼─────────┐
       ▼         ▼         ▼
    Windows     Linux     macOS
       │         │         │
      JVM       JVM       JVM
       │         │         │
       ▼         ▼         ▼
      CPU       CPU       CPU

##### .class file platform-independent hoti hai, lekin JVM platform-specific hoti hai.



        Developer
           │
           ▼
     Write Java Code
           │
           │  Main.java
           ▼
       javac Compiler
           │
           ▼
     Bytecode Generated
           │
           │  Main.class
           ▼
      Class Loader
           │
           ▼
       Bytecode
       Verification
           │
           ▼
     JVM Runtime Area
           │
           ▼
    ┌─────────────────────┐
    │ Interpreter          │
    │        +             │
    │ JIT Compiler         │
    └─────────────────────┘
    │
    ▼
    Machine Instructions
    │
    ▼
    CPU
    │
    ▼
    Program Output

## 3. Data Types

Java mein Data Types define karte hain ki kisi variable mein kis type ka data store hoga, us data ko kitni memory chahiye, aur us par kaun-se operations perform kiye ja sakte hain.

Data types in Java specify the different sizes and values that can be stored in a variable. They are categorized into two main groups: primitive types, which include basic building blocks like integers, characters, and booleans, and non-primitive types, which include objects and arrays. Every variable in Java must have a declared data type to determine the kind of data it can hold and the operations that can be performed on it.

### i. Primitive data types
### ii.Object references

A variable of an object reference type is different from a variable of a primitive type. A variable of an object type is also called a reference. The variable itself does not contain the object, but contains a reference to the object. The reference points to somewhere else in memory where the whole object is stored. Via the reference stored in the variable you can access fields and methods of the referenced object. It is possible to have many different variables reference the same object. This is not possible with primitive data types

The Java language contains the following primitive data types:

Data type	Description
boolean	A binary value of either true or false

byte	8 bit signed value, values from -128 to 127

short	16 bit signed value, values from -32.768 to 32.767

char	16 bit Unicode character

int	32 bit signed value, values from -2.147.483.648 to 2.147.483.647

long	64 bit signed value, values from -9.223.372.036.854.
775.808 to 9.223.372.036.854.775.808

float	32 bit floating point value

double	64 bit floating point value



## 4. Variables and Scopes 

In Java there are four types of variables:

Non-static fields : 
A non-static field is a variable that belongs to an object. Objects keep their internal state in non-static fields. Non-static fields are also called instance variables, because they belong to instances (objects) of a class. 

Static fields  : A static field is a variable that belongs to a class. A static field has the same value for all objects that access it. Static fields are also called class variables. 

Local variables : A local variable is a variable declared inside a method. A local variable is only accessible inside the method that declared it

Parameters: A parameter is a variable that is passed to a method when the method is called. Parameters are also only accessible inside the method that declares them, although a value is assigned to them when the method is called. 

#### Scopes : The scope of a variable determines where in your code you can access and use that variable. Understanding scope is crucial to avoid naming conflicts and ensure data is accessed correctly within different parts of your program.


## 5. TypeCasting

Type casting is the process of converting a variable from one data type to another. This is often necessary when you need to perform operations between variables of different types, or when you need to store a value of one type in a variable of another type. In Java, type casting can be either implicit (automatic) or explicit (requiring a cast operator).

1. Widening Type Casting: In Widening Type Casting, Java automatically converts one data type to another data type.Widening type casting is the process of converting a lower data type to a higher data type. It is also referred to as implicit conversion or casting down. This process is performed automatically and is safe, as there is no risk of data loss. This kind of type conversion and casting in Java happens when:

    The target type is greater than the source type.

    The two data types are compatible.

2. Narrowing Type Casting :
Narrowing type casting is the process of reducing a larger data type to a smaller one. Other names for this are casting up or explicit type casting in Java. It does not happen on its own. If we do not do this explicitly, we will get a compile-time error. The narrowing type casting is unsafe because data loss might occur due to the smaller range of allowed values of the lower data type. A cast operator helps in explicit casting.


## 6. Strings and Methods

Strings are sequences of characters, like words or sentences, used to represent text in programming. Methods are actions you can perform on these strings, such as finding their length, changing their case (uppercase or lowercase), or extracting parts of them. These methods allow you to manipulate and work with text data effectively.



## 7. Varargs 

Varargs ka full form hai Variable Arguments. Iska matlab hai ki ek method ko tum zero, one, ya multiple arguments pass kar sakte ho, bina har argument ke liye alag parameter declare kiye.


## 8. Arrays 

A Java Array is a collection of variables of the same type. For instance, an array of int is a collection of variables of the type int. The variables in the array are ordered and each have an index.
Once an array has been created its size cannot be resized. In some programming languages (e.g. JavaScript) arrays can change their size after creation, but in Java an array cannot change its size once it is created.
intArray = new int[10];

This example creates an array of type int with space for 10 int variables inside.

String[] stringArray = new String[10];

Java allows you to create an array of references to any type of object (to instances of any class).

#### Java Array Literals

int[]   ints2 = { 1,2,3,4,5,6,7,8,9,10 }; 

 String[] strings = {"one", "two", "three"};

## OOPS

### Classes And Objects :

Classes are blueprints for creating objects, which are instances of those classes. A class defines the characteristics (attributes) and behaviors (methods) that objects of that class will possess. Think of a class as a template and an object as a specific instance created from that template.

### Attributes and Methods :

Attributes are variables that hold data about an object, defining its state or characteristics. Methods are functions that define the behavior of an object, allowing it to perform actions or operations. Together, attributes and methods encapsulate the data and behavior of an object within a class.

### Static keyword
When you declare a variable or a method as static, it belongs to the class, rather than a specific instance.This means that only one instance of a static member exists, even if you create multiple objects of the class, or if you don’t create any. It will be shared by all objects.

The static keyword can be used with variables, methods, code blocks and nested classes.

##### Static Variables

public class MyClass {
    public static void main(String[] args){
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        System.out.println(Counter.COUNT);
    }
}

public class Counter {
    public static int COUNT =0;
    Counter(){
        COUNT++;
    }
}


##### Static Methods

A static method belongs to the class rather than instances. Thus, it can be called without creating instance of class. It is used for altering static contents of the class. There are some restrictions of static methods :

Static method can not use non-static members (variables or functions) of the class.


Static method can not use this or super keywords.


public class Counter {
  public static int COUNT = 0;
  Counter() {
    COUNT++;
  }

  public static void increment(){
    COUNT++;
  }
}

public class MyClass {
  public static void main(String[] args) {
    Counter.increment();
    Counter.increment();
    System.out.println(Counter.COUNT);
  }
}
// Outputs "2"

##### Static Blocks

Static code blocks are used to initialise static variables. These blocks are executed immediately after declaration of static variables.

public class Saturn {
  public static final int MOON_COUNT;

  static {
    MOON_COUNT = 62;
  }
}

public class Main {
  public static void main(String[] args) {
    System.out.println(Saturn.MOON_COUNT);
  }
}
// Outputs "62"


### Final Keyword

The final keyword in Java is a non-access modifier used to apply restrictions on a variable, method, or class. When applied to a variable, it makes the variable's value constant after initialization. When applied to a method, it prevents the method from being overridden in a subclass. When applied to a class, it prevents the class from being subclassed (inherited).

### Nested Classes

Nested classes are classes defined inside another class. The class that contains the inner class is known as the outer class. Nested classes can access members of the outer class, even if they are declared private. They are a way to logically group classes that are only used in one place, increasing encapsulation and maintainability.

In Java nested classes are considered members of their enclosing class. Thus, a nested class can be declared public, package (no access modifier), protected and private


The different Java nested class types are:

#### Static nested classes

Static nested classes are declared in Java like this:

public class Outer {

  public static class Nested {

  }

}
Outer.Nested instance = new Outer.Nested();
In Java a static nested class is essentially a normal class that has just been nested inside another class. Being static, a static nested class can only access instance variables of the enclosing class via a reference to an instance of the enclosing class.


#### Non-static nested classes (Inner Classes)

Non-static nested classes in Java are also called inner classes. Inner classes are associated with an instance of the enclosing class. Thus, you must first create an instance of the enclosing class to create an instance of an inner class. 

public class Outer {

  public class Inner {
  }

}

Outer outer = new Outer();
Outer.Inner inner = outer.new Inner();


##### Inner Class Shadowing

public class Outer {

    private String text = "I am Outer private!";

    public class Inner {

        private String text = "I am Inner private";

        public void printText() {
            System.out.println(text);
        }
    }
}

Java makes it possible though, for the Inner class to refer to the text field of the Outer class. To do so it has to prefix the text field reference with Outer.this. (the outer class name + .this. + field name) like this:

public class Outer {

    private String text = "I am Outer private!";

    public class Inner {

        private String text = "I am Inner private";

        public void printText() {
            System.out.println(text);
            System.out.println(Outer.this.text);
        }
    }
}


#### Local classes


Local classes in Java are like inner classes (non-static nested classes) that are defined inside a method or scope block ({ ... }) inside a method.

class Outer {

    public void printText() {

        class Local {

        }

        Local local = new Local();
    }

}



#### Anonymous classes

Anonymous classes in Java are nested classes without a class name. They are typically declared as either subclasses of an existing class, or as implementations of some interface.


public class SuperClass {

  public void doIt() {
    System.out.println("SuperClass doIt()");
  }

}

SuperClass instance = new SuperClass() {

    public void doIt() {
        System.out.println("Anonymous class doIt()");
    }
};

instance.doIt();

Running this Java code would result in Anonymous class doIt() being printed to System.out. The anonymous class subclasses (extends) SuperClass and overrides the doIt() method.



### Packages

Packages are a mechanism for organizing related classes, interfaces, and sub-packages into a hierarchical namespace. They act like folders in a file system, allowing developers to group functional components together to improve code maintainability and avoid naming conflicts. By grouping related types, packages also provide a way to control access levels, as classes within the same package can have specialized visibility to each other.


### Object Lifecycle

The object lifecycle refers to the series of stages an object goes through from its creation (allocation of memory) to its destruction (reclaiming of memory). These stages typically include object creation, initialization, usage, and eventual garbage collection when the object is no longer needed. Understanding this lifecycle is crucial for efficient memory management and preventing resource leaks.


### Method Chaining

Method chaining is a programming technique where multiple method calls are made sequentially on the same object, one after another, in a single statement. Each method in the chain returns an object, allowing the next method to be called on that returned object. This approach enhances code readability and conciseness by reducing the need for temporary variables and intermediate steps.


#### 1. Without Method Chaining


    class Student {
        String name;
        int age;

        void setName(String name) {
            this.name = name;
        }

        void setAge(int age) {
            this.age = age;
        }

        void display() {
             System.out.println(name + " " + age);
        }
    }

    public class Main {
        public static void main(String[] args) {

        Student s = new Student();

        s.setName("Tushar");
        s.setAge(22);
        s.display();
        }
    }


#### 2. With Method Chaining

    class Student {
        String name;
        int age;

        Student setName(String name) {
            this.name = name;
            return this;
        }

        Student setAge(int age) {
            this.age = age;
            return this;
        }

        Student display() {
            System.out.println(name + " " + age);
            return this;
        }
    }



    public class Main {
        public static void main(String[] args) {

        Student s = new Student();

        s.setName("Tushar")
         .setAge(22)
         .display();
        }
    }


### Enums

Enums, short for enumerations, are a special data type in Java that represent a group of named constants. They allow you to define a type that can only take on a specific set of predefined values. This makes your code more readable and less prone to errors by restricting the possible values a variable can hold.

A Java enum type is a special kind of Java class

An enum can contain constants, methods etc. Java enums were added in Java 5.

    public enum Level {
        HIGH,
        MEDIUM,
        LOW
    }

### Record

A record is a special type of class in Java that is designed to hold immutable data. It automatically generates methods like equals(), hashCode(), and toString() based on the components declared in its header, reducing boilerplate code. Records are useful for creating data transfer objects (DTOs) or simple data aggregates where the primary purpose is to store and access data.


### Initializer Block

Java में Initializer Block एक ऐसा block होता है जिसमें हम object या class के initialize होने से पहले कुछ code लिखते हैं, जो automatically execute होता है

मान लो तुमने एक Java class बनाई और उसमें कुछ variables हैं। जब भी तुम उसका object बनाते हो, तो तुम चाहते हो कि constructor execute होने से पहले कुछ common initialization का काम हो जाए।


Java में दो प्रकार के Initializer Blocks होते हैं:



#### 1. Instance Initializer Block

इसमें हम केवल { } का इस्तेमाल करते हैं। इसके अंदर लिखा code हर बार नया object बनने पर execute होता है।


    class Student {

        int age;

        // Instance Initializer Block
        {
            age = 20;
            System.out.println("Initializer Block Executed");
        }

        // Constructor
        Student() {
            System.out.println("Constructor Executed");
        }

        public static void main(String[] args) {

            Student s1 = new Student();

            System.out.println("Age: " + s1.age);

            System.out.println("----------");

            Student s2 = new Student();
        }
    }

    Output:

    Initializer Block Executed
    Constructor Executed
    Age: 20
    ----------
    Initializer Block Executed
    Constructor Executed


#### 2. Static Initializer Block

Static initializer block को static keyword के साथ लिखा जाता है।

इसकी खासियत है कि यह केवल एक बार execute होता है, जब JVM उस class को initialize करती है।



    class Database {

    static String databaseName;

    // Static Initializer Block
    static {
        databaseName = "MySQL";
        System.out.println("Static Block Executed");
    }

    Database() {
        System.out.println("Constructor Executed");
    }

    public static void main(String[] args) {

        Database d1 = new Database();

        Database d2 = new Database();

        System.out.println(databaseName);
    }
    }

    Output:

    Static Block Executed
    Constructor Executed
    Constructor Executed
    MySQL



###  Constructor Chaining

जब एक constructor दूसरे constructor को call करता है, तो उसे Constructor Chaining कहते हैं।


Java में इसके लिए दो keywords होते हैं:
- this() → Same class के दूसरे constructor को call करता है।
- super() → Parent class के constructor को call करता है।


#### 2. this() keyword


    class Student {

    Student() {
        System.out.println("Default Constructor");
    }

    Student(int age) {
        this(); // Calls default constructor
        System.out.println("Parameterized Constructor");
    }

        public static void main(String[] args) {
            Student s1 = new Student(22);
        }
    }

    Output:

    Default Constructor
    Parameterized Constructor


#### 3. super() keyword

अब मान लो तुम्हारी दो classes हैं:
- Parent class: Animal
- Child class: Dog


class Animal {

    Animal() {
        System.out.println("Animal Constructor");
    }
    }

    class Dog extends Animal {

    Dog() {
        super();
        System.out.println("Dog Constructor");
    }

    public static void main(String[] args) {

        Dog d = new Dog();
    }
    }

    Output:
    Animal Constructor
    Dog Constructor


क्योंकि जब Child class का object बनता है, तो सबसे पहले Parent class का constructor execute होना जरूरी है।



### Pass by Value / Pass by Reference

Pass by value and pass by reference are two different ways of passing arguments to a function or method. In pass by value, a copy of the variable's value is passed to the function, so any changes made to the parameter inside the function do not affect the original variable. In pass by reference, a direct reference to the variable is passed, meaning that changes made to the parameter inside the function will directly affect the original variable.


Java is always Pass by Value. Java में Pass by Reference नहीं होता।


#### 1. Pass by Value क्या होता है?

इसमें method को original variable की value की एक copy मिलती है।

इसलिए method के अंदर parameter की value change करने पर original variable change नहीं होता।



    class Test {

    static void change(int x) {
        x = 100;
        System.out.println("Inside method: " + x);
    }

    public static void main(String[] args) {

        int a = 10;

        change(a);

        System.out.println("Outside method: " + a);
    }
    }

    Output:
    Inside method: 100
    Outside method: 10


Internally क्या हुआ?
जब हमने change(a) call किया:
1. a की value 10 थी।
2. Java ने उसकी copy x में रख दी।
3. x = 100 करने से केवल copy change हुई।
4. Original variable a अभी भी 10 है।


#### 2. Pass by Reference क्या होता है?


Pass by Reference का मतलब है कि method को variable का direct reference दिया जाता है।

इसमें method के अंदर variable को change करने पर original variable भी change हो सकता है।

यह concept C++ में pointers और references के माध्यम से समझ सकते हो।


    #include <iostream>
    using namespace std;

    void change(int &x) {
        x = 100;
    }

        int main() {
        int a = 10;

        change(a);

        cout << a; // 100
    }

यहाँ int &x reference parameter है। इसलिए original variable a change हो गया।

लेकिन ध्यान दो: Java में इस तरह का reference parameter नहीं होता।



### Inheritance

Inheritance is a fundamental concept in object-oriented programming where a new class (called a subclass or derived class) acquires properties and behaviors from an existing class (called a superclass or base class). This allows for code reuse and the creation of hierarchical relationships between classes, promoting a more organized and maintainable codebase. The subclass can extend the superclass by adding new attributes and methods or overriding existing ones.

Inheritance का मतलब है कि एक class दूसरी class के properties (variables) और behaviours (methods) को acquire कर सकती है।



### Abstraction


The abstract keyword in Java is used to declare a class or a method that cannot be instantiated directly or must be implemented by subclasses, respectively. It is a key part of Java's abstraction mechanism, allowing developers to define abstract classes and methods that provide a blueprint for other classes.

A Java abstract class is a class which cannot be instantiated, meaning you cannot create new instances of an abstract class.The purpose of an abstract class is to function as a base for subclasses. 

    public abstract class MyAbstractClass {

    }

That is all there is to declaring an abstract class in Java. Now you cannot create instances of MyAbstractClass.

An abstract class can have abstract methods. You declare a method abstract by adding the abstract keyword in front of the method declaration.

    public abstract class MyAbstractClass {

        public abstract void abstractMethod();
    }

An abstract method has no implementation. It just has a method signature.

If a class has an abstract method, the whole class must be declared abstract. Not all methods in an abstract class have to be abstract methods. An abstract class can have a mixture of abstract and non-abstract methods

Subclasses of an abstract class must implement (override) all abstract methods of its abstract superclass.

    public class MySubClass extends MyAbstractClass {

        public void abstractMethod() {
            System.out.println("My method implementation");
        }
    }

The only time a subclass of an abstract class is not forced to implement all abstract methods of its superclass, is if the subclass is also an abstract class.


### Java Interfaces vs. Abstract Classes






































### Encapsulation

Encapsulation is a fundamental concept in object-oriented programming where data and the methods that operate on that data are bundled together as a single unit. This unit, often a class, hides the internal state of the object from the outside world and only exposes a controlled interface for interacting with it. This protects the data from accidental modification and allows for easier maintenance and modification of the code.

Encapsulation is one of the four fundamental OOP concepts

    /* File name : EncapTest.java */
    public class EncapTest {
        private String name;
        private String idNum;
        private int age;

        public int getAge() {
            return age;
        }

        public String getName() {
            return name;
        }

        public String getIdNum() {
            return idNum;
        }

        public void setAge( int newAge) {
            age = newAge;
        }

        public void setName(String newName) {
            name = newName;
        }

        public void setIdNum( String newId) {
            idNum = newId;
        }
    }

The fields of a class can be made read-only or write-only.

A class can have total control over what is stored in its fields.

    // Class "Person"
    class Person {
    private String name;
    private int age;

    // Setter Methods
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }

    // Getter methods
    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }
    }

    // The Main class to test encapsulated class "Person"
    public class Main {
    public static void main(String args[]) {
    // Objects to Person class
    Person per1 = new Person();
    Person per2 = new Person();

    // Setting the values
    per1.setName("Robert");
    per1.setAge(21);

    per2.setName("Riyan");
    per2.setAge(22);

    // Printing the values
    System.out.println("Person 1: Name : " + per1.getName() + " Age : " + per1.getAge());
    System.out.println("Person 2: Name : " + per2.getName() + " Age : " + per2.getAge());

    }
    }

### Interfaces

An interface in Java is a blueprint of a class. It specifies a set of methods that a class must implement if it claims to implement the interface. Think of it as a contract: any class that "signs" the contract (implements the interface) agrees to provide specific behaviors (methods). Interfaces can also contain constants (static final variables). They help achieve abstraction and multiple inheritance in Java.

    public interface MyInterface {

        public String hello = "Hello";

        public void sayHello();
    }

A class that implements an interface must implement all the methods declared in the interface. The methods must have the exact same signature (name + parameters) as declared in the interface. The class does not need to implement (declare) the variables of an interface. Only the methods.


Once a Java class implements an Java interface you can use an instance of that class as an instance of that interface.

    MyInterface myInterface = new MyInterfaceImpl();

    myInterface.sayHello();

### Method Overloading and Overriding

Method overloading allows you to define multiple methods in the same class with the same name but different parameters (different number, types, or order of parameters). Method overriding, on the other hand, occurs when a subclass provides a specific implementation for a method that is already defined in its superclass. The method signature (name and parameters) must be the same in both the superclass and the subclass for overriding to occur.

    Comparing overriding and overloading
        Overriding	                                                        Overloading
        Implements “runtime polymorphism”	                                Implements “compile time polymorphism”
        The method call is determined at runtime based on the object type	The method call is determined at compile time
        Occurs between superclass and subclass	                            Occurs between the methods in the same class
        Have the same signature (name and method arguments)	                Have the same name, but the parameters are different
        On error, the effect will be visible at runtime	                    On error, it can be caught at compile time



### Static vs Dynamic Binding

Static binding, also known as early binding, happens at compile time. The compiler knows exactly which method will be called based on the type of the variable. Dynamic binding, or late binding, occurs at runtime. The specific method to be called is determined based on the actual object type, not the variable type, allowing for more flexibility and polymorphism.

Polymorphism allows an object to take multiple forms – when a method exhibits polymorphism, the compiler has to map the name of the method to the final implementation.

If it’s mapped at compile time, it’s a static or early binding.

If it’s resolved at runtime, it’s known as dynamic or late binding.


    public class Animal {

        static Logger logger = LoggerFactory.getLogger(Animal.class);

        public void makeNoise() {
            logger.info("generic animal noise");
        }

        public void makeNoise(Integer repetitions) {
            while(repetitions != 0) {
                logger.info("generic animal noise countdown " + repetitions);
                repetitions -= 1;
            }
        }
    }


    public class Dog extends Animal {

        static Logger logger = LoggerFactory.getLogger(Dog.class);
    
        @Override
        public void makeNoise() {
            logger.info("woof woof!");
        }
    }


On overloading a method, like the makeNoise() of Animal class, the compiler will resolve the method and its code at compile time. This is an example of static binding.

However, if we assign an object of type Dog to a reference of type Animal, the compiler will resolve the function-code mapping at runtime. This is dynamic binding.




## Collections

### Array vs ArrayList

Arrays and ArrayLists are both ways to store collections of elements in Java. An array is a fixed-size, ordered sequence of elements of the same data type. Once you declare its size, you cannot change it. An ArrayList, on the other hand, is a dynamic, resizable array implementation. It can grow or shrink as needed, allowing you to add or remove elements without worrying about the initial size.
An ArrayList is a resizable collection provided by the Java Collections Framework. Its size can grow or shrink dynamically when we add or remove elements.

ArrayList provides built-in methods like add(), remove(), get() and set(), which make data manipulation easier.


    import java.util.ArrayList;

    public class Main {
        public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

            numbers.add(10);
            numbers.add(20);
            numbers.add(30);
            numbers.add(40);

            System.out.println(numbers.get(0));
            System.out.println(numbers.size());
        }
    }

### Set 

Java Set is a collection of elements (Or objects) that contains no duplicate elements. Java Set is an interface that extends Collection interface. Unlike List, Java Set is NOT an ordered collection, it’s elements does NOT have a particular order. Java Set does NOT provide a control over the position where you can insert an element. You cannot access elements by their index and also search elements in the list.

Unlike List, Set DOES NOT allow you to add duplicate elements.

Java Set interface extends Collection interface. Collection interface extends Iterable interface. Some of the frequently used Set implementation classes are HashSet, LinkedHashSet, TreeSet, CopyOnWriteArraySet and ConcurrentSkipListSet. AbstractSet provides a skeletal implementation of the Set interface to reduce the effort in implementing Set.

    import java.util.*;

    public class ArrayToSet {
        public static void main(String[] args) {

        String[] vowels = {"a","e","i","o","u"};

        Set<String> vowelsSet = new HashSet<>(Arrays.asList(vowels));
        System.out.println(vowelsSet);

        /**
            * Unlike List, Set is NOt backed by array, 
            * so we can do structural modification without any issues.
        */
        vowelsSet.remove("e");
        System.out.println(vowelsSet);
        vowelsSet.clear();
        System.out.println(vowelsSet);
        }
    }


### Map

A Map is a data structure that stores data in key-value pairs. Each key is unique, and it maps to a specific value. Think of it like a dictionary where you use a word (the key) to look up its definition (the value). Maps allow you to efficiently retrieve, add, or remove values based on their associated keys.

    Map mapA = new HashMap();

    Map mapB = new TreeMap();


from Java 5, Java Generics makes it possible to limit the types of object you can use for both keys and values in a Map. Here is an example:

    Map<String, MyObject> map = new HashMap<String, MyObject>();

Only Java objects can be used as keys and values in a Java Map. In case you pass primitive values (e.g. int, double etc.) to a Map as key or value, the primitive values will be auto-boxed before being passed as parameters.

A given key can only occur in a Java Map one time. That means, that only a single key + value pair for each key can exist in the Map at the same time. In other words, for the key "key1" only one value can be stored in the same Map instance.
If you call put() more than once with the same key, the latest value passed to put() for that key will overwrite what is already stored in the Map for that key.

You can use the value null as a key in a Java Map

    Map map = new HashMap();

    map.put(null, "value for null key");

    Map<String, String> map = new HashMap<>();

    String value = map.get(null);

The value of a key + value pair stored in a Map is allowed to be null - so this is valid:

    map.put("D", null);

Just keep in mind that you will get a null out when you call get() later with that key - so this will return null:

    Object value = map.get("D");


he Java Map interface has a special method for checking if a Map is empty. This method is called isEmpty() and it returns either true or false.


### Queue

The Java Queue interface, java.util.Queue represents a data structure designed to have elements inserted at the end of the queue, and elements removed from the beginning of the queue. This is similar to how a queue in a supermarket works.

Since Queue is an interface you need to instantiate a concrete implementation of the interface in order to use it.

The following Queue implementations in the Java Collections API:

    java.util.LinkedList

    java.util.PriorityQueue


LinkedList is a pretty standard queue implementation. Elements in the queue are stored internally in a standard linked list data structure. This makes it fast to insert elements at the end (tail) of the list, and remove elements from the beginning (head) of the list.

PriorityQueue stores its elements internally according to their natural order (if they implement Comparable), or according to a Comparator passed to the PriorityQueue.

    Queue queueA = new LinkedList();

    Queue queueB = new PriorityQueue();


### Dequeue

The Java Deque interface, java.util.Deque, represents a double ended queue, meaning a queue where you can add and remove elements to and from both ends of the queue.

Because you can enqueue and dequeue from both ends of a Java Deque, you can use a Deque as both a queue and a stack.
The Java Deque interface extends the Java Queue interface


### Stack 

A stack is a fundamental data structure that follows the Last-In, First-Out (LIFO) principle.The Java Stack class actually implements the Java List interface, but you rarely use a Stack as a List - except perhaps if you need to inspect all elements currently stored on the stack.

We can obtain the size of a Java Stack, meaning the number of elements currently stored on the Stack, via the Stack size() method.

    int size = stack.size();

    Stack<String> stack = new Stack<String>();

    stack.push("123");
    stack.push("456");
    stack.push("789");

    Iterator iterator = stack.iterator();
    while(iterator.hasNext()){
        Object value = iterator.next();
    }


### Iterator

An Iterator in Java is an interface in the java.util package that allows us to traverse elements of a collection one by one without exposing its internal implementation.

It provides three main methods:
- hasNext() – checks whether another element is available.
- next() – returns the next element.
- remove() – removes the last element returned by the iterator (optional operation).




    import java.util.*;

    public class Main {
        public static void main(String[] args) {

            List<String> names = new ArrayList<>();

            names.add("Tushar");
            names.add("Rahul");
            names.add("Amit");

            Iterator<String> iterator = names.iterator();

            while (iterator.hasNext()) {
                String name = iterator.next();
                System.out.println(name);
            }
        }
    }


### Java Generics

Generics in Java allow us to write classes, interfaces, and methods that can work with different data types while providing compile-time type safety.Instead of writing separate classes or methods for different data types, we can use a type parameter such as T.


Generics help us:
- Achieve code reusability.
- Provide compile-time type safety.
- Reduce explicit type casting.
- Avoid many runtime ClassCastException errors.


    ArrayList list = new ArrayList();

    list.add("Java");
    list.add(100);
    list.add(10.5);

    String name = (String) list.get(1);

This compiles, but at runtime it throws ClassCastException because the element at index 1 is an Integer, not a String.

A generic class uses a type parameter to work with different data types.



    class Box<T> {

        private T value;

        public void setValue(T value) {
            this.value = value;
        }

        public T getValue() {
            return value;
        }
    }

    public class Main {
        public static void main(String[] args) {

            Box<String> stringBox = new Box<>();
            stringBox.setValue("Java");

            Box<Integer> intBox = new Box<>();
            intBox.setValue(100);

            System.out.println(stringBox.getValue());
            System.out.println(intBox.getValue());
        }
    }

    Java
    100


These are naming conventions, not mandatory keywords.
Parameter	Meaning
T	        Type
E	        Element
K	        Key
V	        Value
N	        Number





## Java Concurrency and Multithreading


Concurrency is the ability of a program to execute multiple tasks seemingly simultaneously. This doesn't necessarily mean they are running at the exact same instant, but rather that their execution overlaps in time. This can be achieved through techniques like multithreading, where a single program is divided into multiple threads that can run concurrently, or through asynchronous programming, where tasks can be started and then the program can continue executing other tasks without waiting for the first task to complete.


The java.util.concurrent package provides tools for creating concurrent applications.

#### Executor

Executor is an interface that represents an object that executes provided tasks.

#### ExecutorService

ExecutorService is a complete solution for asynchronous processing. It manages an in-memory queue and schedules submitted tasks based on thread availability.


### Threads

A thread is the smallest unit of execution within a Java process that allows a program to perform multiple tasks simultaneously. It represents an independent path of execution that shares the same memory space as other threads within the same application. Java manages these threads through the Thread class or by implementing the Runnable interface, enabling developers to execute background operations concurrently without blocking the main application flow.


### Virtual Threads

Virtual Threads are lightweight threads managed by the Java Virtual Machine (JVM). Unlike traditional operating system threads, which are relatively expensive to create and manage, virtual threads are designed to be extremely lightweight, allowing for the creation of millions of them. They are intended to improve the scalability and concurrency of Java applications by making it easier to write code that can handle a large number of concurrent operations without the overhead associated with traditional threads.


### Java Memory Model

The Java Memory Model (JMM) defines how threads in Java interact with memory. It specifies how and when different threads can see writes to shared variables, addressing issues like data visibility and race conditions in concurrent programs.

### Volatile Keyword

The volatile keyword in Java is a modifier that can be applied to instance variables. It ensures that all threads see the most up-to-date value of a variable. Without volatile, each thread might cache its own copy of the variable, leading to inconsistencies when multiple threads access and modify it concurrently. Using volatile forces the thread to read the variable's value directly from main memory, and write changes directly back to main memory, bypassing the thread's local cache.


































































































































































































































## Serialization and DeSerialization

In Java, Deserialization is the process of converting data from a stored or transferred format (such as JSON or XML) back into a Java object.

In simple words:
- Serialization: Java Object → JSON / Byte Stream
- Deserialization: JSON / Byte Stream → Java Object

Suppose you have this JSON data in your user.json file:

    {
    "user_id": "abcdef",
    "name": "Loverneet Singh",
    "hashed_password": "12345"
    }

You want to convert this JSON data into a Java User object.That's called Deserialization.

Jackson is a popular Java library used to convert JSON into Java objects and vice versa.
































## Spring Security 

Spring Security is a powerful and customizable authentication and access-control framework for Java applications, particularly those built with Spring.It provides a comprehensive range of security services, including authentication, authorization, and protection against common attacks like CSRF (Cross-Site Request Forgery).



### Core Concepts of Spring Security


#### 1. Authentication:

The process of verifying the identity of a user or system. In Spring Security, this involves validating credentials such as a username and password.The user submits credentials, which are authenticated by the system. If valid, the user is granted an Authentication object stored in the "SecurityContext"

#### 2. Authorization:

The process of determining whether a user has permission to perform a certain action or access a resource.Once authenticated, Spring Security checks if the user has the required roles or authorities to access specific resources or perform certain actions.


#### 3. SecurityContext:

A container that holds the security information of the current user, including their Authentication object. The SecurityContext is stored in a "ThreadLocal" and is available throughout the processing of the user’s request.

##### "A thread is a lightweight unit of execution within a process that allows multiple tasks to run concurrently."

1. Real-life example

    Maan lo tum ek restaurant mein kaam kar rahe ho:
- Worker 1 → Customer ka order leta hai.
- Worker 2 → Food prepare karta hai.
- Worker 3 → Payment handle karta hai.
Teeno apna-apna kaam simultaneously kar rahe hain.

Programming mein in workers ko Threads samajh sakte ho.


##### ThreadLocal Java ka ek class hai jo har thread ke liye alag-alag variable value maintain karta hai.

"ThreadLocal is a Java class that provides thread-specific variables. Each thread gets its own independent copy of the variable, so changes made by one thread do not affect other threads."

Spring Boot mein thread pools use hote hain, isliye kaam complete hone ke baad remove() karna zaroori hai. Otherwise ek request ka data reused thread mein next request tak reh sakta hai.

    public class ThreadLocalExample {

    // Create ThreadLocal variable
    private static ThreadLocal<String> user =
            new ThreadLocal<>();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            user.set("User A");

            System.out.println(
                Thread.currentThread().getName()
                + " : " + user.get()
            );
        });

        Thread t2 = new Thread(() -> {
            user.set("User B");

            System.out.println(
                Thread.currentThread().getName()
                + " : " + user.get()
            );
        });

        t1.start();
        t2.start();
    }
    }

    Output:

    Thread-0 : User A
    
    Thread-1 : User B







#### 4. Filter Chain:

 A series of filters that process incoming HTTP requests and outgoing responses to apply security logic.The filter chain intercepts every request, applying filters such as AuthenticationFilter, AuthorizationFilter, and others to ensure security requirements are met.


#### 5. WebSecurityConfigurerAdapter:   --(Depricated)

A base class that provides a convenient way to configure Spring Security for your application. By extending WebSecurityConfigurerAdapter, you can override methods to customize security settings such as authentication, authorization, and HTTP security.

#### 6.






## Networking related concept 


1. Socket असल में क्या है?

सॉकेट कोई हार्डवेयर या तार नहीं है, बल्कि यह ऑपरेटिंग सिस्टम (OS) द्वारा दिया गया एक सॉफ्टवेयर इंटरफ़ेस (API/Endpoint) है। यह दो चीज़ों से मिलकर बनता है:


    Socket = IP Address + Port Number

    • IP Address: यह बताता है कि दुनिया में कौन सा कंप्यूटर है (जैसे आपकी बिल्डिंग का पता)।

    • Port Number: यह बताता है कि उस कंप्यूटर के अंदर कौन सा ऐप या प्रोग्राम डेटा माँग रहा है (जैसे बिल्डिंग का फ्लैट नंबर)।

    
जब आपका ब्राउज़र (Chrome) और YouTube का सर्वर आपस में बात करते हैं, तो असल में दोनों तरफ़ के OS में बने दो सॉकेट एक वर्चुअल पाइप (Pipe) से जुड़ जाते हैं—एक तरफ़ से डेटा डाला जाता है और दूसरी तरफ़ निकलता है।