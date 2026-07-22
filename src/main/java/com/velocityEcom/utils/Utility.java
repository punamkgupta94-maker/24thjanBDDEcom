package com.velocityEcom.utils;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Utility {

    public static String readDataFromPropertiesFiles(String key) throws IOException {
        FileInputStream myFile = new FileInputStream("C:\\Users\\Punam Sandeep\\IdeaProjects\\24thJanBDDProject\\src\\main\\resources\\config.properties");
        Properties properties = new Properties();
        properties.load(myFile);
        System.out.println("read data from properties file"+key);
        String value = properties.getProperty(key);
        return value;
    }

    public static String readDataFromExcel(int row, int cell) throws IOException {
        FileInputStream myfile1 = new FileInputStream("D:\\VCITY\\Java Class\\24th Jan 26\\test.xlsx");
        String value1 = WorkbookFactory.create(myfile1).getSheet("Sheet 6").getRow(row).getCell(cell).getStringCellValue();
        System.out.println("read data from excel sheet"+row+"cell"+cell);
        return value1;
    }

    public static void scrollIntoView(WebDriver driver, WebElement element){
        Actions actions = new Actions(driver);
        actions.scrollToElement(element).perform();
        System.out.println("scrolling into view");
    }
}
