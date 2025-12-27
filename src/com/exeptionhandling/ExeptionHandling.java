package com.exeptionhandling;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class ExeptionHandling {
	
	public static void main(String[] args) throws InterruptedException {
		
	
	System.setProperty("webdriver.edge.driver", "D:\\Automation\\ExceptionHandling\\Edge_Browser_JAR\\msedgedriver.exe");
	
	EdgeDriver driver = new EdgeDriver(); 
	
	driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	
	driver.findElement(By.xpath("/html/body/div[2]/div/div/ul/li[1]/button")).click();
    Alert alert = driver.switchTo().alert();
    Thread.sleep(3000);
    alert.accept();
    String result = driver.findElement(By.xpath("/html/body/div[2]/div/div/p[2]")).getText();
    System.out.println(result);
    Assert.assertEquals("You successfully clicked an alert",result);
    

	driver.findElement(By.xpath("/html/body/div[2]/div/div/ul/li[2]/button")).click();
    Alert alert2 = driver.switchTo().alert();
    Thread.sleep(3000);
    alert2.dismiss();
    String result2 = driver.findElement(By.xpath("/html/body/div[2]/div/div/p[2]")).getText();
    System.out.println(result2);
    Assert.assertEquals("You clicked: Cancel",result2); 
    

	driver.findElement(By.xpath("/html/body/div[2]/div/div/ul/li[2]/button")).click();
    Alert alert3 = driver.switchTo().alert();
    Thread.sleep(3000);
    alert3.accept();
    String result3 = driver.findElement(By.xpath("/html/body/div[2]/div/div/p[2]")).getText();
    System.out.println(result3);
    Assert.assertEquals("You clicked: Ok",result3);
    

	driver.findElement(By.xpath("/html/body/div[2]/div/div/ul/li[3]/button")).click();
	driver.switchTo().alert().sendKeys("hello My name is harhsit");
    Thread.sleep(3000);
    driver.switchTo().alert().accept();
    String result4 = driver.findElement(By.xpath("/html/body/div[2]/div/div/p[2]")).getText();
    System.out.println(result4);
    Assert.assertEquals("You entered: hello My name is harhsit",result4);
    
    driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
    String result5 = driver.findElement(By.xpath("/html/body/div[2]/div/div/p")).getText();
    System.out.println(result5);
     
    driver.quit();
    
    
    
    
}

	
}