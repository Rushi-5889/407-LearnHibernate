package com.tka.HibernateConfig;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateConfig {
	public static SessionFactory getSessionFactory() {
		Configuration con = new Configuration();
		con.configure("hibernate.cfg.xml");
		
		SessionFactory sf = con.buildSessionFactory();
		Session session = sf.openSession();
		
		
		return sf;
	}

}
