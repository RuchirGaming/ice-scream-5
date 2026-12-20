package com.fyber.inneractive.sdk.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class o extends AsyncTask<Void, Void, Bitmap> {
    Context a;
    a b;
    String c;
    String d;
    int e;
    private com.fyber.inneractive.sdk.player.a.a f;

    public interface a {
        void a();

        void a(Bitmap bitmap);
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ Bitmap doInBackground(Void[] voidArr) {
        return b();
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        a aVar = this.b;
        if (aVar != null) {
            if (bitmap2 != null) {
                aVar.a(bitmap2);
            } else {
                aVar.a();
            }
            this.b = null;
        }
    }

    private o(Context context, a aVar, String str) {
        this.f = null;
        this.a = context;
        this.b = aVar;
        this.c = str;
        this.d = null;
        this.e = 81920;
    }

    public o(Context context, a aVar, String str, byte b) {
        this(context, aVar, str);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x006b A[Catch: IOException -> 0x0070, TRY_LEAVE, TryCatch #7 {IOException -> 0x0070, blocks: (B:21:0x0063, B:22:0x0066, B:24:0x006b), top: B:123:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8 A[Catch: IOException -> 0x00c1, TryCatch #19 {IOException -> 0x00c1, blocks: (B:58:0x00b3, B:60:0x00b8, B:62:0x00bd), top: B:135:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00bd A[Catch: IOException -> 0x00c1, TRY_LEAVE, TryCatch #19 {IOException -> 0x00c1, blocks: (B:58:0x00b3, B:60:0x00b8, B:62:0x00bd), top: B:135:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1 A[Catch: IOException -> 0x00ea, TryCatch #11 {IOException -> 0x00ea, blocks: (B:72:0x00dc, B:74:0x00e1, B:76:0x00e6), top: B:128:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6 A[Catch: IOException -> 0x00ea, TRY_LEAVE, TryCatch #11 {IOException -> 0x00ea, blocks: (B:72:0x00dc, B:74:0x00e1, B:76:0x00e6), top: B:128:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7 A[Catch: IOException -> 0x0100, TryCatch #21 {IOException -> 0x0100, blocks: (B:83:0x00f2, B:85:0x00f7, B:87:0x00fc), top: B:137:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc A[Catch: IOException -> 0x0100, TRY_LEAVE, TryCatch #21 {IOException -> 0x0100, blocks: (B:83:0x00f2, B:85:0x00f7, B:87:0x00fc), top: B:137:0x00f2 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    private Bitmap b() throws Throwable {
        File fileA;
        FileOutputStream fileOutputStream;
        ?? r8;
        ?? r7;
        ?? inputStream;
        String str;
        com.fyber.inneractive.sdk.player.a.a aVar = this.f;
        Bitmap frameAtTime = null;
         = 0;
        ?? r4 = 0;
        frameAtTime = null;
        if (aVar == null) {
            byte[] bArr = new byte[8192];
            try {
                try {
                    File filesDir = this.a.getFilesDir();
                    if (TextUtils.isEmpty(this.d)) {
                        str = UUID.randomUUID().toString() + ".mp4";
                    } else {
                        str = this.d;
                    }
                    fileA = new File(filesDir, str);
                    try {
                        fileOutputStream = new FileOutputStream(fileA);
                        try {
                            r7 = (HttpURLConnection) new URL(this.c).openConnection();
                            try {
                                inputStream = r7.getInputStream();
                                int i = 0;
                                while (i < this.e - 8192) {
                                    try {
                                        int i2 = inputStream.read(bArr, 0, 8192);
                                        if (i2 >= 0) {
                                            fileOutputStream.write(bArr, 0, i2);
                                            i += i2;
                                        }
                                    } catch (MalformedURLException e) {
                                        e = e;
                                        IAlog.b("Failed getting frame from video file%s", q.a(e));
                                        fileA.delete();
                                        if (r7 != 0) {
                                            try {
                                                r7.disconnect();
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.close();
                                                }
                                                if (inputStream != 0) {
                                                    inputStream.close();
                                                }
                                            } catch (IOException unused) {
                                                fileA.delete();
                                                return null;
                                            }
                                        } else {
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                            if (inputStream != 0) {
                                                inputStream.close();
                                            }
                                        }
                                        return null;
                                    } catch (IOException e2) {
                                        e = e2;
                                        IAlog.b("Failed getting frame from video file%s", q.a(e));
                                        fileA.delete();
                                        if (r7 != 0) {
                                            try {
                                                r7.disconnect();
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.close();
                                                }
                                                if (inputStream != 0) {
                                                    inputStream.close();
                                                }
                                            } catch (IOException unused2) {
                                                fileA.delete();
                                                return null;
                                            }
                                        } else {
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                            if (inputStream != 0) {
                                                inputStream.close();
                                            }
                                        }
                                        return null;
                                    }
                                }
                                if (r7 != 0) {
                                    try {
                                        r7.disconnect();
                                        fileOutputStream.close();
                                        if (inputStream != 0) {
                                            inputStream.close();
                                        }
                                    } catch (IOException unused3) {
                                        fileA.delete();
                                    }
                                } else {
                                    fileOutputStream.close();
                                    if (inputStream != 0) {
                                        inputStream.close();
                                    }
                                }
                            } catch (MalformedURLException e3) {
                                e = e3;
                                inputStream = 0;
                            } catch (IOException e4) {
                                e = e4;
                                inputStream = 0;
                            } catch (Throwable th) {
                                th = th;
                                r8 = 0;
                                r4 = r7;
                                if (r4 != 0) {
                                    try {
                                        r4.disconnect();
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                        if (r8 != 0) {
                                            r8.close();
                                        }
                                    } catch (IOException unused4) {
                                        fileA.delete();
                                        throw th;
                                    }
                                } else {
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    if (r8 != 0) {
                                        r8.close();
                                    }
                                }
                                throw th;
                            }
                        } catch (MalformedURLException e5) {
                            e = e5;
                            r7 = 0;
                            inputStream = r7;
                            IAlog.b("Failed getting frame from video file%s", q.a(e));
                            fileA.delete();
                            if (r7 != 0) {
                                r7.disconnect();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (inputStream != 0) {
                                    inputStream.close();
                                }
                            } else {
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (inputStream != 0) {
                                    inputStream.close();
                                }
                            }
                            return null;
                        } catch (IOException e6) {
                            e = e6;
                            r7 = 0;
                            inputStream = r7;
                            IAlog.b("Failed getting frame from video file%s", q.a(e));
                            fileA.delete();
                            if (r7 != 0) {
                                r7.disconnect();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (inputStream != 0) {
                                    inputStream.close();
                                }
                            } else {
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (inputStream != 0) {
                                    inputStream.close();
                                }
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            r8 = 0;
                            if (r4 != 0) {
                                r4.disconnect();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (r8 != 0) {
                                    r8.close();
                                }
                            } else {
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (r8 != 0) {
                                    r8.close();
                                }
                            }
                            throw th;
                        }
                    } catch (MalformedURLException e7) {
                        e = e7;
                        fileOutputStream = null;
                        r7 = fileOutputStream;
                        inputStream = r7;
                        IAlog.b("Failed getting frame from video file%s", q.a(e));
                        fileA.delete();
                        if (r7 != 0) {
                            r7.disconnect();
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (inputStream != 0) {
                                inputStream.close();
                            }
                        } else {
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (inputStream != 0) {
                                inputStream.close();
                            }
                        }
                        return null;
                    } catch (IOException e8) {
                        e = e8;
                        fileOutputStream = null;
                        r7 = fileOutputStream;
                        inputStream = r7;
                        IAlog.b("Failed getting frame from video file%s", q.a(e));
                        fileA.delete();
                        if (r7 != 0) {
                            r7.disconnect();
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (inputStream != 0) {
                                inputStream.close();
                            }
                        } else {
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (inputStream != 0) {
                                inputStream.close();
                            }
                        }
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                        r8 = fileOutputStream;
                        if (r4 != 0) {
                            r4.disconnect();
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (r8 != 0) {
                                r8.close();
                            }
                        } else {
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (r8 != 0) {
                                r8.close();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (MalformedURLException e9) {
                e = e9;
                fileA = null;
                fileOutputStream = null;
            } catch (IOException e10) {
                e = e10;
                fileA = null;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileA = null;
                fileOutputStream = null;
            }
        } else {
            fileA = aVar.a();
        }
        com.fyber.inneractive.sdk.player.a.a aVar2 = this.f;
        Object obj = aVar2 == null ? new Object() : aVar2.e;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                synchronized (obj) {
                    mediaMetadataRetriever.setDataSource(fileA.getPath());
                    mediaMetadataRetriever.extractMetadata(8192);
                    frameAtTime = mediaMetadataRetriever.getFrameAtTime(1L);
                }
            } catch (Exception e11) {
                IAlog.b("Failed getting frame from video file%s", q.a(e11));
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable unused5) {
            }
            if (this.f == null && fileA != null) {
                fileA.delete();
            }
            return frameAtTime;
        } catch (Throwable th6) {
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable unused6) {
            }
            throw th6;
        }
    }

    public final void a() {
        super.cancel(true);
        this.b = null;
    }
}
