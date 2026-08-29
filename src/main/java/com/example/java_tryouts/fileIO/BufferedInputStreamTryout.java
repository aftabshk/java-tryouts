package com.example.java_tryouts.fileIO;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class BufferedInputStreamTryout {

    public static void main1(String[] args) throws IOException, InterruptedException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream("./src/main/resources/test1"));

        byte[] readBytes = new byte[100];

        bufferedInputStream.read(readBytes, 0, 4);

        System.out.println(new String(readBytes, StandardCharsets.UTF_8));

        /** If you change the file after it has slept, those changes won't reflect in your code because it has already,
         * cached 8 kb content. If you change the buffer size to 1
         * <new BufferedInputStream(new FileInputStream("./src/main/resources/test1"), 1)>, then you would see the
         * changes saved in the file being reflected in your application. Ok, this means that if I use BufferedInputStream
         * in my WAL application to read from the log, I would run into risk of getting stale data, because other thread might
         * update the file and the buffer would not be updated. Or maybe, I can use it. Because it's a append ony log.
         * There won't be modifications happening to the existing content, as long as I can read the updated content from
         * the file, I should be fine with buffering. And moreover to the segments which are not being actively written to
         * it could be a performance improvement if I am reading from the buffer. I would have to monitor the file contents
         * and update the buffer accordingly.
         */
        System.out.println("Sleeping....");

        Thread.sleep(10000);

        System.out.println("Reading after sleep");

        bufferedInputStream.read(readBytes, 4, 10);

        System.out.println(new String(readBytes, StandardCharsets.UTF_8));
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        FileInputStream fileInputStream = new FileInputStream("./src/main/resources/test1");

        byte[] readBytes = new byte[100];

        fileInputStream.read(readBytes, 0, 4);

        System.out.println(new String(readBytes, StandardCharsets.UTF_8));

        /** In this case the changes made in the file, if they are save would immediately reflect because there is no
         * buffer involved.
         */
        System.out.println("Sleeping....");

        Thread.sleep(10000);

        System.out.println("Reading after sleep");

        fileInputStream.read(readBytes, 4, 4);

        System.out.println(new String(readBytes, StandardCharsets.UTF_8));
    }
}
