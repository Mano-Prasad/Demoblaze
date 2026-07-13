package com.utility;

import com.base.BaseClass;
import org.junit.Assert;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileReaderManager extends BaseClass {

    private static File file;
    private static FileInputStream fileInputStream;
    private static Properties properties;

    public FileReaderManager() {
        file = new File(".\\src\\main\\resources\\Config.properties");
        try {
            fileInputStream = new FileInputStream(file);
            properties = new Properties();
            properties.load(fileInputStream);
        } catch (FileNotFoundException e) {
            Assert.fail("ERROR : OCCURED DURING FILE READING" + e.getMessage());
        } catch (IOException e) {
            Assert.fail("ERROR : OCCURED DURING FILE LOAD" + e.getMessage());
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURED DURING SETUP PROPERTY" + e.getMessage());


        }
    }

    public String getConfigProperty(String key) {
    //    FileReaderManager.setUpProperty();
        String value =properties.getProperty(key);
        return value;
    }

}

