import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SelIntroduction {

    public static void main(String[] args)
    {
        //System.setProperty("webdriver.gecko.driver", "C:/Users/madhu/OneDrive/Documents/gecko/geckodriver.exe");
        //WebDriver driver=new ChromeDriver();
        //WebDriver driver=new FirefoxDriver();
        WebDriver driver=new EdgeDriver();

        driver.get("https://automationexercise.com");
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
//        driver.close();
        driver.quit();
    }

}
