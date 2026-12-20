package com.fyber.inneractive.sdk.player.a;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.p;
import com.google.android.exoplayer2.C;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class k implements Closeable {
    final Executor a;
    private final Socket b;
    private final f c;
    private InputStream d;
    private OutputStream e;
    private a f;
    private int g = 0;
    private int h = -1;
    private boolean i = false;
    private boolean j = false;

    k(f fVar, Socket socket) {
        this.b = socket;
        this.c = fVar;
        this.a = fVar.g;
        try {
            this.b.setKeepAlive(false);
        } catch (SocketException unused) {
        }
        try {
            this.b.setSoTimeout(2500);
        } catch (SocketException unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    private boolean a() throws IOException {
        boolean z;
        boolean z2;
        a aVarA;
        this.d = this.b.getInputStream();
        this.e = new BufferedOutputStream(this.b.getOutputStream());
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.d));
        loop0: while (true) {
            while (true) {
                if (!z) {
                    break loop0;
                }
                String line = bufferedReader.readLine();
                arrayList.add(line);
                if (line != null) {
                    IAlog.b("StreamingHandler lineReader - %s", line);
                }
                z = (line == null || TextUtils.isEmpty(line.trim())) ? false : true;
            }
        }
        boolean z3 = arrayList.size() == 1 && arrayList.get(0) == null;
        if (arrayList.size() <= 0) {
            z2 = false;
        } else {
            String str = (String) arrayList.get(0);
            String[] strArrSplit = str == null ? new String[0] : str.trim().split("\\s+");
            if (strArrSplit.length != 3 || (aVarA = this.c.a(strArrSplit[1])) == null) {
                z2 = false;
            } else {
                this.f = aVarA;
                z2 = true;
            }
        }
        if (arrayList.size() > 1 && this.f != null) {
            Pattern patternCompile = Pattern.compile("[Rr]{1}ange:{1}\\s*bytes=(\\d*)-");
            for (int i = 1; i < arrayList.size() - 1; i++) {
                Matcher matcher = patternCompile.matcher((CharSequence) arrayList.get(i));
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    IAlog.a("StreamingHandler Found start range of %s", strGroup);
                    if (!TextUtils.isEmpty(strGroup) && TextUtils.isDigitsOnly(strGroup)) {
                        this.g = Integer.parseInt(strGroup);
                        this.j = true;
                    }
                }
            }
        }
        if (!z3) {
            StringBuilder sb = new StringBuilder();
            if (this.f != null) {
                sb.append(this.j ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
                String strA = this.f.c ? this.f.a("http.file.length") : String.valueOf(this.f.a().length());
                sb.append("Connection: close\n");
                sb.append("Accept-Ranges: bytes\n");
                sb.append("Cache-Control: no-cache, no-store, must-revalidate\n");
                sb.append("Server: StreamingHandler/1.0\n");
                if (strA != null) {
                    int i2 = Integer.parseInt(strA);
                    if (this.j) {
                        sb.append("Content-Length: ");
                        sb.append(i2 - this.g);
                        sb.append("\n");
                        sb.append("Content-Range: bytes ");
                        sb.append(this.g);
                        sb.append("-");
                        sb.append(strA);
                        sb.append("/");
                        sb.append(strA);
                        sb.append("\n");
                    } else {
                        sb.append("Content-Length: ");
                        sb.append(strA);
                        sb.append("\n");
                    }
                }
                sb.append("Content-Type: ");
                sb.append(this.f.d);
                sb.append("\n\n");
            } else {
                sb.append("HTTP/1.1 404 Not Found\n\nContent-Type: text/html; charset=UTF-8\nContent-Length: 2\n\n{}");
            }
            a aVar = this.f;
            this.i = aVar != null && aVar.c;
            IAlog.b("StreamingHandler replying with %s", sb.toString());
            try {
                this.e.write(sb.toString().getBytes(Charset.forName(C.ASCII_NAME)));
                this.e.flush();
            } catch (IOException unused) {
            }
        }
        return z2;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00b1: INVOKE (r7v0 ?? I:com.fyber.inneractive.sdk.util.c), (r5 I:java.nio.ByteBuffer) VIRTUAL call: com.fyber.inneractive.sdk.util.c.a(java.nio.ByteBuffer):void A[Catch: all -> 0x00cb, MD:(java.nio.ByteBuffer):void (m)], block:B:24:0x00ad */
    private void a(int i, int i2) throws IOException {
        ByteBuffer byteBufferA;
        IAlog.a("StreamingHandler serveContent from %d to %d", Integer.valueOf(i), Integer.valueOf(i2));
        synchronized (this.f.e) {
            try {
                FileInputStream fileInputStream = new FileInputStream(this.f.a());
                ByteBuffer byteBufferB = com.fyber.inneractive.sdk.util.c.a().b();
                try {
                    com.fyber.inneractive.sdk.util.c.a();
                    byte[] bArrB = com.fyber.inneractive.sdk.util.c.b(byteBufferB);
                    if (i > 0) {
                        fileInputStream.skip(i);
                    }
                    int i3 = i2 - i;
                    int iMin = Math.min(bArrB.length, i3);
                    int i4 = 0;
                    do {
                        int i5 = fileInputStream.read(bArrB, 0, iMin);
                        if (i5 == -1) {
                            break;
                        }
                        this.e.write(bArrB, 0, i5);
                        i4 += i5;
                        i3 -= i5;
                        iMin = Math.min(bArrB.length, i3);
                    } while (iMin != 0);
                    IAlog.a("StreamingHandler wrote %d to socket", Integer.valueOf(i4));
                    com.fyber.inneractive.sdk.util.c.a().a(byteBufferB);
                    m.a(fileInputStream);
                    IAlog.a("StreamingHandler servedContent from %d to %d", Integer.valueOf(i), Integer.valueOf(i2));
                } catch (SocketException e) {
                    throw e;
                } catch (Throwable th) {
                    IAlog.a("StreamingHandler Failed writing to socket file contents", th, new Object[0]);
                    com.fyber.inneractive.sdk.util.c.a().a(byteBufferB);
                    m.a(fileInputStream);
                    IAlog.a("StreamingHandler servedContent from %d to %d", Integer.valueOf(i), Integer.valueOf(i2));
                }
            } catch (Throwable th2) {
                com.fyber.inneractive.sdk.util.c.a().a(byteBufferA);
                m.a((Closeable) "StreamingHandler serveContent from %d to %d");
                IAlog.a("StreamingHandler servedContent from %d to %d", Integer.valueOf(i), Integer.valueOf(i2));
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        IAlog.b("StreamingHandler closing socket connection", new Object[0]);
        m.a(this.e);
        m.a(this.d);
        m.a(this.b);
        f fVar = this.c;
        if (fVar != null) {
            fVar.h.remove(this);
        }
    }

    static /* synthetic */ void a(k kVar) throws Throwable {
        if (kVar.a()) {
            String strA = kVar.f.c ? kVar.f.a("http.file.length") : String.valueOf(kVar.f.a().length());
            int i = strA == null ? -1 : Integer.parseInt(strA);
            int length = strA == null ? -1 : Integer.parseInt(strA);
            if (kVar.i) {
                int length2 = (int) kVar.f.a().length();
                kVar.h = length2;
                int i2 = kVar.g;
                if (i2 <= length2) {
                    do {
                        kVar.a(kVar.g, kVar.h);
                        if (length == -1) {
                            if (!kVar.f.c) {
                                length = (int) kVar.f.a().length();
                            }
                        } else if (!kVar.f.c && kVar.h >= length - 1) {
                            IAlog.a("StreamingHandler[%s] end range exceeds total, dieing", kVar);
                            kVar.e.flush();
                            kVar.close();
                            return;
                        }
                        kVar.g = kVar.h;
                        kVar.h = (int) kVar.f.a().length();
                        while (kVar.g >= kVar.h) {
                            kVar.h = (int) kVar.f.a().length();
                            try {
                                Thread.sleep(0L, 10);
                            } catch (Exception unused) {
                            }
                            int i3 = kVar.g;
                            int i4 = kVar.h;
                            if (i3 == i4 && i4 == i) {
                                IAlog.b("StreamingHandler flushing, range has reached fSize", new Object[0]);
                                kVar.e.flush();
                                kVar.close();
                                break;
                            }
                        }
                    } while (kVar.b.isConnected());
                    IAlog.a("StreamingHandler[%s] socket is not connected, dieing", kVar);
                    return;
                }
                p.a(kVar.f.b, i2, kVar.e);
                IAlog.b("StreamingHandler flushing, http serve", new Object[0]);
                kVar.e.flush();
                kVar.close();
                return;
            }
            kVar.a(kVar.g, length);
            IAlog.b("StreamingHandler flushing, vanilla serve", new Object[0]);
            kVar.e.flush();
            kVar.close();
        }
    }
}
