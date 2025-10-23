package com.pages;

import com.microsoft.playwright.Page;

public class SearchPage {
	private Page page;
	
	public SearchPage(Page page) {
		this.page=page;
	}
	
	 private final String usernameSearchInput = "//label[text()='Username']/../following-sibling::div//input";
	    private final String userRoleSearchDropdown = "//label[text()='User Role']/../following-sibling::div//div[contains(@class,'oxd-select-text')]";
	    private final String employeeNameSearchInput = "input[placeholder='Type for hints...']";
	    private final String statusSearchDropdown = "//label[text()='Status']/../following-sibling::div//div[contains(@class,'oxd-select-text')]";
	    private final String searchButton = "button:has-text('Search')";
	    
	    public void searchUser(String username, String userRole, String employeeName, String status) {
//	    	page.waitForSelector("text=Dashboard", new Page.WaitForSelectorOptions().setTimeout(20000));
	        page.waitForSelector(usernameSearchInput, new Page.WaitForSelectorOptions().setTimeout(20000));
	        page.fill(usernameSearchInput, username);

	        page.waitForSelector(userRoleSearchDropdown);
	        page.click(userRoleSearchDropdown);
	        page.getByText(userRole, new Page.GetByTextOptions().setExact(true)).click();

	        page.fill(employeeNameSearchInput, employeeName);
	        page.waitForTimeout(6000);

	        //Wait for autocomplete dropdown instead of fixed timeout
	        page.waitForSelector("div[role='listbox']");  // adjust this selector if needed
	        page.keyboard().press("ArrowDown");
	        page.keyboard().press("Enter");

//	        page.waitForSelector(statusSearchDropdown);
//	        page.click(statusSearchDropdown);
//	        page.getByText(status, new Page.GetByTextOptions().setExact(true)).click();
	        
	        page.click(statusSearchDropdown);
	        page.locator("div[role='listbox']").getByText(status).click();


	        page.waitForSelector(searchButton);
	        page.click(searchButton);
	        page.waitForTimeout(300000);
	    }

}
