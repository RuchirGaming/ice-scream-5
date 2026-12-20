package com.tapjoy.internal;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fd extends ei<fd, a> {
    public static final ek<fd> c = new b();
    public final String d;
    public final String e;
    public final String f;

    public fd(String str, String str2, String str3) {
        this(str, str2, str3, iw.b);
    }

    public fd(String str, String str2, String str3, iw iwVar) {
        super(c, iwVar);
        this.d = str;
        this.e = str2;
        this.f = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fd)) {
            return false;
        }
        fd fdVar = (fd) obj;
        return a().equals(fdVar.a()) && ep.a(this.d, fdVar.d) && ep.a(this.e, fdVar.e) && ep.a(this.f, fdVar.f);
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = a().hashCode() * 37;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.f;
        int iHashCode4 = iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        this.b = iHashCode4;
        return iHashCode4;
    }

    @Override // com.tapjoy.internal.ei
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.d != null) {
            sb.append(", fq7Change=");
            sb.append(this.d);
        }
        if (this.e != null) {
            sb.append(", fq30Change=");
            sb.append(this.e);
        }
        if (this.f != null) {
            sb.append(", pushId=");
            sb.append(this.f);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "Meta{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public static final class a extends ei.a<fd, a> {
        public String c;
        public String d;
        public String e;

        public final fd b() {
            return new fd(this.c, this.d, this.e, super.a());
        }
    }

    static final class b extends ek<fd> {
        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ int a(fd fdVar) {
            fd fdVar2 = fdVar;
            return (fdVar2.d != null ? ek.p.a(1, fdVar2.d) : 0) + (fdVar2.e != null ? ek.p.a(2, fdVar2.e) : 0) + (fdVar2.f != null ? ek.p.a(3, fdVar2.f) : 0) + fdVar2.a().c();
        }

        @Override // com.tapjoy.internal.ek
        public final /* bridge */ /* synthetic */ void a(em emVar, fd fdVar) {
            fd fdVar2 = fdVar;
            if (fdVar2.d != null) {
                ek.p.a(emVar, 1, fdVar2.d);
            }
            if (fdVar2.e != null) {
                ek.p.a(emVar, 2, fdVar2.e);
            }
            if (fdVar2.f != null) {
                ek.p.a(emVar, 3, fdVar2.f);
            }
            emVar.a(fdVar2.a());
        }

        b() {
            super(eh.LENGTH_DELIMITED, fd.class);
        }

        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ fd a(el elVar) throws IOException {
            a aVar = new a();
            long jA = elVar.a();
            while (true) {
                int iB = elVar.b();
                if (iB == -1) {
                    elVar.a(jA);
                    return aVar.b();
                }
                if (iB == 1) {
                    aVar.c = ek.p.a(elVar);
                } else if (iB == 2) {
                    aVar.d = ek.p.a(elVar);
                } else if (iB == 3) {
                    aVar.e = ek.p.a(elVar);
                } else {
                    eh ehVar = elVar.b;
                    aVar.a(iB, ehVar, ehVar.a().a(elVar));
                }
            }
        }
    }
}
