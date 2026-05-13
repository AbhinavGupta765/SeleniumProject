package testNgExample;

import org.testng.annotations.Test;

public class FirstEx {
@Test(priority=1)//priority control order of execution and if we dont define
//priority it will consider 0 as the priority no
//-ve value will execute first ,-2-1,0,1,2
	void openapp()
	{
		System.out.println("Open App");	
	}
@Test(priority=2)
	void login()
	{
		System.out.println("Login App");
	}
@Test(priority=3)
	void logout()
	{
		System.out.println("Logout App");
	}
}
