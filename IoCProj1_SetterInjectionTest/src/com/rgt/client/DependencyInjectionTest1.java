package com.rgt.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.rgt.sbeans.WishMessageGenerator;

public class DependencyInjectionTest1 {

	public static void main(String[] args) {
		// Load Spring container from classpath
		
		/*
		 * FileSystemXmlApplicationContext ctx = new
		 * FileSystemXmlApplicationContext("src/com/rgt/cfgs/applicationContext.xml");
		 */
		
		/*
		 * // For Annotation-driven configuration, we must create another java File //
		 * namedFile AppConfig.java & pass it in the constructor as given below: //
		 * AnnotationConfigApplicationContext ctx = new
		 * AnnotationConfigApplicationContext("applicationContext.xml"); 
		 */
		
		// In your main method
		  ApplicationContext ctx = new ClassPathXmlApplicationContext("src/com/rgt/cfgs/applicationContext.xml");
		  WishMessageGenerator generator = ctx.getBean("wmg", WishMessageGenerator.class);
		  
		// Get the bean by ID
		/*
		 * WishMessageGenerator generator = ctx.getBean(WishMessageGenerator.class);
		 */
		  
		// Call business method
		String result = generator.generateWishMessage("MDB_RGT_RRT");
		System.out.println("Result :: " + result);

		// Close the context
		((AbstractApplicationContext) ctx).close();
	}
}
