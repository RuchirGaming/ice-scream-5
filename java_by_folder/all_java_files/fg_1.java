package com.tapjoy.internal;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fg extends ei<fg, a> {
    public static final ek<fg> c = new b();
    public final List<ff> d;

    public fg(List<ff> list) {
        this(list, iw.b);
    }

    public fg(List<ff> list, iw iwVar) {
        super(c, iwVar);
        this.d = ep.a("pushes", (List) list);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fg)) {
            return false;
        }
        fg fgVar = (fg) obj;
        return a().equals(fgVar.a()) && this.d.equals(fgVar.d);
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
            sb.append(", pushes=");
            sb.append(this.d);
        }
        StringBuilder sbReplace = sb.replace(0, 2, "PushList{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public static final class a extends ei.a<fg, a> {
        public List<ff> c = ep.a();

        public final fg b() {
            return new fg(this.c, super.a());
        }
    }

    static final class b extends ek<fg> {
        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ int a(fg fgVar) {
            fg fgVar2 = fgVar;
            return ff.c.a().a(1, fgVar2.d) + fgVar2.a().c();
        }

        @Override // com.tapjoy.internal.ek
        public final /* bridge */ /* synthetic */ void a(em emVar, fg fgVar) {
            fg fgVar2 = fgVar;
            ff.c.a().a(emVar, 1, fgVar2.d);
            emVar.a(fgVar2.a());
        }

        b() {
            super(eh.LENGTH_DELIMITED, fg.class);
        }

        @Override // com.tapjoy.internal.ek
        public final /* synthetic */ fg a(el elVar) throws IOException {
            a aVar = new a();
            long jA = elVar.a();
            while (true) {
                int iB = elVar.b();
                if (iB == -1) {
                    elVar.a(jA);
                    return aVar.b();
                }
                if (iB == 1) {
                    aVar.c.add(ff.c.a(elVar));
                } else {
                    eh ehVar = elVar.b;
                    aVar.a(iB, ehVar, ehVar.a().a(elVar));
                }
            }
        }
    }
}
