package com.tapjoy.internal;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fc extends ei<fc, a> {
    public static final ek<fc> c = new b();
    public final fb d;
    public final ev e;
    public final fi f;

    public fc(fb fbVar, ev evVar, fi fiVar) {
        this(fbVar, evVar, fiVar, iw.b);
    }

    public fc(fb fbVar, ev evVar, fi fiVar, iw iwVar) {
        super(c, iwVar);
        this.d = fbVar;
        this.e = evVar;
        this.f = fiVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fc)) {
            return false;
        }
        fc fcVar = (fc) obj;
        return a().equals(fcVar.a()) && ep.a(this.d, fcVar.d) && ep.a(this.e, fcVar.e) && ep.a(this.f, fcVar.f);
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = a().hashCode() * 37;
        fb fbVar = this.d;
        int iHashCode2 = (iHashCode + (fbVar != null ? fbVar.hashCode() : 0)) * 37;
        ev evVar = this.e;
        int iHashCode3 = (iHashCode2 + (evVar != null ? evVar.hashCode() : 0)) * 37;
        fi fiVar = this.f;
        int iHashCode4 = iHashCode3 + (fiVar != null ? fiVar.hashCode() : 0);
        this.b = iHashCode4;
        return iHashCode4;
    }

    @Override // com.tapjoy.internal.ei
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.d != null) {
            sb.append(", info=");
            sb.append(this.d);
        }
        if (this.e != null) {
            sb.append(", app=");
            sb.append(this.e);
        }
        if (this.f != null) {
            sb.append(", user=");
            sb.append(this.f);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "InfoSet{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public static final class a extends ei.a<fc, a> {
        public fb c;
        public ev d;
        public fi e;

        public final fc b() {
            return new fc(this.c, this.d, this.e, super.a());
        }
    }

    static final class b extends ek<fc> {
        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ int a(fc fcVar) {
            fc fcVar2 = fcVar;
            return (fcVar2.d != null ? fb.c.a(1, fcVar2.d) : 0) + (fcVar2.e != null ? ev.c.a(2, fcVar2.e) : 0) + (fcVar2.f != null ? fi.c.a(3, fcVar2.f) : 0) + fcVar2.a().c();
        }

        @Override // com.tapjoy.internal.ek
        public final /* bridge */ /* synthetic */ void a(em emVar, fc fcVar) {
            fc fcVar2 = fcVar;
            if (fcVar2.d != null) {
                fb.c.a(emVar, 1, fcVar2.d);
            }
            if (fcVar2.e != null) {
                ev.c.a(emVar, 2, fcVar2.e);
            }
            if (fcVar2.f != null) {
                fi.c.a(emVar, 3, fcVar2.f);
            }
            emVar.a(fcVar2.a());
        }

        b() {
            super(eh.LENGTH_DELIMITED, fc.class);
        }

        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ fc a(el elVar) throws IOException {
            a aVar = new a();
            long jA = elVar.a();
            while (true) {
                int iB = elVar.b();
                if (iB == -1) {
                    elVar.a(jA);
                    return aVar.b();
                }
                if (iB == 1) {
                    aVar.c = fb.c.a(elVar);
                } else if (iB == 2) {
                    aVar.d = ev.c.a(elVar);
                } else if (iB == 3) {
                    aVar.e = fi.c.a(elVar);
                } else {
                    eh ehVar = elVar.b;
                    aVar.a(iB, ehVar, ehVar.a().a(elVar));
                }
            }
        }
    }
}
