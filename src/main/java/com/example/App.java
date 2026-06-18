package com.example;

import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;
import com.google.common.collect.ImmutableList; 
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ImmutableList<String>list=ImmutableList.of("Apple","Litche","Banana");
        System.out.println(list);
        
        File src=new File("source.txt");
        File dest=new File("destination.txt");
        
        try{
        FileUtils.copyFile(src,dest);
        System.out.println("copied");
        }
        catch(IOException e)
        {
          System.out.println(e.getMessage());
        }
    }
}

