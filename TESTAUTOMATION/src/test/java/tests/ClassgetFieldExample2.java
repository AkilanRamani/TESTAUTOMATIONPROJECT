package tests;

import java.lang.reflect.Field;

public class ClassgetFieldExample2 {

	public int num;  
	    public static void main(String... args) throws NoSuchFieldException {  
	    
	        Class<ClassgetFieldExample2> obj = ClassgetFieldExample2.class;  
	        Field fields = obj.getField("num");  // It Returns the class where this variable belongs To.
	        System.out.println(fields);  
	        Class<?> tp = fields.getType();  //gets the type   
	        System.out.println(tp); 
	        //a Class object identifying the declaredtype of the field represented by this object
    } 
		

}


