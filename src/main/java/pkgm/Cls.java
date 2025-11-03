package pkgm;

import java.util.Properties;

public class Cls  {

	static Properties pro;
	public static void main(String[] args) {
		System.out.println("hello ow are you");
		Pkgcls p=new Pkgcls();
		pro=p.praperties();
		System.out.println("url is "+ pro.getProperty("url"));
		System.out.println("pwd is "+pro.getProperty("pwd"));
	}
	

}
