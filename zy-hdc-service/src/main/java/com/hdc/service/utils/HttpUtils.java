package com.hdc.service.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import sun.net.www.http.HttpClient;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/3/24 15:29
 */
@Slf4j
@Component
public class HttpUtils {
    public String post(){
        return null;
    }
    public void send(String method, String url, byte[] fileContent){
        URL urls = null;
        try {
            urls = new URL(url);
        } catch (Exception e) {
            e.printStackTrace();
        }
        HttpURLConnection httpURLConnection = null;

        OutputStream outputStream = null;
        try {

            httpURLConnection = (HttpURLConnection) urls.openConnection();

            httpURLConnection.setRequestProperty("Content-Type","multipart/form-data");

            httpURLConnection.setRequestMethod("PUT");

            httpURLConnection.setDoInput(true);

            httpURLConnection.setDoOutput(true);

            outputStream = httpURLConnection.getOutputStream();

            outputStream.write(fileContent,0,fileContent.length);

            outputStream.flush();

            outputStream.close();

            httpURLConnection.connect();

            httpURLConnection.getResponseCode();

        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }
    public String put(String uploadPath, String fileName, byte[] fileContent){
        send("PUT",uploadPath+fileName,fileContent);
        return fileName;
    }
    public Integer getStatusCode(String fileUrl) {
        Integer responseCode = null;
        try {
            URL url = new URL(fileUrl);
            HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
            httpURLConnection.connect();
            responseCode = httpURLConnection.getResponseCode();
        } catch (IOException e) {
            e.getMessage();
            return -1;
        }
        return responseCode;
    }

}
