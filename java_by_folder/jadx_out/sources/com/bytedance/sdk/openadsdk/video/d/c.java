package com.bytedance.sdk.openadsdk.video.d;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: VideoFilesUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c {
    private static void b(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            throw new IOException("File " + file + " is not directory!");
        }
        if (!file.mkdirs()) {
            throw new IOException(String.format("Directory %s can't be created", file.getAbsolutePath()));
        }
    }

    public static File a(Context context, String str) {
        File fileA = a(context);
        File file = new File(fileA, str);
        if (file.exists()) {
            return file;
        }
        return new File(fileA, str + ".download");
    }

    public static void a(Context context, int i) {
        if (i < 0) {
            return;
        }
        try {
            File[] fileArrListFiles = a(context).listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length <= i) {
                return;
            }
            List listAsList = Arrays.asList(fileArrListFiles);
            Collections.sort(listAsList, new Comparator<File>() { // from class: com.bytedance.sdk.openadsdk.video.d.c.1
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(File file, File file2) {
                    long jLastModified = file2.lastModified() - file.lastModified();
                    if (jLastModified == 0) {
                        return 0;
                    }
                    return jLastModified < 0 ? -1 : 1;
                }
            });
            while (i < listAsList.size()) {
                String name = ((File) listAsList.get(i)).getName();
                if (!com.bytedance.sdk.openadsdk.video.a.b.a.a.contains(name.replace(name, ".download"))) {
                    ((File) listAsList.get(i)).delete();
                }
                i++;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static File a(Context context) {
        File externalFilesDir = a.b() ? context.getExternalFilesDir(null) : context.getFilesDir();
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        File file = new File(externalFilesDir.getAbsolutePath() + File.separator + "ttvideo");
        try {
            b(file);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return file;
    }

    public static boolean a(File file) {
        return !file.getName().endsWith(".download");
    }

    public static void a(RandomAccessFile randomAccessFile, byte[] bArr, int i, int i2, String str) throws IOException {
        try {
            randomAccessFile.seek(i);
            randomAccessFile.write(bArr, 0, i2);
            a.b("VideoFilesUtils", "append:  pisition =", Integer.valueOf(i), "  length =", Integer.valueOf(i2), " completed length=", Integer.valueOf(i + i2), " ", " hash =", str);
        } catch (Throwable th) {
            th.printStackTrace();
            a.b("VideoFilesUtils", "append:  pisition =", Integer.valueOf(i), "  length =", Integer.valueOf(i2), " ", " hash =", str, th.getMessage());
        }
    }
}
