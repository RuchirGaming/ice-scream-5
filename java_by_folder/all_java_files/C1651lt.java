package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1651lt {
    private Socket a;
    private InterfaceC1678mt b;
    private Map<String, InterfaceC1624kt> c;

    C1651lt(Socket socket, InterfaceC1678mt interfaceC1678mt, Map<String, InterfaceC1624kt> map) {
        this.a = socket;
        this.b = interfaceC1678mt;
        this.c = map;
    }

    public void a() {
        Throwable th;
        BufferedReader bufferedReader;
        try {
            try {
                this.a.setSoTimeout(1000);
                bufferedReader = new BufferedReader(new InputStreamReader(this.a.getInputStream()));
                try {
                    String strA = a(bufferedReader);
                    if (strA != null) {
                        Uri uri = Uri.parse(strA);
                        InterfaceC1624kt interfaceC1624kt = this.c.get(uri.getPath());
                        if (interfaceC1624kt != null) {
                            interfaceC1624kt.a(this.a, uri).a();
                        } else {
                            this.b.a("request_to_unknown_path", strA);
                        }
                    }
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        this.b.a("LocalHttpServer exception", th);
                        if (bufferedReader == null) {
                        } else {
                            bufferedReader.close();
                        }
                    } catch (Throwable th3) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused) {
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }

    private String a(BufferedReader bufferedReader) throws IOException {
        int iIndexOf;
        int iIndexOf2;
        String line = bufferedReader.readLine();
        if (!TextUtils.isEmpty(line) && line.startsWith("GET /") && (iIndexOf2 = line.indexOf(32, (iIndexOf = line.indexOf(47) + 1))) > 0) {
            return line.substring(iIndexOf, iIndexOf2);
        }
        this.b.a("invalid_route", line);
        return null;
    }
}
