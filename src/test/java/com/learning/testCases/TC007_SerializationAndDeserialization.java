package com.learning.testCases;

import java.io.*;

class Test implements Serializable
{
    int x=10;
    int y=20;
}

public class TC007_SerializationAndDeserialization
{
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Test test = new Test();

        //System.out.println(System.getProperty("user.dir"));
        //serialization
        FileOutputStream fos = new FileOutputStream("src/test/resources/test.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(test);

        //De-serialization
        FileInputStream fis = new FileInputStream("src/test/resources/test.txt");
        ObjectInputStream ois = new ObjectInputStream(fis);

        Test test1 = (Test) ois.readObject();
        System.out.println("x = "+ test1.x + "\ny = "+test1.y);


    }

}
