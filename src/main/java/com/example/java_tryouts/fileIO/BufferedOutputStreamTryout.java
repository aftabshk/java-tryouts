package com.example.java_tryouts.fileIO;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

public class BufferedOutputStreamTryout {

    public static void main(String[] args) throws IOException, InterruptedException {
        FileOutputStream fileOutputStream = new FileOutputStream("./src/main/resources/test2");

        byte[] bytes = new String("This is 15 bytes").getBytes(StandardCharsets.UTF_8);

        /** This would write to the file immediately. And it writes to the end of the file.
         */
        fileOutputStream.write(bytes);

        fileOutputStream.getFD().sync();

        System.out.println("Going to sleep");

        Thread.sleep(10000);

        fileOutputStream.write(bytes);
    }

    public static void main1(String[] args) throws IOException, InterruptedException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream("./src/main/resources/test2"));

        byte[] bytes = new String("This is 15 bytes").getBytes(StandardCharsets.UTF_8);

        /** This won't write to file until 8kb buffer is filled or a manual .flush() method is called.
         *  This writes to the end of the file.
         */
        bufferedOutputStream.write(bytes);
    }
}
