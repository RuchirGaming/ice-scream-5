package com.fyber.inneractive.sdk.player.c.j.a;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface a {

    public interface b {
        void a(a aVar, g gVar);

        void a(a aVar, g gVar, g gVar2);

        void a(g gVar);
    }

    long a();

    long a(String str);

    g a(String str, long j) throws C0111a, InterruptedException;

    File a(String str, long j, long j2) throws C0111a;

    void a(g gVar);

    void a(File file) throws C0111a;

    g b(String str, long j) throws C0111a;

    void b(g gVar) throws C0111a;

    void c(String str, long j) throws C0111a;

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.c.j.a.a$a, reason: collision with other inner class name */
    public static class C0111a extends IOException {
        public C0111a(String str) {
            super(str);
        }

        public C0111a(IOException iOException) {
            super(iOException);
        }
    }
}
