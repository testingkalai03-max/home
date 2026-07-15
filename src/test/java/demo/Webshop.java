package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webshop {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	/*WebElement source1 = driver.findElement(By.id("draggable"));
	WebElement target1 = driver.findElement(By.id("droppable"));
	Actions act = new Actions(driver);
	act.dragAndDrop(source1, target1).perform();
	
	String text = target1.getText();
	if (text.contains("Dropped")) {
		System.out.println("pass");
	}else {
		System.out.println("fail");
	}
	}
	driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("selenium");
	driver.findElement(By.xpath("//input[@class='wikipedia-search-button']")).click();
	Thread.sleep(3000);
	List<WebElement> results = driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']//a"));
	int count = results.size();
	System.out.println("Total results"   +count);
	if(count<3) {
		System.out.println("Less than 3 results");
	}else {
		String parent = driver.getWindowHandle();

	for(int i=0;i<3;i++) {
		results.get(i).click();
		
	


		// Get all windows
		Set<String> windows = driver.getWindowHandles();

		for (String win : windows) {

		    if (!win.equals(parent)) {

		        driver.switchTo().window(win); // switch to child

		        System.out.println(driver.getTitle());

		        driver.close(); // close child

		        driver.switchTo().window(parent); // back to parent
		    }
		}

	}
	
	}*/
	driver.findElement(By.id("alertBtn")).click();
	Thread.sleep(2000);
	driver.switchTo().alert().accept();
	
	}}
	


