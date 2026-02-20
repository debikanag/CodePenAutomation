package com.codepen;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CodePenAutomation {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions = new ChromeOptions();

		String cssCode = """
								div {
				 background-color: blue;
				 border-radius: 100%;
				 height: 50px;
				 left: calc(50% - 50px);
				 position: absolute;
				 right: calc(50% - 50px);
				 width: 50px;
				 animation: bounce 1s ease-in-out infinite;
				 animation-fill-mode: both;
				 animation-direction: alternate;
				}
				span {
				 border-radius: 100%;
				 bottom: 32.5%;
				 left: calc(50% - 50px);
				 right: calc(50% - 50px);
				 position: absolute;
				 content: '';
				 background-color: black;
				 filter: blur(3px);
				 width: 50px;
				 height: 5px;
				 animation: shadow 1s ease-in-out infinite;
				 animation-fill-mode: both;
				 animation-direction: alternate;
				 z-index: -1;
				}
				@keyframes bounce {
				  rom {
				 top: 25%;
				 transform: scaleX(79.5%) scaleY(65%);
				 }
				 to {
				 top: 55%;
				 transform: scale(100%);
				 }
				}
				@keyframes shadow {
				 from {
				 opacity: 0;
				 transform: scale(0);
				 }
				 to {
				 opacity: .5;
				 transform: scale(100%);
				 }
				}

								""";

		chromeOptions.addArguments("--start-maximized");

		WebDriver wd = new ChromeDriver(chromeOptions);
		wd.get("https://codepen.io/rolandixor/pen/mdwZReq/");

		By codeMirrorLocator = By.cssSelector("div.CodeMirror");
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(20));
		List<WebElement> codeMirrorList = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(codeMirrorLocator));
		System.out.println(codeMirrorList.size());

		WebElement cssCodeMirror = codeMirrorList.get(1);// CSS Selection

		// Target the visible CodeMirror lines area, NOT the hidden textarea
		WebElement cmContent = cssCodeMirror.findElement(By.cssSelector("div.CodeMirror-code"));

		Actions actions = new Actions(wd);

		// Step 1: Click the visible editor area to focus it
		actions.click(cmContent).perform();

		Thread.sleep(500);

		// Step 2: Select all existing content using CTRL+A
		actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.DELETE).perform();

		Thread.sleep(300);

		// Step 3: Type new content — this replaces the selection
		actions.sendKeys(cssCode).perform();

		System.out.println("CSS code successfully entered!");

	}

}
