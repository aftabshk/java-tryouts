package com.example.java_tryouts.fileIO;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Fsync {

    public static void main1(String[] args) {
        Path path = Path.of("./src/main/resources/test2");

        try (FileChannel fileChannel = FileChannel.open(path, StandardOpenOption.WRITE)) {
            String data = new String("LLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLL");

            fileChannel.write(ByteBuffer.wrap(data.getBytes(StandardCharsets.UTF_8)), 45);

            /**
             * Forces any updates to this channel's file to be written to the storage device that contains it.
             */
            fileChannel.force(true);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        Path path = Path.of("./src/main/resources/test2");

        try (FileChannel fileChannel = FileChannel.open(path, StandardOpenOption.WRITE, StandardOpenOption.SYNC)) {
            String data = new String("LLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLL");

            fileChannel.write(ByteBuffer.wrap(data.getBytes(StandardCharsets.UTF_8)), 45);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
