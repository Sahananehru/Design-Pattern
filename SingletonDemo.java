package com.dsgn;
class SingletonTest{
	public static SingletonTest obj;
	
	private SingletonTest() {
		
	}
	public static synchronized SingletonTest getInstance() {
		if(obj==null)
		{
			obj=new SingletonTest();
		}
		return obj;
	}
}
public class SingletonDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
