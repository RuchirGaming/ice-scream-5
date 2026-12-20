package com.yodo1.sdk.kit;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.support.v4.media.session.PlaybackStateCompat;
import com.yodo1.sdk.base.android.Yodo1BaseUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class YFileUtils {
    public static final String YODO1FILE = ".yodo1";
    public static final String YODO1_DEBUG_FILE = ".yodo1ads";

    public static long getFolderSize(File file) {
        try {
            long folderSize = 0;
            for (File file2 : file.listFiles()) {
                folderSize += file2.isDirectory() ? getFolderSize(file2) : file2.length();
            }
            YLog.d("[YFileUtils] 获取文件大小 ： " + folderSize);
            return folderSize / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static Uri getUriForFile(Context context, String str, File file) {
        return Yodo1BaseUtils.getUriForFile(context, str, file);
    }

    public static String readFilesFromSDCard(String str) {
        String string;
        StringBuilder sb;
        String message;
        String string2 = null;
        if (Environment.getExternalStorageState().equals("mounted")) {
            try {
                FileInputStream fileInputStream = new FileInputStream(new File(Environment.getExternalStorageDirectory(), str));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        string2 = byteArrayOutputStream.toString();
                        fileInputStream.close();
                        byteArrayOutputStream.close();
                        return string2;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } catch (FileNotFoundException e) {
                sb = new StringBuilder();
                sb.append("[YFileUtils] readFilesFromSDCard fail FileNotFoundException ：");
                message = e.getMessage();
                sb.append(message);
                string = sb.toString();
                YLog.d(string);
                return string2;
            } catch (IOException e2) {
                sb = new StringBuilder();
                sb.append("[YFileUtils] readFilesFromSDCard fail IOException ：");
                message = e2.getMessage();
                sb.append(message);
                string = sb.toString();
                YLog.d(string);
                return string2;
            }
        } else {
            string = "[YFileUtils] readFilesFromSDCard fail ：no sdcard";
        }
        YLog.d(string);
        return string2;
    }

    public static void writeFilesToSDCard(String str, String str2) {
        String string;
        StringBuilder sb;
        String message;
        if (Environment.getExternalStorageState().equals("mounted")) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(Environment.getExternalStorageDirectory(), str2), true);
                fileOutputStream.write(str.getBytes());
                fileOutputStream.close();
                return;
            } catch (FileNotFoundException e) {
                sb = new StringBuilder();
                sb.append("[YFileUtils] writeFilesToSDCard fail FileNotFoundException ：");
                message = e.getMessage();
                sb.append(message);
                string = sb.toString();
                YLog.d(string);
            } catch (IOException e2) {
                sb = new StringBuilder();
                sb.append("[YFileUtils] writeFilesToSDCard fail IOException ：");
                message = e2.getMessage();
                sb.append(message);
                string = sb.toString();
                YLog.d(string);
            }
        }
        string = "[YFileUtils] writeFilesToSDCard fail ：no sdcard";
        YLog.d(string);
    }
}
