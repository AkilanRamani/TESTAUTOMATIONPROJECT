package tests;

import java.lang.reflect.Field;

public class ClassgetDeclaredFieldExample2 {
	
	private int intgr;  
    public String str;  
  
    public static void main(String... args) throws NoSuchFieldException {  
        Class<ClassgetDeclaredFieldExample2> cls = ClassgetDeclaredFieldExample2.class;  
        Field fld = cls.getDeclaredField("intgr");  
        System.out.println(fld);  
  
        fld = cls.getDeclaredField("str");  
        System.out.println(fld);  

}
}
