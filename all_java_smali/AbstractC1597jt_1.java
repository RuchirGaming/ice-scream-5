package com.yandex.metrica.impl.ob;

import android.net.Uri;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1597jt {
    private Socket a;
    InterfaceC1678mt b;
    Uri c;

    AbstractC1597jt(Socket socket, Uri uri, InterfaceC1678mt interfaceC1678mt) {
        this.a = socket;
        this.c = uri;
        this.b = interfaceC1678mt;
    }

    abstract void a();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.yandex.metrica.impl.ob.jt] */
    void a(String str, Map<String, String> map, byte[] bArr) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        ?? r0 = 0;
        String str2 = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(this.a.getOutputStream());
                try {
                    bufferedOutputStream3.write(str.getBytes());
                    a(bufferedOutputStream3);
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        a(bufferedOutputStream3, key, entry.getValue());
                        str2 = key;
                    }
                    a(bufferedOutputStream3);
                    bufferedOutputStream3.write(bArr);
                    bufferedOutputStream3.flush();
                    this.b.a(this.a.getLocalPort());
                    r0 = str2;
                    bufferedOutputStream = bufferedOutputStream3;
                } catch (IOException e) {
                    e = e;
                    bufferedOutputStream2 = bufferedOutputStream3;
                    this.b.a("io_exception_during_sync", e);
                    bufferedOutputStream = bufferedOutputStream2;
                    r0 = bufferedOutputStream2;
                } catch (Throwable th) {
                    th = th;
                    r0 = bufferedOutputStream3;
                    C1818sd.a((Closeable) r0);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        C1818sd.a((Closeable) bufferedOutputStream);
    }

    private void a(OutputStream outputStream, String str, String str2) throws IOException {
        outputStream.write((str + ": " + str2).getBytes());
        a(outputStream);
    }

    private void a(OutputStream outputStream) throws IOException {
        outputStream.write("\r\n".getBytes());
    }
}
