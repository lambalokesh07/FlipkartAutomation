package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.openqa.selenium.ElementClickInterceptedException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.NumberFormat;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public static void searchProduct(ChromeDriver driver,String text){
        WebElement searchButton = null;

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@placeholder,'Search')]")));
            searchBox.clear();
            searchBox.sendKeys(text);
            searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='kV1UjG']")));
            searchButton.click();
        } catch (ElementClickInterceptedException e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", searchButton);
        }
    }

    public static boolean countWashingMachine(ChromeDriver driver,By locator,double rating){
    int count = 0;
    Boolean Success;
    try{
        List<WebElement> productRating= driver.findElements(locator);
        for (WebElement starRating : productRating) {
            if(Double.parseDouble(starRating.getText())<=rating){
                count++;
            }
        }
        System.out.println("Count of washing machine less than or equal to rating 4 is:- "+count);
        Success=true;
    }catch(Exception e){
        System.out.println("enterText Exception: " + e.getMessage());
        e.printStackTrace();
        Success=false;
        }
    return Success;
    }

    public static boolean printTilteandDiscount(ChromeDriver driver, By locator, int discount) {
    boolean Success = false;

    try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        List<WebElement> discountList = driver.findElements(locator);
        System.out.println("Discount elements found: " + discountList.size());
        HashMap<String, String> iphoneTitleandDiscountMap = new HashMap<>();
        for (WebElement product : discountList) {
            String discountonProduct = product.getText().trim();
            int discountValue = Integer.parseInt(
                    discountonProduct.replaceAll("[^\\d]", "")
            );
            if (discountValue > discount) {
                String iphoneTitle = product.findElement(By.xpath("./ancestor::div[@class='ZFwe0M row']//div[@class='RG5Slk']")).getText();
                iphoneTitleandDiscountMap.put(discountonProduct, iphoneTitle);
            }
        }
        if (iphoneTitleandDiscountMap.isEmpty()) {
            System.out.println("No products found with discount > " + discount);
        } else {
            for (Map.Entry<String, String> entry : iphoneTitleandDiscountMap.entrySet()) {
                System.out.println(
                        "Iphone discount percentage :: " + entry.getKey()
                        + " and its title :: " + entry.getValue()
                );
            }
        }
        Success = true;
    } catch (Exception e) {
        e.printStackTrace();
        Success = false;
    }
    return Success;
    }

   public static boolean printTitleandImageURLofMug(ChromeDriver driver,By locator){
    boolean success;
    try{
    List<WebElement> userRevieWebElements = driver.findElements(locator);//40 mugs
    Set<Integer> userReviewSet = new HashSet<>();// storing unique numbers
    for (WebElement userReview : userRevieWebElements) {
        int reviewValue = Integer.parseInt(userReview.getText().replaceAll("[^\\d]", ""));
        userReviewSet.add(reviewValue);//stored all unique reviews 
    }
    List<Integer> userReviewCountList = new ArrayList<>(userReviewSet); // set to List
    Collections.sort(userReviewCountList,Collections.reverseOrder()); // decending sorting
    System.out.println(userReviewCountList);
    NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
    LinkedHashMap<String,String> productDetailsMap = new LinkedHashMap<>();
    for(int i=0;i<5;i++){
        String formatedReviewCount = "("+numberFormat.format(userReviewCountList.get(i))+")";
        String productTitle = driver.findElement(By.xpath("//span[contains(text(),'" + formatedReviewCount + "')]/../preceding-sibling::a[@class='pIpigb']")).getText();
        String productImgURL = driver.findElement(By.xpath("//span[contains(text(),'" + formatedReviewCount + "')]/../preceding-sibling::a[@class='GnxRXv']//img")).getAttribute("src");
        String highestReviewCountAndProductTitle =String.valueOf(i + 1) + " highest review count: " + formatedReviewCount + " " + productTitle;
        productDetailsMap.put(highestReviewCountAndProductTitle, productImgURL);
    }
    for (Map.Entry<String, String> productDetails : productDetailsMap.entrySet()) {
        System.out.println(productDetails.getKey() + " and Product image url: " + productDetails.getValue());
        }
    success = true;
    }catch(Exception e){
    System.out.println("Exception Occured!");
    e.printStackTrace();
    success = false;
    }
    return success;
}


   public static void clickOnElement(ChromeDriver driver,WebElement element){
        try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
        } catch (Exception e) {
            System.out.println("Performing JS Click");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }
    }



}
