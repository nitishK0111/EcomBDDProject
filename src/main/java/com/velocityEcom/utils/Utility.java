package com.velocityEcom.utils;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class Utility {
    public static String readDataFromPropertiesFile(String key) throws IOException {
        FileInputStream myFile = new FileInputStream("C:\\Users\\yogendra\\IdeaProjects\\24thJanEcomBDD\\src\\main\\resources\\config.properties");
        Properties properties = new Properties();
        properties.load(myFile);
        System.out.println("reading data from properties file " + key);
        String value = properties.getProperty(key);
        return value;
    }

    public static String readDataFromExcel(int row, int cell) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\VCITY\\Java Class\\24th Jan 26\\test.xlsx");
        String value = WorkbookFactory.create(myFile).getSheet("Sheet6").getRow(row).getCell(cell).getStringCellValue();
        System.out.println("Reading data from excel sheet row " + row + " cell " + cell);
        return value;
    }

    public static void scrollIntoView(WebDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.scrollToElement(element).perform();
        System.out.println("scrolling into view");
    }
}
