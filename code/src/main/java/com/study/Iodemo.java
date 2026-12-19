package com.study;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Iodemo {
    public static void main(String[] args) throws IOException {
        File file = new File("hello.txt");
        FileUtils.writeStringToFile(file, "你好, Maven", StandardCharsets.UTF_8);
        String text = FileUtils.readFileToString(file, StandardCharsets.UTF_8);
        System.out.println(text);
    }
}
