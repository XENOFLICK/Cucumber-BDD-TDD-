package test2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class step {
	
	WebDriver driver;

@Given("open browser")
public void method1() {
	
	driver= new ChromeDriver();
	
}

@And("Go to url")
public void method2() {
	
	driver.get("https://automationexercise.com/");
	

}

@Then("Click on login")
public void method3() {
	
	driver.findElement(By.linkText("Signup / Login")).click();
	
}

@When("user enter data in loginmail and password")
public void method4() {
	
	driver.findElement(By.xpath("//input[@data-qa= 'login-email']")).sendKeys("ad@abc.com");
	
	driver.findElement(By.xpath("//input[@data-qa= 'login-password']")).sendKeys("123");
}

@And("click on login button")
public void method5() {
	
	driver.findElement(By.xpath("//button[@data-qa= 'login-button']")).click();
	
}

@Then("user should redirect on Home")
public void method6() {
	
	System.out.println("In Home");
}

}
