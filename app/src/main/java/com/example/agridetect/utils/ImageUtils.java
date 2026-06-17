package com.example.agridetect.utils;

import android.content.Context;
import android.net.Uri;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class ImageUtils {

    // Camera ke liye temp file banana

    public static File createImageFile(Context context) throws IOException {

        String timestamp = String.valueOf(new SimpleDateFormat("yyMMdd_HHmmss", Locale.getDefault()));
        String fileName = "Plant_" + timestamp;
        File storageDir = context.getCacheDir();
        return File.createTempFile(fileName,".jpg",storageDir);

    }

    // Gallery URI ko File mein convert karna

    public static File getFileFromUri(Context context, Uri uri){
        try {
            File tempFile = File.createTempFile("plant_temp",".jpg",context.getCacheDir());

            InputStream is = context.getContentResolver().openInputStream(uri);

            FileOutputStream fos = new FileOutputStream(tempFile);

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = is.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }

            is.close();
            fos.close();

            return tempFile;
        }
        catch (IOException e){
            e.printStackTrace();
            return null;
        }
    }

}
