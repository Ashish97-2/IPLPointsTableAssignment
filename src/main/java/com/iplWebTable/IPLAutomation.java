package com.iplWebTable;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IPLAutomation {
	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.iplt20.com/points-table/men/2025");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		By tableLocator = By.xpath("//table[@class='ih-td-tab']");

		WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(tableLocator));

		By tbodyLocator = By.xpath("//tbody[@id='pointsdata']");
		WebElement tbody = table.findElement(tbodyLocator);

		By tableRowLocator = By.tagName("tr");
		List<WebElement> tableRowList = tbody.findElements(tableRowLocator);

		List<Team> teamList = new ArrayList<Team>();
		for (WebElement row : tableRowList) {
			By tableDataList = By.tagName("td");
			List<WebElement> tableData = row.findElements(tableDataList);

			double nrr = Double.parseDouble(tableData.get(7).getText());
			int points = Integer.parseInt(tableData.get(10).getText());
			Team team = new Team(tableData.get(0).getText(), tableData.get(2).getText(), nrr, points);
			teamList.add(team);
		}

		int maxPoints = teamList.stream().mapToInt(i -> i.getPoints()).max().orElse(0);

		teamList.stream().filter(i -> i.getPoints() == maxPoints).map(i -> i.getTeam())
				.forEach(i -> System.out.println(i));

		// Print max NRR of 2 teams
		Team maxTeam = teamList.stream().filter(i -> i.getPoints() == maxPoints)
				.max(Comparator.comparingDouble(i -> i.getNrr())).orElse(null);

		System.out.println(maxTeam);

	}
}
