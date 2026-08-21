package utilities;

import java.io.*;
import java.util.Properties;

public class fileUtil {


    private Properties properties=null;


    public fileUtil(String filepath){

        properties=new Properties();
        try {
            InputStream file = getClass().getClassLoader().getResourceAsStream(filepath);
            properties.load(file);
        }
        catch(Exception e)
        {
            e.printStackTrace();

        }
    }
    public String GetProperty(String Key)
    {
        return properties.get(Key).toString();
    }



}
