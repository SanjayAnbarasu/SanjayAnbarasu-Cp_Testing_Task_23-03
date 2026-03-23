package PagesTask;

import org.testng.annotations.Test;

import BaseTask.launchWebsiteTask;
import TestTask.LoginPageTask;

public class RunLoginTask extends launchWebsiteTask{
  @Test
  public void run() throws InterruptedException {
	  LoginPageTask lt  = new  LoginPageTask (dr);
	  lt.firstname("sanjay");
	  lt.lastname("A");
	  lt.emailtask("sanjay@gmail.com");
	  lt.taskpassword("Dee123");
	  lt.clickbutton();
  }
}
