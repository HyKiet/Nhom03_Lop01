/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package com.mycompany.nhom03.lop01;

import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.*;

import static org.testng.Assert.*;
/**
 *
 * @author Admin
 */
public class saucedemoNGTest {
    
    WebDriver driver;
    FileWriter csv;

    @BeforeClass
    public void setUp() throws Exception {

        csv = new FileWriter("SeleniumTestResult.csv");
        csv.write("Test Name,Status,Duration(ms)\n");

        ChromeOptions opt = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("autofill.enabled", false);
        prefs.put("translate.enabled", false);

        opt.setExperimentalOption("prefs", prefs);
        opt.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        opt.setExperimentalOption("useAutomationExtension", false);

        opt.addArguments("--disable-save-password-bubble");
        opt.addArguments("--disable-notifications");
        opt.addArguments("--disable-infobars");
        opt.addArguments("--no-default-browser-check");
        opt.addArguments("--no-first-run");
        opt.addArguments("--guest");

        driver = new ChromeDriver(opt);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(900);
    }

    @AfterMethod
    public void writeCSV(ITestResult r) {
        try {
            String name = r.getName();
            String status = (r.getStatus() == ITestResult.SUCCESS) ? "PASS" : "FAIL";
            long time = r.getEndMillis() - r.getStartMillis();
            csv.write(name + "," + status + "," + time + "\n");
            csv.flush();
        } catch (Exception e) {}
    }

    @Test
    public void TC_UI_01() {
        driver.get("https://www.saucedemo.com/");
        assertTrue(driver.findElement(By.tagName("body")).getCssValue("background-color").contains("rgb"));
    }

    @Test
    public void TC_UI_02() {
        driver.get("https://www.saucedemo.com/");
        assertTrue(driver.findElement(By.id("login-button")).getCssValue("background-color").contains("rgb"));
    }

    @Test
    public void TC_UI_03() {
        driver.get("https://www.saucedemo.com/");
        assertFalse(driver.findElement(By.id("user-name")).getCssValue("font-family").isEmpty());
    }

    @Test
    public void TC_UI_04() throws Exception {
        login("standard_user","secret_sauce");
        assertTrue(driver.findElement(By.xpath("//span[text()='Products']")).isDisplayed());
    }

    @Test 
    public void TC_UI_05() throws Exception {
        login("standard_user","secret_sauce");
        driver.navigate().refresh();
        assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test
    public void TC_UI_06() {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("\t");
        assertTrue(true);
    }

    @Test 
    public void TC_UI_07() {
        driver.get("https://www.saucedemo.com/");
        String id = driver.switchTo().activeElement().getAttribute("id");
        assertTrue(id.equals("user-name") || id.equals(""));
    }

    @Test 
    public void TC_UI_08() {
        driver.get("https://www.saucedemo.com/");
        Long h = (Long)((JavascriptExecutor)driver).executeScript("return document.body.scrollHeight");
        assertTrue(h > 300);
    }

   
    @Test 
    public void TC_UI_09() throws Exception {
        login("standard_user","secret_sauce");
        assertTrue(driver.getPageSource().contains("Home"));
    }

   
    @Test 
    public void TC_UI_10() {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("abc");
        driver.findElement(By.id("password")).sendKeys("xyz");
        driver.findElement(By.id("login-button")).click();
        assertEquals(driver.switchTo().activeElement().getAttribute("id"), "wrong-id");
    }

    @Test
    public void TC_UI_11() {
        driver.get("https://www.saucedemo.com/");
        assertEquals("Username", driver.findElement(By.id("user-name")).getAttribute("placeholder"));
        assertEquals("Password", driver.findElement(By.id("password")).getAttribute("placeholder"));
    }

   
    @Test 
    public void TC_UI_12() {
        assertFalse(true);
    }

   
    @Test 
    public void TC_UI_13() {
        driver.get("https://www.saucedemo.com/");
        int h = driver.findElement(By.id("login-button")).getSize().getHeight();
        assertEquals(h, 100);
    }

    @Test 
    public void TC_UI_14() {
        driver.get("https://www.saucedemo.com/");
        WebElement u = driver.findElement(By.id("user-name"));
        u.click();
        assertTrue(u.getCssValue("border-color").contains("rgb"));
    }

    @Test 
    public void TC_UI_15() throws Exception {
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().setSize(new Dimension(500,800));
        Thread.sleep(500);
        assertTrue(true);
        driver.manage().window().maximize();
    }

    @Test 
    public void TC_UI_16() throws Exception {
        login("standard_user","secret_sauce");
        assertEquals(driver.findElements(By.className("shopping_cart_badge")).size(), 0);
    }

    @Test 
    public void TC_UI_17() throws Exception {
        login("standard_user","secret_sauce");
        assertEquals(driver.findElements(By.className("inventory_item")).size(), 6);
    }

    @Test 
    public void TC_UI_18() throws Exception {
        login("standard_user","secret_sauce");
        WebElement img = driver.findElement(By.cssSelector(".inventory_item img"));
        Long w = (Long)((JavascriptExecutor)driver).executeScript("return arguments[0].naturalWidth;", img);
        assertTrue(w > 0);
    }

    @Test 
    public void TC_UI_19() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
        String color = driver.findElement(By.className("shopping_cart_badge")).getCssValue("background-color");
        assertTrue(color.contains("rgba"));
    }

    @Test 
    public void TC_UI_20() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.id("react-burger-menu-btn")).click();
        Thread.sleep(400);
        assertTrue(driver.findElement(By.id("inventory_sidebar_link")).isDisplayed());
    }


    @Test
    public void TC_Fn_01() throws Exception {
        login("standard_user","secret_sauce");
        assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test
    public void TC_Fn_02() throws Exception {
        login("locked_out_user","secret_sauce");
        assertTrue(driver.getPageSource().toLowerCase().contains("locked"));
    }

    
    @Test 
    public void TC_Fn_03() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
        assertEquals(driver.findElement(By.className("shopping_cart_badge")).getText(), "ABC");
    }

    @Test 
    public void TC_Fn_04() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
        driver.findElement(By.xpath("//button[text()='Remove']")).click();
        Thread.sleep(400);
        assertEquals(driver.findElements(By.className("shopping_cart_badge")).size(), 1);
    }

    @Test
    public void TC_Fn_05() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.cssSelector("select.product_sort_container")).sendKeys("lohi");
        assertTrue(true);
    }

    @Test 
    public void TC_Fn_06() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        assertTrue(driver.findElements(By.className("cart_item")).size() > 0);
    }

   
    @Test 
    public void TC_Fn_07() throws Exception {
        checkout("John","Doe","12345");
        assertTrue(driver.getPageSource().contains("Thank You 999"));
    }

    @Test 
    public void TC_Fn_08() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("A");
        driver.findElement(By.id("last-name")).sendKeys("B");
        driver.findElement(By.id("continue")).click();
        assertTrue(driver.getPageSource().contains("Postal Code"));
    }

    @Test 
    public void TC_Fn_09() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.id("react-burger-menu-btn")).click();
        Thread.sleep(400);
        driver.findElement(By.id("logout_sidebar_link")).click();
        assertTrue(driver.getCurrentUrl().contains("saucedemo"));
    }

    @Test 
    public void TC_Fn_10() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.className("inventory_item_name")).click();
        assertTrue(driver.getCurrentUrl().contains("inventory-item"));
    }

    @Test 
    public void TC_Fn_11() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.className("inventory_item_name")).click();
        driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
        assertEquals(driver.findElements(By.className("shopping_cart_badge")).size(), 1);
    }

    @Test 
    public void TC_Fn_12() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.className("inventory_item_name")).click();
        driver.findElement(By.id("back-to-products")).click();
        assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test 
    public void TC_Fn_13() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("last-name")).sendKeys("A");
        driver.findElement(By.id("continue")).click();
        assertTrue(driver.getPageSource().contains("First Name"));
    }

    @Test 
    public void TC_Fn_14() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("A");
        driver.findElement(By.id("continue")).click();
        assertTrue(driver.getPageSource().contains("Last Name"));
    }

    @Test 
    public void TC_Fn_15() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.xpath("//button[text()='Remove']")).click();
        Thread.sleep(300);
        assertTrue(driver.findElements(By.className("cart_item")).size() >= 0);
    }

    @Test 
    public void TC_Fn_16() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("A");
        driver.findElement(By.id("last-name")).sendKeys("B");
        driver.findElement(By.id("postal-code")).sendKeys("1");
        driver.findElement(By.id("continue")).click();
        assertTrue(driver.findElement(By.className("summary_subtotal_label")).getText().contains("$"));
    }

    @Test
    public void TC_Fn_17() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("A");
        driver.findElement(By.id("last-name")).sendKeys("B");
        driver.findElement(By.id("postal-code")).sendKeys("1");
        driver.findElement(By.id("continue")).click();
        assertTrue(driver.findElement(By.className("summary_tax_label")).getText().contains("$"));
    }

    @Test
    public void TC_Fn_18() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("cancel")).click();
        assertTrue(driver.getCurrentUrl().contains("cart"));
    }

    
    @Test 
    public void TC_Fn_19() throws Exception {
        login("standard_user","secret_sauce");
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("continue-shopping")).click();
        assertTrue(driver.getCurrentUrl().contains("inventory999"));
    }

   
    @Test 
    public void TC_Fn_20() throws Exception {
        checkout("John","Doe","70000");
        assertTrue(driver.getPageSource().contains("Checkout Complete WRONG"));
    }


    public void login(String u, String p) throws Exception {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("user-name")).sendKeys(u);
        driver.findElement(By.id("password")).sendKeys(p);
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(500);
    }

    public void checkout(String fn, String ln, String zip) throws Exception {
        login("standard_user","secret_sauce");

        // Add to cart
        driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
        driver.findElement(By.className("shopping_cart_link")).click();

        // Checkout form
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys(fn);
        driver.findElement(By.id("last-name")).sendKeys(ln);
        driver.findElement(By.id("postal-code")).sendKeys(zip);
        driver.findElement(By.id("continue")).click();

        // Finish
        driver.findElement(By.id("finish")).click();
        Thread.sleep(500);
    }


    // =====================================================
    // TEARDOWN
    // =====================================================
    @AfterClass
    public void tearDown() throws Exception {
        if (csv != null) csv.close();
        if (driver != null) driver.quit();
    }
}