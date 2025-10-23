package com.pages;

import com.microsoft.playwright.Page;

public class AdminPage {
	
	private final Page page;
	
	public AdminPage(Page page) {
		this.page=page;
	}
	private final String adminButton = "span:has-text('Admin')";
	private final String addButton = "button:has-text('Add')";
	
	public void adminClick() {
		page.click(adminButton);
	}
	
	public void addClick() {
		page.click(addButton);
	}
	private final String userRoleDropdown = "(//div[@class='oxd-select-text-input'])[1]";
    private final String statusDropdown = "(//div[@class='oxd-select-text-input'])[2]";
    private final String employeeNameInput = "input[placeholder='Type for hints...']";
    private final String usernameInput = "(//input[@class='oxd-input oxd-input--active'])[2]";
    private final String passwordInput = "(//input[@type='password'])[1]";
    private final String confirmPasswordInput = "(//input[@type='password'])[2]";
    private final String saveButton = "button:has-text('Save')";
	
	public void admin() {
		page.waitForSelector("text=Dashboard", new Page.WaitForSelectorOptions().setTimeout(20000));
		adminClick();
		addClick();
	}
	public void fillUserDetails(String role, String employeeName, String username, String status, String password) {
        // Select User Role
        page.click(userRoleDropdown);
        page.getByText(role, new Page.GetByTextOptions().setExact(true)).click();

        // Fill Employee Name (Autocomplete)
        page.fill(employeeNameInput, employeeName);
        page.waitForTimeout(7000); // Wait for autocomplete dropdown
        page.keyboard().press("ArrowDown");
        page.keyboard().press("Enter");
        
     // Select Status
        page.click(statusDropdown);
        page.getByText(status, new Page.GetByTextOptions().setExact(true)).click();

        // Fill Username
        page.fill(usernameInput, username);

        

        // Fill Password and Confirm Password
        page.fill(passwordInput, password);
        page.fill(confirmPasswordInput, password);

        // Click Save
        page.click(saveButton);
    }
	
}
