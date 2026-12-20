package com.fyber.inneractive.sdk.h;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.exoplayer2.C;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class q<ResultData> {
    final Context a;
    com.fyber.inneractive.sdk.a.a<ResultData> b;
    SharedPreferences c;
    String d;

    public static class a extends Exception {
    }

    public q(Context context, com.fyber.inneractive.sdk.a.a<ResultData> aVar) {
        this.a = context;
        this.b = aVar;
    }

    public final com.fyber.inneractive.sdk.a.e<ResultData> a() throws Throwable {
        try {
            if (!this.b.d()) {
                return com.fyber.inneractive.sdk.a.e.a(new a());
            }
            ResultData resultdataA = this.b.a(a(this.b.b()));
            if (this.c == null) {
                this.c = this.a.getSharedPreferences("IAConfigurationPreferences", 0);
            }
            String string = this.c.getString(this.b.a(), null);
            this.d = string;
            return new com.fyber.inneractive.sdk.a.e<>(resultdataA, string);
        } catch (Exception e) {
            if (this.c == null) {
                this.c = this.a.getSharedPreferences("IAConfigurationPreferences", 0);
            }
            this.c.edit().remove(this.b.a()).apply();
            return com.fyber.inneractive.sdk.a.e.a(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    final boolean a(String str, String str2) {
        boolean z;
        int i = 1;
        i = 1;
        i = 1;
        i = 1;
        IAlog.b("caching file %s", str);
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                fileOutputStreamOpenFileOutput = this.a.openFileOutput(str, 0);
                fileOutputStreamOpenFileOutput.write(str2.getBytes());
                try {
                    IAlog.b("File cached successfully", new Object[0]);
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (Exception e) {
                            IAlog.d("Failed closing cache file: %s", e.getMessage());
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                    IAlog.d("Failed caching file: %s", e.getMessage());
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (Exception e3) {
                            IAlog.d("Failed closing cache file: %s", e3.getMessage());
                        }
                    }
                    i = z;
                }
            } catch (Exception e4) {
                e = e4;
                z = false;
            }
            return i;
        } catch (Throwable th) {
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception e5) {
                    Object[] objArr = new Object[i];
                    objArr[0] = e5.getMessage();
                    IAlog.d("Failed closing cache file: %s", objArr);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private String a(String str) throws Throwable {
        FileInputStream fileInputStreamOpenFileInput;
        IAlog.b("reading local file: %s", str);
        AssetFileDescriptor.AutoCloseInputStream autoCloseInputStream = 0;
        str = null;
        str = null;
        String str2 = null;
        try {
            try {
                fileInputStreamOpenFileInput = this.a.openFileInput(str);
                try {
                    byte[] bArr = new byte[fileInputStreamOpenFileInput.available()];
                    fileInputStreamOpenFileInput.read(bArr);
                    String str3 = new String(bArr, C.UTF8_NAME);
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (Exception e) {
                            IAlog.d("Failed closing local file: %s", e.getMessage());
                        }
                    }
                    str2 = str3;
                } catch (Exception e2) {
                    e = e2;
                    if (e instanceof FileNotFoundException) {
                        throw new FileNotFoundException();
                    }
                    IAlog.b("Failed reading local file: %s", e.getMessage());
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (Exception e3) {
                            IAlog.d("Failed closing local file: %s", e3.getMessage());
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                autoCloseInputStream = "reading local file: %s";
                if (autoCloseInputStream != 0) {
                    try {
                        autoCloseInputStream.close();
                    } catch (Exception e4) {
                        IAlog.d("Failed closing local file: %s", e4.getMessage());
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th2) {
            th = th2;
            if (autoCloseInputStream != 0) {
                autoCloseInputStream.close();
            }
            throw th;
        }
        IAlog.b("local file %s read successfully", str);
        return str2;
    }
}
