package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface B {

    public static class a<T> {
        public static final C1702nq.b a = new C1702nq.b();
        private volatile long b;
        private long c = 0;
        private T d = null;

        public a(long j) {
            this.b = j;
        }

        private void d() {
            this.c = System.currentTimeMillis();
        }

        public T a() {
            return this.d;
        }

        public final boolean b() {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            return jCurrentTimeMillis > this.b || jCurrentTimeMillis < 0;
        }

        public final boolean c() {
            return this.d == null;
        }

        public String toString() {
            return "CachedData{mExpiryTime=" + this.b + ", mCachedTime=" + this.c + ", mCachedData=" + this.d + '}';
        }

        public void a(T t) {
            this.d = t;
            d();
        }

        public void a(long j) {
            this.b = j;
        }
    }
}
