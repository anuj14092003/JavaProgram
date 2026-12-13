 *** A static method belongs to the class, whereas a non-static method belongs to an object.
--> Static methods can directly access static variables and static methods.
--> Non-static methods can directly access both static and non-static members.
--> A static method cannot directly access non-static members because non-static members belong to individual objects, and a static method does not have an implicit current object (this).
 
****The Java compiler provides a default constructor if the programmer does not declare any constructor in the class.

***A constructor can explicitly invoke either this() or super(), but not both as separate constructor invocations.

However, the this()-called constructor can invoke super() in its own constructor.

