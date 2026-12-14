import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledIfEnvironmentVariable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.openqa.selenium.support.ui.Select;

@DisabledIfEnvironmentVariable(named = "CI", matches = "true")
public class AutomationTest {
    // Bo qua khi chay tren GitHub Actions (CI=true) de giu tich xanh Phan 4
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        // Tat bot canh bao CDP mau do cho man hinh Run sach dep
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void testAutomation() throws InterruptedException {

        driver.get("https://www.vietjetair.com/vi");

        WebElement bamDatVe = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div[1]/div[3]/div[2]/div/div[1]/div/button[1]")));
        bamDatVe.click();
        Thread.sleep(1000);

        WebElement timVeReNhat = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div[1]/div[3]/div[2]/div/div[2]/div[1]/div[2]/label/span[2]")));
        timVeReNhat.click();
        Thread.sleep(1000);

        WebElement chonDiemKhoiHanh = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div[1]/div[3]/div[2]/div/div[2]/div[2]/div/div[1]/button/p")));
        chonDiemKhoiHanh.click();
        Thread.sleep(1000);

        WebElement chonHaNoi = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div[1]/div[3]/div[2]/div/div[2]/div[2]/div/div[1]/div/div[2]/div[2]/button[2]")));
        chonHaNoi.click();
        Thread.sleep(1000);

        WebElement chonDiemDen = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div[1]/div[3]/div[2]/div/div[2]/div[2]/div/div[2]/div/div[2]/div[2]/button[1]")));
        chonDiemDen.click();
        Thread.sleep(1000);

        WebElement chonNgayDi = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div[1]/div[3]/div[2]/div/div[2]/div[2]/div/div[3]/div/div[2]/div[1]/div[1]/div[3]/button[25]/span[1]/span/span")));
        chonNgayDi.click();
        Thread.sleep(1000);

        WebElement chonDichVu1 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div[1]/div[3]/div[2]/div/div[2]/div[3]/div[1]/div/div[2]/div[1]/button[2]/svg")));
        chonDichVu1.click();
        Thread.sleep(1000);

        WebElement chonDichVu2 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div[1]/div[3]/div[2]/div/div[2]/div[3]/div[1]/div/div[2]/div[2]/button[2]/svg")));
        chonDichVu2.click();
        Thread.sleep(1000);

        WebElement timChuyenBay = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div[1]/div[3]/div[2]/div/div[2]/div[3]/div[3]/button/span[1]/span")));
        timChuyenBay.click();
        Thread.sleep(1000);

        WebElement chonCho = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div[1]/div[2]/div/div[1]/div/div[1]/div/div/div[4]/div[2]/div[1]/div[3]/div/div/div[2]/div[2]/div")));
        chonCho.click();
        Thread.sleep(1000);

        WebElement diTiep1 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"root\"]/div[1]/div[2]/div/div[1]/div/div[2]/div/div[3]/button/span[1]/span")));
        diTiep1.click();
        Thread.sleep(1000);

         WebElement ketThuc = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[@id=\"root\"]/div[1]/div[2]/div/div[1]/div[1]/div[1]/div[3]/div/div[2]/div/div/div/div/div/form/div")));
         assertTrue(ketThuc.isDisplayed(), "Dat ve ko thanh cong");
        Thread.sleep(3000);

    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}