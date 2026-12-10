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

### Interview Questions

1. What are the basic components of Java syntax?
- Answer: Keywords, identifiers, literals, operators, separators, comments, statements, classes, methods, and variables.
2. What is the purpose of the `main` method in a Java application?
- Answer: It is the entry point where the JVM starts executing a standalone Java application.
3. Why is Java a case-sensitive language?
- Answer: Java distinguishes uppercase and lowercase characters in identifiers and keywords, so `age` and `Age` are different.
4. What is a keyword in Java? Give examples.
- Answer: A keyword is a reserved word with predefined meaning, such as `class`, `public`, `static`, `void`, and `int`.
5. What is the difference between an identifier and a literal?
- Answer: An identifier names a program element, while a literal is a fixed value written directly in code.
6. What is the role of semicolons and braces in Java?
- Answer: A semicolon terminates a statement; braces group declarations and statements into a block.
7. What are comments, and what types are supported in Java?
- Answer: Comments document code and are ignored by the compiler; Java supports line, block, and documentation comments.
8. What are Java access modifiers?
- Answer: `public`, `protected`, package-private (no modifier), and `private` control member and class visibility.
9. What is the difference between a source file and a class file?
- Answer: A `.java` source file contains human-readable code, while a `.class` file contains compiled JVM bytecode.
10. Why must the public class name match the Java file name?
- Answer: The Java compiler uses that convention so it can find the source file and compiled public type.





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

### Interview Questions

1. What happens to a Java program from source code to execution?
- Answer: `javac` compiles `.java` source to `.class` bytecode, then the JVM loads, verifies, and executes it.
2. What is the role of the `javac` compiler?
- Answer: It checks Java source code and translates valid source into platform-independent bytecode.
3. What is Java bytecode?
- Answer: Bytecode is JVM instruction format stored in `.class` files.
4. How does the JVM make Java platform-independent?
- Answer: It provides platform-specific implementations that execute the same portable bytecode format.
5. What is the difference between JDK, JRE, and JVM?
- Answer: JDK provides development tools, JRE provides runtime libraries, and JVM executes bytecode.
6. What is the responsibility of the class loader?
- Answer: It locates, reads, and loads required classes into the JVM.
7. What does bytecode verification ensure?
- Answer: It checks structure and type safety so invalid bytecode cannot compromise the runtime.
8. What is the role of the interpreter and JIT compiler?
- Answer: The interpreter begins execution; the JIT compiler translates frequently used bytecode into optimized native code.
9. What does “Write Once, Run Anywhere” mean in Java?
- Answer: Compiled bytecode can run on any system with a compatible JVM.
10. Is the `.class` file platform-independent or the JVM platform-independent?
- Answer: The `.class` bytecode is platform-independent, while the JVM implementation is platform-specific.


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

### Interview Questions

1. How are Java data types categorized?
- Answer: They are categorized as primitive types and reference/object types.
2. What is the difference between primitive types and reference types?
- Answer: Primitive variables hold values directly; references hold addresses pointing to objects.
3. How much memory does each primitive Java type use?
- Answer: `boolean`/size JVM-dependent, `byte` 1 byte, `short`/`char` 2 bytes, `int`/`float` 4 bytes, and `long`/`double` 8 bytes.
4. Why is `char` 16 bits in Java?
- Answer: It uses 16-bit UTF-16 code units to support Unicode character representation.
5. What is the default value of primitive instance variables?
- Answer: Numeric types default to zero, `char` to `'\u0000'`, and `boolean` to `false`.
6. What is autoboxing and unboxing?
- Answer: Autoboxing converts primitive values to wrapper objects; unboxing converts wrappers back to primitives.
7. What is the difference between `int` and `Integer`?
- Answer: `int` is a primitive value, while `Integer` is an immutable object wrapper.
8. How are object references different from primitive values?
- Answer: A reference identifies object memory and can be `null`; a primitive always holds a value directly.
9. Can multiple variables refer to the same object in Java?
- Answer: Yes, each reference can point to the same object instance.
10. What is the difference between `float` and `double`?
- Answer: `float` is 32-bit single precision; `double` is 64-bit double precision.



## 4. Variables and Scopes 

In Java there are four types of variables:

Non-static fields : 
A non-static field is a variable that belongs to an object. Objects keep their internal state in non-static fields. Non-static fields are also called instance variables, because they belong to instances (objects) of a class. 

Static fields  : A static field is a variable that belongs to a class. A static field has the same value for all objects that access it. Static fields are also called class variables. 

Local variables : A local variable is a variable declared inside a method. A local variable is only accessible inside the method that declared it

Parameters: A parameter is a variable that is passed to a method when the method is called. Parameters are also only accessible inside the method that declares them, although a value is assigned to them when the method is called. 

#### Scopes : The scope of a variable determines where in your code you can access and use that variable. Understanding scope is crucial to avoid naming conflicts and ensure data is accessed correctly within different parts of your program.

### Interview Questions

1. What types of variables exist in Java?
- Answer: Instance variables, static/class variables, local variables, and parameters.
2. What is the difference between an instance variable and a static variable?
- Answer: Instance variables belong to each object; static variables belong to the class and are shared.
3. What is a local variable?
- Answer: It is declared inside a method or block and exists only within that scope.
4. What is a method parameter?
- Answer: It is a variable that receives a value passed to a method.
5. What is variable scope?
- Answer: Scope defines the region of code where a variable is accessible.
6. What are the rules for declaring local variables?
- Answer: They must be declared before use and must be definitely assigned before read.
7. Can local variables have default values?
- Answer: No, they do not receive default values automatically.
8. What happens when a local variable shadows an instance variable?
- Answer: The local variable hides the instance variable in that scope.
9. How can an instance variable be accessed when it is shadowed?
- Answer: Use `this.variableName` to access the instance variable explicitly.
10. How does variable scope help prevent naming and access problems?
- Answer: It limits lifetime and visibility, reducing accidental access and collisions.


## 5. TypeCasting

Type casting is the process of converting a variable from one data type to another. This is often necessary when you need to perform operations between variables of different types, or when you need to store a value of one type in a variable of another type. In Java, type casting can be either implicit (automatic) or explicit (requiring a cast operator).

1. Widening Type Casting: In Widening Type Casting, Java automatically converts one data type to another data type.Widening type casting is the process of converting a lower data type to a higher data type. It is also referred to as implicit conversion or casting down. This process is performed automatically and is safe, as there is no risk of data loss. This kind of type conversion and casting in Java happens when:

    The target type is greater than the source type.

    The two data types are compatible.

2. Narrowing Type Casting :
Narrowing type casting is the process of reducing a larger data type to a smaller one. Other names for this are casting up or explicit type casting in Java. It does not happen on its own. If we do not do this explicitly, we will get a compile-time error. The narrowing type casting is unsafe because data loss might occur due to the smaller range of allowed values of the lower data type. A cast operator helps in explicit casting.

### Interview Questions

1. What is type casting in Java?
- Answer: It is the conversion of a value or reference from one type to another.
2. What is widening primitive conversion?
- Answer: Converting a smaller primitive type to a larger compatible type, such as `int` to `long`.
3. What is narrowing primitive conversion?
- Answer: Converting a larger primitive type to a smaller type using an explicit cast.
4. What is the difference between implicit and explicit casting?
- Answer: Implicit casting happens automatically; explicit casting uses a cast operator.
5. Give an example of safe widening conversion.
- Answer: `long value = 25;` widens an `int` without losing data.
6. Why can narrowing conversion cause data loss?
- Answer: The target type may not represent the source value, such as `300` cast to `byte`.
7. What is an incompatible type cast?
- Answer: Casting types that do not have a valid conversion relationship, such as `String` to `int`.
8. What is the difference between casting primitives and objects?
- Answer: Primitive casting changes numeric representation; object casting changes the reference view within a hierarchy.
9. What is type casting in an inheritance hierarchy?
- Answer: Upcasting moves to a supertype; downcasting requires an explicit cast to a subtype.
10. What is the difference between `instanceof` and an explicit object cast?
- Answer: `instanceof` safely checks the runtime type, while a cast performs conversion and may throw `ClassCastException`.


## 6. Strings and Methods

Strings are sequences of characters, like words or sentences, used to represent text in programming. Methods are actions you can perform on these strings, such as finding their length, changing their case (uppercase or lowercase), or extracting parts of them. These methods allow you to manipulate and work with text data effectively.

### Interview Questions

1. Why are Java `String` objects immutable?
- Answer: Their value cannot change after construction, making strings safe for sharing and caching.
2. What is the difference between `==` and `equals()` for strings?
- Answer: `==` compares references; `equals()` compares character content.
3. What is the Java String Constant Pool?
- Answer: It is a JVM-managed pool that reuses certain string literals.
4. What is the difference between `String`, `StringBuilder`, and `StringBuffer`?
- Answer: `String` is immutable; `StringBuilder` and `StringBuffer` are mutable, with `StringBuffer` being synchronized.
5. When should you use `StringBuilder` instead of `StringBuffer`?
- Answer: Use `StringBuilder` for mutable string operations in a single-threaded context.
6. What is string concatenation, and how is it implemented?
- Answer: It joins strings; simple literal cases may optimize to one string, and repeated runtime concatenation often uses builder-like code.
7. What does the `substring()` method do?
- Answer: It returns a portion of a string between the specified indexes.
8. What is the difference between `charAt()` and `length()`?
- Answer: `charAt(index)` returns one character; `length()` returns the total character count.
9. What happens when you call methods on a `null` string reference?
- Answer: It throws `NullPointerException` unless the code handles `null` explicitly.
10. What is interning, and how does `String.intern()` work?
- Answer: Interning returns the canonical pooled reference for a string; `intern()` adds or finds the string in the pool.



## 7. Varargs 

Varargs ka full form hai Variable Arguments. Iska matlab hai ki ek method ko tum zero, one, ya multiple arguments pass kar sakte ho, bina har argument ke liye alag parameter declare kiye.

### Interview Questions

1. What are varargs in Java?
- Answer: Varargs let a method accept zero or more arguments of a declared type.
2. How is a varargs parameter declared in a method?
- Answer: It uses ellipsis syntax: `Type... name`.
3. How are varargs arguments received inside a method?
- Answer: They are received as an array of the declared element type.
4. Can a method have more than one varargs parameter?
- Answer: No, a method may have only one varargs parameter.
5. Can varargs be mixed with normal parameters?
- Answer: Yes, normal parameters may precede the varargs parameter.
6. What is the rule for the position of a varargs parameter?
- Answer: It must be the last parameter in the method signature.
7. How do you call a varargs method with no arguments?
- Answer: Pass no arguments for that parameter, so the method receives an empty array.
8. How do varargs differ from passing an array?
- Answer: Varargs allow individual arguments at the call site and internally pass them as an array.
9. Can varargs cause overloaded method ambiguity?
- Answer: Yes, when overloads differ only in broad or common varargs signatures.
10. Should varargs use an array or a collection for a large number of arguments?
- Answer: Both can work; collections are preferable when the API needs collection operations or a large flexible data model.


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

### Interview Questions

1. What is an array in Java?
- Answer: An array is a fixed-size ordered container of elements with the same component type.
2. How are arrays stored in memory?
- Answer: Arrays are objects whose elements occupy contiguous JVM-managed storage.
3. What is the difference between an array and an ArrayList?
- Answer: Arrays have fixed size and direct indexing; ArrayList is resizable and provides collection methods.
4. Can a Java array change its size after creation?
- Answer: No, but elements can change or be replaced.
5. What is the default value of array elements?
- Answer: Numeric elements are zero, booleans false, chars `'\u0000'`, and reference elements `null`.
6. How does the array index range work?
- Answer: Valid indexes range from `0` through `length - 1`.
7. What exception occurs for an invalid array index?
- Answer: `ArrayIndexOutOfBoundsException`.
8. How do you create a two-dimensional array?
- Answer: Use syntax such as `int[][] matrix = new int[3][4];`.
9. How do you sort or search array elements?
- Answer: Use `Arrays.sort()` and `Arrays.binarySearch()` or implement linear search.
10. What is the difference between a primitive array and an object array?
- Answer: A primitive array stores primitive values; an object array stores references to objects.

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

### Interview Questions

1. What are the four main pillars of object-oriented programming?
- Answer: Encapsulation, inheritance, polymorphism, and abstraction.
2. What is the difference between a class and an object?
- Answer: A class is a type or blueprint; an object is a runtime instance of that type.
3. How does inheritance promote code reuse?
- Answer: Subclasses reuse superclass fields and methods and can add or override behavior.
4. What is abstraction, and how are abstract classes different from interfaces?
- Answer: Abstraction exposes essential behavior and hides implementation; abstract classes can hold state and implementation, while interfaces primarily define contracts.
5. What is encapsulation, and how does it protect object state?
- Answer: It hides fields behind controlled access and validates changes through methods.
6. What is polymorphism?
- Answer: It lets a single method or reference act according to multiple runtime types.
7. What is the difference between method overloading and method overriding?
- Answer: Overloading varies parameters in the same class; overriding replaces a superclass method with the same signature.
8. What is the difference between static binding and dynamic binding?
- Answer: Static binding resolves overloaded or static calls at compile time; dynamic binding resolves instance overrides at runtime.
9. What is the purpose of the `final` keyword?
- Answer: It prevents reassignment of variables, overriding of methods, or subclassing of classes.
10. What are nested and inner classes, and when should they be used?
- Answer: Nested classes are declared in another class; inner classes are instance-associated and are useful for tightly coupled helper or callback types.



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

### Interview Questions

1. What is the difference between a Collection and a Map?
- Answer: Collection stores individual elements; Map stores unique-key-to-value pairs.
2. What is the difference between an array and an ArrayList?
- Answer: Arrays are fixed-size and language-level containers; ArrayList is resizable and part of the Collections Framework.
3. When should you use a Set instead of a List?
- Answer: Use Set when uniqueness is required and element position or duplicates are not important.
4. What is the difference between HashSet, LinkedHashSet, and TreeSet?
- Answer: HashSet has no order guarantee, LinkedHashSet preserves insertion order, and TreeSet maintains sorted order.
5. How does HashMap store key-value pairs?
- Answer: It hashes keys into buckets and uses collision handling, typically trees or linked nodes.
6. What is the difference between HashMap and Hashtable?
- Answer: HashMap is unsynchronized and permits one null key and null values; Hashtable is synchronized and rejects null keys and values.
7. What is the contract between `hashCode()` and `equals()`?
- Answer: Equal objects must have the same hash code; unequal objects may share a hash code.
8. How does a Queue differ from a Deque?
- Answer: Queue normally operates at head and tail; Deque supports insertion and removal at both ends.
9. How is a Stack implemented and what principle does it follow?
- Answer: It follows LIFO and provides push/pop operations, as implemented by `java.util.Stack` or `Deque`.
10. What is the purpose of an Iterator, and how does fail-fast behavior work?
- Answer: Iterator traverses collections one element at a time; fail-fast iterators detect concurrent structural modification and throw `ConcurrentModificationException`.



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

### Interview Questions

1. What is the difference between concurrency and parallelism?
- Answer: Concurrency manages overlapping tasks; parallelism executes tasks simultaneously on multiple cores.
2. What is a thread in Java?
- Answer: A thread is an independent execution path within a JVM process.
3. How can a thread be created in Java?
- Answer: Extend `Thread`, implement `Runnable`, implement `Callable`, or submit tasks to an executor.
4. What is the difference between `Runnable` and `Callable`?
- Answer: `Runnable` cannot return a result or checked exception; `Callable` can return a value and may throw an exception.
5. What is an `Executor` and why is it used?
- Answer: `Executor` is a task execution abstraction that decouples submission from thread creation.
6. What is `ExecutorService`, and how is it shut down?
- Answer: It extends executor lifecycle management and is shut down with `shutdown()` or `shutdownNow()`.
7. What is a race condition?
- Answer: It occurs when correct behavior depends on the timing of concurrent access to shared data.
8. How does the `volatile` keyword affect memory visibility?
- Answer: It makes reads and writes directly visible across threads and prevents variable caching.
9. What is a synchronized block or method?
- Answer: It provides mutual exclusion, allowing one thread at a time to execute the protected code.
10. What are virtual threads, and how do they differ from platform threads?
- Answer: Virtual threads are lightweight JVM-managed threads designed for high concurrency; platform threads map heavily to OS threads.

































































































































































































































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

### Interview Questions

1. What is serialization in Java?
- Answer: It is converting an object into a transferable or storable representation.
2. What is deserialization?
- Answer: It reconstructs an object from a serialized byte stream or structured format.
3. What is the difference between serialization and deserialization?
- Answer: Serialization writes object state; deserialization reads state and creates an object.
4. What does the `Serializable` interface represent?
- Answer: It is a marker interface indicating that a class supports Java object serialization.
5. What is `serialVersionUID`?
- Answer: It is a version identifier used to validate compatibility of serialized class forms.
6. What is the purpose of the `transient` keyword?
- Answer: It excludes a field from Java serialization.
7. How does Jackson perform JSON serialization?
- Answer: It inspects Java properties and writes them according to configured mappings and annotations.
8. What is the role of a deserializer or `ObjectMapper`?
- Answer: The deserializer converts JSON values into Java types; `ObjectMapper` orchestrates Jackson conversion.
9. How can unknown JSON fields be handled during deserialization?
- Answer: Ignore them with configuration or annotations, or map them when supported.
10. What are the security risks of deserializing untrusted data?
- Answer: It can expose code execution or data integrity risks, so untrusted data should be validated or blocked.

































## Proxy in Spring

In Java and Spring Boot, Proxy means a middleman object that controls access to another object.

in Spring, a Proxy sits between the client and the actual object.


    @Service
    public class UserService {

        public void createUser() {
            System.out.println("User created!");
        }
    }

Spring automatically creates proxies for beans when necessary.

There are two major types:

1. JDK Dynamic Proxy
- Uses Java's built-in Proxy API.
- Works with interfaces.
- Creates a proxy implementing the same interface.

2. CGLIB Proxy
- Creates a subclass of your actual class.
- Does not require an interface.
- Cannot proxy final classes through subclassing, and final methods cannot be overridden.



Normally, you might think the execution happens like this:
    Client

    Calls createUser()

    UserService

    Executes business logic


But with Spring AOP, it works like this:
        Client

        Proxy Object

        Acts as a middleman
            - Logging
            - Security checks
            - Transaction management

        Actual UserService

        Executes business logic


The client calls the proxy, and the proxy handles additional operations before forwarding the call to the actual object.

### Interview Questions

1. What is a proxy in Spring?
- Answer: It is an intermediary object wrapping or extending a target bean to add framework behavior.
2. Why does Spring use proxy objects?
- Answer: To add cross-cutting behavior such as transactions, caching, security, and logging.
3. What is a JDK dynamic proxy?
- Answer: A runtime proxy implementing interfaces through Java reflection APIs.
4. What is a CGLIB proxy?
- Answer: A subclass-based proxy that can wrap classes when interfaces are unavailable.
5. Which proxy type is used with interface-based Spring beans?
- Answer: JDK dynamic proxies are commonly used for interface-based proxies.
6. What are the limitations of CGLIB proxies?
- Answer: It cannot subclass final classes and cannot override final methods.
7. How can proxying cause self-invocation problems?
- Answer: Calling one bean method from another method inside the target bypasses the proxy, so proxy-added advice may not run.
8. Why is an annotation such as `@Transactional` often applied through a proxy?
- Answer: The proxy intercepts public calls and starts or joins transactions around the target method.
9. What is reflection in Java?
- Answer: It allows runtime inspection and invocation of classes, methods, fields, and constructors.
10. How does Spring decide when to proxy a bean?
- Answer: It uses bean interfaces, proxy settings, and matching AOP or framework annotations.


##### A Proxy is an object that acts as an intermediary between a client and the actual target object, allowing Spring to add additional behavior such as logging, security, and transaction management without changing the target object's business logic.

@Cacheable is an annotation in Spring Boot that helps us store the result of a method in a cache so that we don't need to execute the same method repeatedly.


Reflection is a feature in Java that allows a program to inspect and interact with its own classes, methods, fields, and constructors at runtime.

        ClassLoader mohanClass = mohan.getClass().getClassLoader();
        Class[] interfaces = mohan.getClass().getInterfaces();
        Person proxyMohan =(Person) Proxy.newProxyInstance(mohanClass,interfaces,new PersonInvocationHandler(mohan));
        proxyMohan.introduce(mohan.getName());




## Spring AOP (Aspect oriented programming)

Spring AOP (Aspect-Oriented Programming) lets developers add behavior to existing code without changing it directly, by defining cross-cutting concerns like logging, security, or transaction management as separate aspects. It works by intercepting method calls through proxies and applying the extra logic before, after, or around the original method. Spring uses AOP internally for features such as @Transactional, and developers can define their own aspects for reusable functionality.

### Interview Questions

1. What is Aspect-Oriented Programming?
- Answer: It separates cross-cutting concerns from core business logic using aspects and interception.
2. What is a cross-cutting concern?
- Answer: Behavior shared across multiple components, such as logging, security, caching, or transactions.
3. What is an aspect in Spring AOP?
- Answer: An aspect is a module that contains advice and pointcuts for cross-cutting behavior.
4. What is an advice, and what types are available?
- Answer: Advice is behavior executed at join points; common types are before, after, after-returning, after-throwing, and around.
5. What is a join point?
- Answer: A join point is a point during execution where advice may run, usually a method invocation.
6. What is a pointcut?
- Answer: A pointcut is an expression that selects join points.
7. What is the difference between execution and within pointcuts?
- Answer: `execution` matches method executions; `within` matches join points inside selected types.
8. How does Spring implement AOP?
- Answer: Spring generally uses proxies and runtime interception for supported join points.
9. What happens with `@Before`, `@After`, and `@Around` advice?
- Answer: Before runs prior to the method, after runs after completion, and around wraps execution and controls whether it proceeds.
10. What is the difference between Spring AOP and AspectJ?
- Answer: Spring AOP is proxy-based and method-focused; AspectJ is a full weaving framework supporting more join points.


### A Join Point is a point during program execution where an Aspect's advice can be applied.

### A Pointcut is an expression that selects which Join Points should execute your advice.

    Join Point	                            Pointcut
    A possible execution point              Selects execution points
    Represents a method execution in Spring AOP	Represents a matching expression
    Example: login()	                    Example: execution(* UserService.login(..))
    Where advice can execute	            Where advice should execute

- @PreAuthorize = Check permission before execution.
- @PostAuthorize = Check permission after execution.
- @EnableMethodSecurity = Enables method-level security.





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



### Interview Questions

1. What is Spring Security?
- Answer: It is a framework for authentication, authorization, CSRF protection, and common web security concerns.
2. What is the difference between authentication and authorization?
- Answer: Authentication verifies identity; authorization determines permitted actions or resources.
3. What is the `SecurityContext`?
- Answer: It holds the current thread's authentication and security state for the request.
4. How does `ThreadLocal` relate to Spring Security request processing?
- Answer: It can store request-specific security state so the current authentication is available during execution.
5. What is a security filter chain?
- Answer: It is an ordered series of filters that authenticate requests and apply security rules.
6. What is the deprecated `WebSecurityConfigurerAdapter` used for?
- Answer: It was a base class for overriding Spring Security HTTP and authentication configuration.
7. How do modern Spring Security applications configure security rules?
- Answer: They declare `SecurityFilterChain` and supporting beans with the component-based configuration style.
8. What is CSRF, and how does Spring Security help prevent it?
- Answer: CSRF tricks a browser into making an unauthorized state-changing request; Spring Security validates tokens for protected operations.
9. What is the difference between a role and an authority?
- Answer: Roles are coarse-grained authorities, commonly prefixed `ROLE_`; authorities are fine-grained permission strings.
10. How does Spring Security integrate authentication with authorization?
- Answer: Authentication creates an `Authentication` object, and authorization checks its granted authorities for the requested resource.

 @PreAuthorize is a Spring Security annotation used to check whether a user has permission to execute a method before that method runs.


######  Latency is the time delay between an action or request and the corresponding response

## Networking related concept 


1. Socket असल में क्या है?

सॉकेट कोई हार्डवेयर या तार नहीं है, बल्कि यह ऑपरेटिंग सिस्टम (OS) द्वारा दिया गया एक सॉफ्टवेयर इंटरफ़ेस (API/Endpoint) है। यह दो चीज़ों से मिलकर बनता है:


    Socket = IP Address + Port Number

    • IP Address: यह बताता है कि दुनिया में कौन सा कंप्यूटर है (जैसे आपकी बिल्डिंग का पता)।

    • Port Number: यह बताता है कि उस कंप्यूटर के अंदर कौन सा ऐप या प्रोग्राम डेटा माँग रहा है (जैसे बिल्डिंग का फ्लैट नंबर)।

    
जब आपका ब्राउज़र (Chrome) और YouTube का सर्वर आपस में बात करते हैं, तो असल में दोनों तरफ़ के OS में बने दो सॉकेट एक वर्चुअल पाइप (Pipe) से जुड़ जाते हैं—एक तरफ़ से डेटा डाला जाता है और दूसरी तरफ़ निकलता है।

### Interview Questions

1. What is a socket in Java networking?
- Answer: A socket is an endpoint for bidirectional communication identified by an IP address and port.
2. What is the difference between IP address and port number?
- Answer: The IP address identifies a host; the port identifies an application or service on that host.
3. What is the difference between TCP and UDP?
- Answer: TCP is connection-oriented and reliable; UDP is connectionless and lower-overlap but does not guarantee delivery.
4. What is the purpose of `ServerSocket` in Java?
- Answer: It listens for incoming TCP connections on a server port.
5. What is the purpose of `Socket` in Java?
- Answer: It represents one established TCP connection and provides input and output streams.
6. What is a client in network communication?
- Answer: A client initiates a connection or request to a server.
7. What is a server in network communication?
- Answer: A server listens for and responds to requests from clients.
8. What is a protocol?
- Answer: A protocol is an agreed set of rules for formatting and exchanging network messages.
9. What is blocking I/O?
- Answer: It is I/O that pauses the thread until the operation reads or writes enough data to complete.
10. What is the difference between blocking and non-blocking networking?
- Answer: Blocking APIs wait for I/O; non-blocking APIs return control and continue through events or readiness notifications.






    The CAP theorem (also called Brewer's theorem) states that a distributed data store can guarantee at most two of three properties—Consistency, Availability, and Partition Tolerance—at the same time. Because network failures happen in distributed systems, partition tolerance is practically required, forcing a trade-off between consistency and availability during a network split


### The Three Properties

    • Consistency (C): Every read receives the most recent write or an error. All nodes reflect the same data state at the same time.
    • Availability (A): Every request to a non-failing node receives a valid response, though it might not contain the latest write.
    • Partition Tolerance (P): The system keeps operating even when network breaks prevent some nodes from communicating with others.
