package com.tapjoy.internal;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fa extends ei<fa, a> {
    public static final ek<fa> c = new b();
    public static final Long d = 0L;
    public final String e;
    public final Long f;

    public fa(String str, Long l) {
        this(str, l, iw.b);
    }

    public fa(String str, Long l, iw iwVar) {
        super(c, iwVar);
        this.e = str;
        this.f = l;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fa)) {
            return false;
        }
        fa faVar = (fa) obj;
        return a().equals(faVar.a()) && this.e.equals(faVar.e) && this.f.equals(faVar.f);
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = (((a().hashCode() * 37) + this.e.hashCode()) * 37) + this.f.hashCode();
        this.b = iHashCode;
        return iHashCode;
    }

    @Override // com.tapjoy.internal.ei
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", name=");
        sb.append(this.e);
        sb.append(", value=");
        sb.append(this.f);
        StringBuilder sbReplace = sb.replace(0, 2, "EventValue{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public static final class a extends ei.a<fa, a> {
        public String c;
        public Long d;

        public final fa b() {
            Long l;
            String str = this.c;
            if (str == null || (l = this.d) == null) {
                throw ep.a(this.c, "name", this.d, "value");
            }
            return new fa(str, l, super.a());
        }
    }

    static final class b extends ek<fa> {
        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ int a(fa faVar) {
            fa faVar2 = faVar;
            return ek.p.a(1, faVar2.e) + ek.i.a(2, faVar2.f) + faVar2.a().c();
        }

        @Override // com.tapjoy.internal.ek
        public final /* bridge */ /* synthetic */ void a(em emVar, fa faVar) {
            fa faVar2 = faVar;
            ek.p.a(emVar, 1, faVar2.e);
            ek.i.a(emVar, 2, faVar2.f);
            emVar.a(faVar2.a());
        }

        b() {
            super(eh.LENGTH_DELIMITED, fa.class);
        }

        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ fa a(el elVar) throws IOException {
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
                    aVar.d = ek.i.a(elVar);
                } else {
                    eh ehVar = elVar.b;
                    aVar.a(iB, ehVar, ehVar.a().a(elVar));
                }
            }
        }
    }
}
