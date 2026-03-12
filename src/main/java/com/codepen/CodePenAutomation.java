package com.codepen;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CodePenAutomation {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://codepen.io/rolandixor/pen/mdwZReq/");

        // Your original CSS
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
          from {
            top: 25%;
            transform: scaleX(0.795) scaleY(0.65);
          }
          to {
            top: 55%;
            transform: scale(1);
          }
        }
        @keyframes shadow {
          from {
            opacity: 0;
            transform: scale(0);
          }
          to {
            opacity: .5;
            transform: scale(1);
          }
        }
        """;

        // Wait a little for preview iframe to load
        Thread.sleep(3000);

        // Locate preview iframe
        WebElement iframe = driver.findElement(By.cssSelector("iframe[id*='result']"));

        // Switch to iframe
        driver.switchTo().frame(iframe);

        // Inject CSS into the iframe's head
        String script = """
        var style = document.createElement('style');
        style.type = 'text/css';
        style.appendChild(document.createTextNode(arguments[0]));
        document.head.appendChild(style);
        """;

        ((JavascriptExecutor) driver).executeScript(script, cssCode);

        // Verify the ball color
        WebElement ball = driver.findElement(By.cssSelector("div"));
        String color = ball.getCssValue("background-color");
        System.out.println("Ball color: " + color);
        System.out.println(color.contains("0, 0, 255") ? "Ball is BLUE ✅" : "Ball is NOT blue ❌");

       
    }
}
