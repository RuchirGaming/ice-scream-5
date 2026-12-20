package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ht {
    private final int a;
    private final long b;
    private final boolean c;
    private final boolean d;
    private final boolean e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final Boolean m;
    private final Boolean n;
    private final String o;
    private final String p;
    private final Boolean q;

    /* synthetic */ ht(a aVar, byte b) {
        this(aVar);
    }

    private ht(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.o = aVar.o;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.n = aVar.n;
        this.p = aVar.q;
        this.q = aVar.p;
        this.h = aVar.h;
        this.i = aVar.i;
        this.m = aVar.m;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
    }

    public final int a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean d() {
        return this.i;
    }

    public final Boolean e() {
        return this.m;
    }

    public final String f() {
        return this.o;
    }

    public final Boolean g() {
        return this.q;
    }

    public final boolean h() {
        return this.h;
    }

    public final boolean i() {
        return this.d;
    }

    public final boolean j() {
        return this.e;
    }

    public final boolean k() {
        return this.f;
    }

    public final boolean l() {
        return this.g;
    }

    public final String m() {
        return this.p;
    }

    public final Boolean n() {
        return this.n;
    }

    public final boolean o() {
        return this.j;
    }

    public final boolean p() {
        return this.k;
    }

    public final boolean q() {
        return this.l;
    }

    public static class a {
        private int a;
        private long b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private boolean l;
        private Boolean m;
        private Boolean n;
        private String o;
        private Boolean p;
        private String q;

        public final ht a() {
            return new ht(this, (byte) 0);
        }

        public final a a(int i) {
            this.a = i;
            return this;
        }

        public final a a(long j) {
            this.b = j;
            return this;
        }

        public final a a(boolean z) {
            this.c = z;
            return this;
        }

        public final a a(String str) {
            this.o = str;
            return this;
        }

        public final a a(Boolean bool) {
            this.n = bool;
            return this;
        }

        public final a b(String str) {
            this.q = str;
            return this;
        }

        public final a b(boolean z) {
            this.i = z;
            return this;
        }

        public final a b(Boolean bool) {
            this.p = bool;
            return this;
        }

        public final a c(boolean z) {
            this.h = z;
            return this;
        }

        public final a d(boolean z) {
            this.d = z;
            return this;
        }

        public final a e(boolean z) {
            this.e = z;
            return this;
        }

        public final a f(boolean z) {
            this.f = z;
            return this;
        }

        public final a g(boolean z) {
            this.g = z;
            return this;
        }

        public final a c(Boolean bool) {
            this.m = bool;
            return this;
        }

        public final a h(boolean z) {
            this.j = z;
            return this;
        }

        public final a i(boolean z) {
            this.k = z;
            return this;
        }

        public final a j(boolean z) {
            this.l = z;
            return this;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ht htVar = (ht) obj;
            if (this.b != htVar.b || this.a != htVar.a || this.c != htVar.c || this.d != htVar.d || this.e != htVar.e || this.f != htVar.f || this.g != htVar.g || this.h != htVar.h || this.i != htVar.i || this.j != htVar.j || this.k != htVar.k || this.l != htVar.l) {
                return false;
            }
            Boolean bool = this.m;
            if (bool == null ? htVar.m != null : !bool.equals(htVar.m)) {
                return false;
            }
            Boolean bool2 = this.n;
            if (bool2 == null ? htVar.n != null : !bool2.equals(htVar.n)) {
                return false;
            }
            String str = this.o;
            if (str == null ? htVar.o != null : !str.equals(htVar.o)) {
                return false;
            }
            String str2 = this.p;
            if (str2 == null ? htVar.p != null : !str2.equals(htVar.p)) {
                return false;
            }
            Boolean bool3 = this.q;
            if (bool3 != null) {
                return bool3.equals(htVar.q);
            }
            if (htVar.q == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.b;
        int i = ((((((((((((((((((((((((int) (j ^ (j >>> 32))) * 31) + this.a) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31) + (this.l ? 1 : 0)) * 31;
        Boolean bool = this.m;
        int iHashCode = (i + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.n;
        int iHashCode2 = (iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        String str = this.o;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.p;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool3 = this.q;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }
}
