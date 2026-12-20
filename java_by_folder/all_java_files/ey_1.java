package com.tapjoy.internal;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ey extends ei<ey, a> {
    public static final ek<ey> c = new b();
    public static final ez d = ez.APP;
    public final ez e;
    public final String f;
    public final String g;

    public ey(ez ezVar, String str, String str2, iw iwVar) {
        super(c, iwVar);
        this.e = ezVar;
        this.f = str;
        this.g = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ey)) {
            return false;
        }
        ey eyVar = (ey) obj;
        return a().equals(eyVar.a()) && this.e.equals(eyVar.e) && this.f.equals(eyVar.f) && ep.a(this.g, eyVar.g);
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((a().hashCode() * 37) + this.e.hashCode()) * 37) + this.f.hashCode()) * 37;
        String str = this.g;
        int iHashCode2 = iHashCode + (str != null ? str.hashCode() : 0);
        this.b = iHashCode2;
        return iHashCode2;
    }

    @Override // com.tapjoy.internal.ei
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", name=");
        sb.append(this.f);
        if (this.g != null) {
            sb.append(", category=");
            sb.append(this.g);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "EventGroup{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public static final class a extends ei.a<ey, a> {
        public ez c;
        public String d;
        public String e;

        public final ey b() {
            String str;
            ez ezVar = this.c;
            if (ezVar == null || (str = this.d) == null) {
                throw ep.a(this.c, "type", this.d, "name");
            }
            return new ey(ezVar, str, this.e, super.a());
        }
    }

    static final class b extends ek<ey> {
        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ int a(ey eyVar) {
            ey eyVar2 = eyVar;
            return ez.e.a(1, eyVar2.e) + ek.p.a(2, eyVar2.f) + (eyVar2.g != null ? ek.p.a(3, eyVar2.g) : 0) + eyVar2.a().c();
        }

        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ ey a(el elVar) {
            return b(elVar);
        }

        @Override // com.tapjoy.internal.ek
        public final /* bridge */ /* synthetic */ void a(em emVar, ey eyVar) {
            ey eyVar2 = eyVar;
            ez.e.a(emVar, 1, eyVar2.e);
            ek.p.a(emVar, 2, eyVar2.f);
            if (eyVar2.g != null) {
                ek.p.a(emVar, 3, eyVar2.g);
            }
            emVar.a(eyVar2.a());
        }

        b() {
            super(eh.LENGTH_DELIMITED, ey.class);
        }

        private static ey b(el elVar) throws IOException {
            a aVar = new a();
            long jA = elVar.a();
            while (true) {
                int iB = elVar.b();
                if (iB == -1) {
                    elVar.a(jA);
                    return aVar.b();
                }
                if (iB == 1) {
                    try {
                        aVar.c = ez.e.a(elVar);
                    } catch (ek.a e) {
                        aVar.a(iB, eh.VARINT, Long.valueOf(e.a));
                    }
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
