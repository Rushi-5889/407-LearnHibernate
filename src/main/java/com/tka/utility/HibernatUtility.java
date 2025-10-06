package com.tka.utility;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;



public class HibernatUtility {
	
	public static SessionFactory factory;
	
	static {
		try {
			factory= new Configuration().configure().buildSessionFactory();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
public static SessionFactory getSessionFactory() {
	return factory;
	
}
}
