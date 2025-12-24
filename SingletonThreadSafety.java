package com.dsgn;
class SingletonTest1{
	public static SingletonTest1 obj;
	
private SingletonTest1() {
	
}
public static synchronized SingletonTest1 getInstance() {
	if(obj==null)
	{
		synchronized (SingletonTest1.class) {
			
	}

}
	return obj;
}
public class SingletonThreadSafety {  
  public static void main(String[] args)
  {
	  
  }
}
}
