package com.dsgn;

class Parent1{
	public void greetUser() {
		System.out.println("parent");
	}
}
class Child1 extends Parent1
{
	public void sendMsg(String msg)
	{
		greetUser();
		System.out.println("calling parent method"+msg);
	}
	@Override
	public void greetUser() {
		System.out.println("override");
		sendMsg("Hi factory method");
	}
}
public class FactoryDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
