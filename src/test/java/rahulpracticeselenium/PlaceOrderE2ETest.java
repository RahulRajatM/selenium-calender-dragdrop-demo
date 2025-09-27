package rahulpracticeselenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PlaceOrderE2ETest {

	//UserName- 123iamrajat@gmail.com, Password= P1ssword

	@Test
	public void placeOrder() {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/client");

		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.id("userEmail")).sendKeys("123iamrajat@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("P1ssword");
		driver.findElement(By.id("login")).click();
		
	   //driver.findElement(By.cssSelector("[class='card-body'] h5 b")).click(); --All products name not a hyperlink
		
		// Click Add to Cart button
		List<WebElement> allProducts = driver.findElements(By.cssSelector("[class='card-body']"));
//		WebElement prod = allProducts.stream()
//			.filter(product -> product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3"))
//			.findFirst()
//			.orElse(null);
		allProducts.stream()
			.filter(product -> product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3"))
			.findFirst()
			.ifPresent(product -> product.findElement(By.cssSelector(".card-body button:last-of-type")).click());

		// Wait for and verify the success message
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement toastMsg = wait.until(
			ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[aria-label='Product Added To Cart']"))
		);
		String successText = toastMsg.getText();
		System.out.println("Success Message: " + successText);
		Assert.assertTrue(successText.contains("Product Added To Cart"), "Success message not found!");

		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
		
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase("ZARA COAT 3"));
		Assert.assertTrue(match, "Product not found in cart!");
		
		driver.findElement(By.cssSelector("[class='totalRow'] button")).click();
		
		driver.findElement(By.cssSelector("[placeholder='Select Country']")).sendKeys("ind");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	//	driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click();
		
		List<WebElement> searchResults= driver.findElements(By.cssSelector("span[class='ng-star-inserted']"));
		
		for(WebElement srch:searchResults) {
			System.out.println(srch.getText());	
		}
		
         searchResults.stream().filter(srch->srch.getText().equalsIgnoreCase("India")).findFirst().ifPresent(srch->srch.click());	
		
		
		System.out.println("Place Order E2E Test:: PASSED");
		// Optionally, close the browser
//		driver.quit();
	}
}