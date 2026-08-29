package com.example.java_tryouts.fileIO;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class TestingSyncMethods3 {

    private static byte[] generateData(String character, Integer sizeInMb) {
        /**
         * 1Kb = 1 * 1024 bytes
         * 1Mb = 1 * 1024 kilo bytes
         * 100Mb = 100 * 1024 * 1024
         */

        byte[] data = new byte[sizeInMb * 1024 * 1024];

        for (int i = 0; i < data.length; i++) {
            data[i] = character.getBytes(StandardCharsets.UTF_8)[0];
        }

        return data;
    }

    public static void withFileOutputStream() {
        try {
            System.out.println("Started writing data to file with FileOutputStream");
            FileOutputStream fileOutputStream = new FileOutputStream("./src/main/resources/withoutFsyncTest");
            int sizeInMb = 1000;
            int times = 10;
            long startTime = System.nanoTime();

            String[] chars = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};
            for (int i = 0; i < times; i++) {
                byte[] data = generateData(chars[i], sizeInMb);
                fileOutputStream.write(data);
            }
            long endTime = System.nanoTime();
            long timeInSeconds = (endTime - startTime) / 1_000_000;

            System.out.printf("Time taken to write %d MB data to file using FileOutputStream is %d milli seconds.\n", (sizeInMb * times), timeInSeconds);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void withFileChannel() {
        System.out.println("Started writing data to file with FileChannel");
        try {
            FileChannel fileChannel = FileChannel.open(Path.of("./src/main/resources/fSyncWithSyncTest"), StandardOpenOption.APPEND, StandardOpenOption.SYNC);
            int sizeInMb = 1000;
            int times = 10;
            long startTime = System.nanoTime();
            long offset = 0;
            String[] chars = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};

            for (int i = 0; i < times; i++) {
                ByteBuffer data = ByteBuffer.wrap(generateData(chars[i], sizeInMb));
                offset = offset + fileChannel.write(data, offset);
//                fileChannel.force(true);
            }
            long endTime = System.nanoTime();
            long timeInSeconds = (endTime - startTime) / 1_000_000;

            System.out.printf("Time taken to write %d MB data to file using fsync is %d milli seconds.\n", (sizeInMb * times), timeInSeconds);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
//        withFileOutputStream();
        withFileChannel();
    }
}
