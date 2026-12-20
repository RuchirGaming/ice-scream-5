package com.yodo1.sdk.kit.store;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.yodo1.sdk.base.android.Yodo1BaseUtils;
import com.yodo1.sdk.kit.YLog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class YFileUtils {
    public static final String YODO1FILE = ".yodo1";
    public static final String YODO1_DEBUG_FILE = ".yodo1ads";

    public interface YFileCallack {
        void error(String str);

        void finish();
    }

    private static void a(YFileCallack yFileCallack, String str) {
        if (yFileCallack != null) {
            if (TextUtils.isEmpty(str)) {
                yFileCallack.finish();
            } else {
                yFileCallack.error(str);
            }
        }
    }

    public static File getCacheDir(Context context) {
        return context.getCacheDir();
    }

    public static File getExternalCacheDir(Context context) {
        return context.getExternalCacheDir();
    }

    public static File getExternalFilesDir(Context context, String str) {
        return context.getExternalFilesDir(str);
    }

    public static File getFilesDir(Context context) {
        return context.getFilesDir();
    }

    @Deprecated
    public static long getFolderSize(File file) {
        try {
            long folderSize = 0;
            for (File file2 : file.listFiles()) {
                folderSize += file2.isDirectory() ? getFolderSize(file2) : file2.length();
            }
            YLog.d("yodo1 获取文件大小 ： " + folderSize);
            return folderSize / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static Uri getUriForFile(Context context, String str, File file) {
        return Yodo1BaseUtils.getUriForFile(context, str, file);
    }

    public static String readFile(Context context, File file, String str, YFileCallack yFileCallack) {
        StringBuilder sb;
        String message;
        String str2;
        String str3 = null;
        if (context == null) {
            str2 = "context is null value";
        } else if (file == null) {
            str2 = "path is null value";
        } else if (TextUtils.isEmpty(str)) {
            str2 = "fileName is empty value";
        } else if (file.isFile()) {
            str2 = "path should be a folder";
        } else {
            try {
                FileInputStream fileInputStream = new FileInputStream(new File(file, str));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        String string = byteArrayOutputStream.toString();
                        try {
                            fileInputStream.close();
                            byteArrayOutputStream.close();
                            a(yFileCallack, null);
                            return string;
                        } catch (FileNotFoundException e) {
                            e = e;
                            str3 = string;
                        } catch (IOException e2) {
                            e = e2;
                            str3 = string;
                            a(yFileCallack, e.getMessage());
                            sb = new StringBuilder();
                            sb.append(" readFile fail ：");
                            message = e.getMessage();
                            sb.append(message);
                            YLog.d(sb.toString());
                            return str3;
                        }
                    }
                    a(yFileCallack, e.getMessage());
                    sb = new StringBuilder();
                    sb.append(" readFile fail ：");
                    message = e.getMessage();
                    sb.append(message);
                    YLog.d(sb.toString());
                    return str3;
                }
            } catch (FileNotFoundException e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
            }
        }
        a(yFileCallack, str2);
        return null;
    }

    public static String readFileFromMemory(Context context, String str) {
        StringBuilder sb;
        String message;
        String string = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(getFilesDir(context), str));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    string = byteArrayOutputStream.toString();
                    fileInputStream.close();
                    byteArrayOutputStream.close();
                    return string;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (FileNotFoundException e) {
            sb = new StringBuilder();
            sb.append(" readFilesFromMemory fail ：");
            message = e.getMessage();
            sb.append(message);
            YLog.d(sb.toString());
            return string;
        } catch (IOException e2) {
            sb = new StringBuilder();
            sb.append(" readFilesFromMemory fail ：");
            message = e2.getMessage();
            sb.append(message);
            YLog.d(sb.toString());
            return string;
        }
    }

    public static String readFilesFromExternalStore(Context context, String str, String str2) {
        StringBuilder sb;
        String message;
        File externalFilesDir = getExternalFilesDir(context, str2);
        String string = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(externalFilesDir, str));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    string = byteArrayOutputStream.toString();
                    fileInputStream.close();
                    byteArrayOutputStream.close();
                    return string;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (FileNotFoundException e) {
            sb = new StringBuilder();
            sb.append(" readFilesFromExternalStore fail ：");
            message = e.getMessage();
            sb.append(message);
            YLog.d(sb.toString());
            return string;
        } catch (IOException e2) {
            sb = new StringBuilder();
            sb.append(" readFilesFromExternalStore fail ：");
            message = e2.getMessage();
            sb.append(message);
            YLog.d(sb.toString());
            return string;
        }
    }

    public static void writeFile(Context context, File file, String str, String str2, boolean z, YFileCallack yFileCallack) {
        StringBuilder sb;
        String message;
        String str3;
        if (context == null) {
            str3 = "context is null value";
        } else if (file == null) {
            str3 = "path is null value";
        } else if (TextUtils.isEmpty(str)) {
            str3 = "content is empty value";
        } else if (TextUtils.isEmpty(str2)) {
            str3 = "fileName is empty value";
        } else {
            if (!file.isFile()) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(file, str2), z);
                    fileOutputStream.write(str.getBytes());
                    fileOutputStream.close();
                    a(yFileCallack, null);
                    return;
                } catch (FileNotFoundException e) {
                    a(yFileCallack, e.getMessage());
                    sb = new StringBuilder();
                    sb.append(" writeFile fail ：");
                    message = e.getMessage();
                    sb.append(message);
                    YLog.d(sb.toString());
                    return;
                } catch (IOException e2) {
                    a(yFileCallack, e2.getMessage());
                    sb = new StringBuilder();
                    sb.append(" writeFile fail ：");
                    message = e2.getMessage();
                    sb.append(message);
                    YLog.d(sb.toString());
                    return;
                }
            }
            str3 = "path should be a folder";
        }
        a(yFileCallack, str3);
    }

    public static void writeFileToExternalStore(Context context, String str, String str2, boolean z, String str3) {
        StringBuilder sb;
        String message;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(getExternalFilesDir(context, str3), str2), z);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            sb = new StringBuilder();
            sb.append(" writeFilesToMemory fail ：");
            message = e.getMessage();
            sb.append(message);
            YLog.d(sb.toString());
        } catch (IOException e2) {
            sb = new StringBuilder();
            sb.append(" writeFilesToMemory fail ：");
            message = e2.getMessage();
            sb.append(message);
            YLog.d(sb.toString());
        }
    }

    public static void writeFileToMemory(Context context, String str, String str2, boolean z) {
        StringBuilder sb;
        String message;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(getFilesDir(context), str2), z);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            sb = new StringBuilder();
            sb.append(" writeFilesToMemory fail ：");
            message = e.getMessage();
            sb.append(message);
            YLog.d(sb.toString());
        } catch (IOException e2) {
            sb = new StringBuilder();
            sb.append(" writeFilesToMemory fail ：");
            message = e2.getMessage();
            sb.append(message);
            YLog.d(sb.toString());
        }
    }

    public void change(Context context, File file, String str, File file2, YFileCallack yFileCallack) {
        if (new File(file2, str).exists()) {
            a(yFileCallack, "fileName is exists in newFilePath");
        } else {
            writeFile(context, file2, readFile(context, file, str, null), str, false, yFileCallack);
        }
    }

    public boolean getExternalStorageState() {
        return Environment.getExternalStorageState().equals("mounted");
    }
}
