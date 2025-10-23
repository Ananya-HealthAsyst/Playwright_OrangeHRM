package com.tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.pages.AdminPage;
import com.pages.LoginPage;
import com.pages.SearchPage;
import com.utlities.ReadConfig;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class TestClass {
	Playwright playwright;
    Browser browser;
    Page page;
    LoginPage loginPage;
    SearchPage searchPage;
    
  @Test
  public void loginTest() {
	  String baseURL=ReadConfig.readPropertyFileData("baseURL", "config");
	  String userName=ReadConfig.readPropertyFileData("username", "config");
	  String user=ReadConfig.readPropertyFileData("user", "config");
	  String passWord=ReadConfig.readPropertyFileData("password", "config");
	  String role = ReadConfig.readPropertyFileData("role", "config");
	  String status = ReadConfig.readPropertyFileData("status", "config");
	  String empName = ReadConfig.readPropertyFileData("employeename", "config");
	  loginPage.login(userName, passWord);
	  AdminPage adminPage=new AdminPage(page);
//	  adminPage.adminClick();
//	  adminPage.addClick();
	  adminPage.admin();
//	  page.waitForSelector("input[placeholder='Username']", new Page.WaitForSelectorOptions().setTimeout(20000));
	  adminPage.fillUserDetails(role, empName, user, status, passWord);
	  adminPage.adminClick();
	  SearchPage searchPage=new SearchPage(page);
//	  page.waitForSelector("input[placeholder='username']", new Page.WaitForSelectorOptions().setTimeout(20000));
	  searchPage.searchUser(user, role, empName, status);
	  
  }
  
  
  @BeforeMethod
  public void setup() {
      playwright = Playwright.create();
      browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
      page = browser.newPage();
      page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

      loginPage = new LoginPage(page); // Your Page Object
     
  }
  @AfterMethod
  public void afterMethod() {
  }

}
