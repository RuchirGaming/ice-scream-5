package com.tapjoy.internal;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ex extends ei<ex, a> {
    public static final ek<ex> c = new b();
    public final List<ew> d;

    public ex(List<ew> list, iw iwVar) {
        super(c, iwVar);
        this.d = ep.a("events", (List) list);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ex)) {
            return false;
        }
        ex exVar = (ex) obj;
        return a().equals(exVar.a()) && this.d.equals(exVar.d);
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = (a().hashCode() * 37) + this.d.hashCode();
        this.b = iHashCode;
        return iHashCode;
    }

    @Override // com.tapjoy.internal.ei
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.d.isEmpty()) {
            sb.append(", events=");
            sb.append(this.d);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "EventBatch{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public static final class a extends ei.a<ex, a> {
        public List<ew> c = ep.a();

        public final ex b() {
            return new ex(this.c, super.a());
        }
    }

    static final class b extends ek<ex> {
        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ int a(ex exVar) {
            ex exVar2 = exVar;
            return ew.c.a().a(1, exVar2.d) + exVar2.a().c();
        }

        @Override // com.tapjoy.internal.ek
        public final /* bridge */ /* synthetic */ void a(em emVar, ex exVar) {
            ex exVar2 = exVar;
            ew.c.a().a(emVar, 1, exVar2.d);
            emVar.a(exVar2.a());
        }

        b() {
            super(eh.LENGTH_DELIMITED, ex.class);
        }

        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ ex a(el elVar) throws IOException {
            a aVar = new a();
            long jA = elVar.a();
            while (true) {
                int iB = elVar.b();
                if (iB == -1) {
                    elVar.a(jA);
                    return aVar.b();
                }
                if (iB == 1) {
                    aVar.c.add(ew.c.a(elVar));
                } else {
                    eh ehVar = elVar.b;
                    aVar.a(iB, ehVar, ehVar.a().a(elVar));
                }
            }
        }
    }
}
