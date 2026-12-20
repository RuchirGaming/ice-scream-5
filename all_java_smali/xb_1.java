package com.yandex.mobile.ads.impl;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface xb {

    public interface b {
        void a(xb xbVar, xk xkVar);

        void a(xb xbVar, xk xkVar, xk xkVar2);

        void a(xk xkVar);
    }

    long a();

    xk a(String str, long j) throws InterruptedException, a;

    xo a(String str);

    File a(String str, long j, long j2) throws a;

    void a(xk xkVar);

    void a(File file, long j) throws a;

    void a(String str, xp xpVar) throws a;

    xk b(String str, long j) throws a;

    void b(xk xkVar) throws a;

    public static class a extends IOException {
        public a(String str) {
            super(str);
        }

        public a(Throwable th) {
            super(th);
        }

        public a(String str, Throwable th) {
            super(str, th);
        }
    }
}
