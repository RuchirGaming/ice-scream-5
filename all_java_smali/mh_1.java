package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface mh {

    public interface c {
        void a();

        void a(int i);

        void a(int i, long j, long j2);
    }

    long a(boolean z);

    void a();

    void a(float f);

    void a(int i);

    void a(int i, int i2, int i3, int[] iArr, int i4, int i5) throws a;

    void a(lm lmVar);

    void a(mc mcVar);

    void a(c cVar);

    void a(mk mkVar);

    boolean a(int i, int i2);

    boolean a(ByteBuffer byteBuffer, long j) throws d, b;

    void b();

    void c() throws d;

    boolean d();

    boolean e();

    lm f();

    void g();

    void h();

    void i();

    void j();

    public static final class a extends Exception {
        public a(Throwable th) {
            super(th);
        }

        public a(String str) {
            super(str);
        }
    }

    public static final class b extends Exception {
        public final int a;

        public b(int i, int i2, int i3, int i4) {
            super("AudioTrack init failed: " + i + ", Config(" + i2 + ", " + i3 + ", " + i4 + ")");
            this.a = i;
        }
    }

    public static final class d extends Exception {
        public final int a;

        public d(int i) {
            super("AudioTrack write failed: ".concat(String.valueOf(i)));
            this.a = i;
        }
    }
}
