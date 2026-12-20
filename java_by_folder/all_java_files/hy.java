package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.android.exoplayer2.C;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hy {
    private static final FilenameFilter pi = new FilenameFilter() { // from class: com.my.target.hy.1
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith("mytrg_");
        }
    };
    private static final FilenameFilter pj = new FilenameFilter() { // from class: com.my.target.hy.2
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith(".mp4");
        }
    };
    private static volatile hy pk;
    private final File pl;

    private hy(File file) {
        this.pl = file;
    }

    public static hy Y(Context context) {
        hy hyVar = pk;
        if (hyVar == null) {
            synchronized (hy.class) {
                hyVar = pk;
                if (hyVar == null) {
                    File cacheDir = context.getCacheDir();
                    boolean zMkdir = true;
                    if (cacheDir != null && !cacheDir.exists()) {
                        zMkdir = cacheDir.mkdir();
                    }
                    if (!zMkdir) {
                        ae.c("DiskCache: unable to create cache dir");
                        return null;
                    }
                    File file = new File(cacheDir, "mytargetcache");
                    if (!file.exists()) {
                        zMkdir = file.mkdir();
                    }
                    if (!zMkdir) {
                        ae.c("DiskCache: unable to create cache dir");
                        return null;
                    }
                    if (file.isDirectory() && file.canWrite()) {
                        hy hyVar2 = new hy(file);
                        pk = hyVar2;
                        hyVar = hyVar2;
                    }
                }
            }
        }
        return hyVar;
    }

    private int a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 8192);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream, 8192);
        int i = 0;
        while (true) {
            try {
                int i2 = bufferedInputStream.read(bArr, 0, 8192);
                if (i2 == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, i2);
                i += i2;
            } catch (Throwable th) {
                try {
                    bufferedOutputStream.close();
                } catch (Throwable th2) {
                    ae.a(th2.getMessage());
                }
                try {
                    bufferedInputStream.close();
                    throw th;
                } catch (Throwable th3) {
                    ae.a(th3.getMessage());
                    throw th;
                }
            }
        }
        bufferedOutputStream.flush();
        try {
            bufferedOutputStream.close();
        } catch (Throwable th4) {
            ae.a(th4.getMessage());
        }
        try {
            bufferedInputStream.close();
        } catch (Throwable th5) {
            ae.a(th5.getMessage());
        }
        return i;
    }

    private synchronized String h(String str, String str2) {
        sync();
        File fileI = i(str, str2);
        if (fileI.exists()) {
            ae.a("DiskCache get path: " + fileI.getPath());
            try {
                return fileI.getAbsolutePath();
            } catch (Throwable th) {
                ae.c("DiskCache exception: " + th);
            }
        }
        return null;
    }

    private File i(String str, String str2) {
        return new File(this.pl.getAbsolutePath() + File.separator + ("mytrg_" + hz.ag(str) + str2));
    }

    public synchronized File a(int i, String str, boolean z) {
        OutputStreamWriter outputStreamWriter;
        sync();
        File fileI = i(Integer.toString(i), ".json");
        ae.a("DiskCache save text: " + fileI.getPath());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (fileI.exists() && z) {
            jCurrentTimeMillis = fileI.lastModified();
        }
        try {
            outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileI), Charset.forName(C.UTF8_NAME).newEncoder());
            try {
                outputStreamWriter.write(str);
                outputStreamWriter.close();
                if (!fileI.setLastModified(jCurrentTimeMillis)) {
                    ae.a("DiskCache: unable to set last modified to file " + fileI.getPath());
                }
                return fileI;
            } catch (Throwable th) {
                th = th;
                ae.c("DiskCache exception: " + th);
                if (outputStreamWriter != null) {
                    try {
                        outputStreamWriter.close();
                    } catch (Throwable unused) {
                    }
                }
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStreamWriter = null;
        }
    }

    public synchronized File a(InputStream inputStream, String str) {
        FileOutputStream fileOutputStream;
        sync();
        File fileI = i(str, ".img");
        ae.a("DiskCache save image: " + fileI.getPath());
        try {
            fileOutputStream = new FileOutputStream(fileI);
            try {
                a(inputStream, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Throwable th) {
                    ae.c("DiskCache exception: " + th);
                }
                return fileI;
            } catch (Throwable th2) {
                th = th2;
                try {
                    ae.c("DiskCache exception: " + th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            ae.c("DiskCache exception: " + th3);
                        }
                    }
                    return null;
                } catch (Throwable th4) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th5) {
                            ae.c("DiskCache exception: " + th5);
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
        }
    }

    public synchronized String a(int i, long j) {
        FileInputStream fileInputStream;
        String str;
        sync();
        File fileI = i(Integer.toString(i), ".json");
        if (fileI.exists()) {
            if (fileI.isFile() && fileI.lastModified() + j < System.currentTimeMillis()) {
                ae.a("DiskCache: remove expired file " + fileI.getPath());
                if (!fileI.delete()) {
                    ae.a("DiskCache: unable to delete file " + fileI.getAbsolutePath());
                }
                return null;
            }
            ae.a("DiskCache get text: " + fileI.getPath());
            try {
                fileInputStream = new FileInputStream(fileI);
                try {
                    StringBuilder sb = new StringBuilder();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, C.UTF8_NAME));
                    char[] cArr = new char[1024];
                    while (true) {
                        int i2 = bufferedReader.read(cArr);
                        if (i2 == -1) {
                            break;
                        }
                        sb.append(new String(cArr, 0, i2));
                    }
                    if (sb.length() != 0) {
                        String string = sb.toString();
                        try {
                            fileInputStream.close();
                        } catch (Throwable th) {
                            ae.c("DiskCache exception: " + th);
                        }
                        return string;
                    }
                    ae.a("DiskCache error: cache file is empty");
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        str = "DiskCache exception: " + th2;
                        ae.c(str);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        ae.c("DiskCache exception: " + th);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th4) {
                                str = "DiskCache exception: " + th4;
                                ae.c(str);
                            }
                        }
                        return null;
                    } catch (Throwable th5) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th6) {
                                ae.c("DiskCache exception: " + th6);
                            }
                        }
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                fileInputStream = null;
            }
            throw th;
        }
        return null;
    }

    public String ae(String str) {
        return h(str, ".mp4");
    }

    public String af(String str) {
        return h(str, ".img");
    }

    public synchronized File b(InputStream inputStream, String str) {
        FileOutputStream fileOutputStream;
        sync();
        File fileI = i(str, ".mp4");
        ae.a("DiskCache save video: " + fileI.getPath());
        try {
            fileOutputStream = new FileOutputStream(fileI);
            try {
                a(inputStream, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Throwable th) {
                    ae.c("DiskCache exception: " + th);
                }
                return fileI;
            } catch (Throwable th2) {
                th = th2;
                try {
                    ae.c("DiskCache exception: " + th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            ae.c("DiskCache exception: " + th3);
                        }
                    }
                    return null;
                } catch (Throwable th4) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th5) {
                            ae.c("DiskCache exception: " + th5);
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
        }
    }

    public synchronized Bitmap getBitmap(String str) {
        String str2;
        sync();
        File fileI = i(str, ".img");
        if (fileI.exists()) {
            ae.a("DiskCache get image: " + fileI.getPath());
            try {
                return BitmapFactory.decodeFile(fileI.getAbsolutePath());
            } catch (OutOfMemoryError e) {
                System.gc();
                ae.c("DiskCache OOME, trying once again");
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    return BitmapFactory.decodeFile(fileI.getAbsolutePath(), options);
                } catch (OutOfMemoryError unused) {
                    str2 = "DiskCache OOME, called twice: " + e;
                    ae.c(str2);
                    return null;
                }
            } catch (Throwable th) {
                str2 = "DiskCache exception: " + th;
                ae.c(str2);
                return null;
            }
        }
        return null;
    }

    public synchronized void sync() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (this.pl.lastModified() + 604800000 < jCurrentTimeMillis) {
                File[] fileArrListFiles = this.pl.listFiles(pi);
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (file.isFile() && file.lastModified() + 604800000 < jCurrentTimeMillis) {
                            ae.a("DiskCache: remove expired file " + file.getPath());
                            if (!file.delete()) {
                                ae.a("DiskCache: unable to delete file " + file.getAbsolutePath());
                            }
                        }
                    }
                }
                if (!this.pl.setLastModified(jCurrentTimeMillis)) {
                    ae.a("DiskCache: unable to set last modified to dir " + this.pl.getAbsolutePath());
                }
            }
            File[] fileArrListFiles2 = this.pl.listFiles(pj);
            if (fileArrListFiles2 != null && fileArrListFiles2.length > 10) {
                Arrays.sort(fileArrListFiles2, new Comparator<File>() { // from class: com.my.target.hy.3
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        return Long.valueOf(file3.lastModified()).compareTo(Long.valueOf(file2.lastModified()));
                    }
                });
                for (int length = fileArrListFiles2.length - 1; length >= 10; length--) {
                    String path = fileArrListFiles2[length].getPath();
                    ae.a("DiskCache: remove redundant video " + path);
                    if (!fileArrListFiles2[length].delete()) {
                        ae.a("DiskCache: unable to remove file " + path);
                    }
                }
            }
        } catch (Throwable th) {
            ae.c("DiskCache exception: " + th);
        }
    }
}
