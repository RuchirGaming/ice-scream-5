package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Hc extends _b<C1859ts> {
    private final InterfaceC1416cz<byte[]> A;
    private final Wx B;
    private C1650ls C;
    private final Jj D;
    private final Ja E;
    private int F;
    private final Qe r;
    private final Map<String, String> s;
    private C1596js t;
    C1353aq u;
    Hi v;
    List<Long> w;
    int x;
    int y;
    private c z;

    static class a {
        a() {
        }

        Hc a(Qe qe) {
            return new Hc(qe);
        }
    }

    static final class b {
        final C1353aq.e a;
        final C1658m.a b;
        final boolean c;

        b(C1353aq.e eVar, C1658m.a aVar, boolean z) {
            this.a = eVar;
            this.b = aVar;
            this.c = z;
        }
    }

    static final class c {
        final List<C1353aq.e> a;
        final List<Long> b;
        final JSONObject c;

        c(List<C1353aq.e> list, List<Long> list2, JSONObject jSONObject) {
            this.a = list;
            this.b = list2;
            this.c = jSONObject;
        }
    }

    public Hc(Qe qe) {
        this(qe, qe.l(), qe.t(), new Jj(C1616kl.a(qe.j()).b(qe.a())));
    }

    public static a I() {
        return new a();
    }

    private Cursor K() {
        return this.v.a(this.s);
    }

    private void L() {
        if (this.B.c()) {
            for (int i = 0; i < this.z.a.size(); i++) {
                this.B.a(this.z.a.get(i), "Event sent");
            }
        }
    }

    private void M() {
        this.D.e(this.F);
    }

    private void N() {
        this.t = new C1596js();
        ((C1859ts) this.j).a(this.t);
    }

    private C1658m.a b(ContentValues contentValues) {
        return new C1658m.a((String) C1549hy.a(contentValues.getAsString("app_environment"), ""), ((Long) C1549hy.a((long) contentValues.getAsLong("app_environment_revision"), 0L)).longValue());
    }

    private int d(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected boolean A() {
        this.r.o().a();
        return true;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public void B() {
        this.r.l().a();
        this.r.o().b();
        super.B();
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public boolean E() {
        return super.E() & (!r());
    }

    @Override // com.yandex.metrica.impl.ob._b
    protected void G() {
        a(false);
    }

    @Override // com.yandex.metrica.impl.ob._b
    protected void H() {
        a(true);
    }

    C1353aq.c[] J() {
        C1353aq.c[] cVarArrA = C1947xc.a(this.r.j());
        if (cVarArrA != null) {
            for (C1353aq.c cVar : cVarArrA) {
                this.x += C1363b.a(cVar);
            }
        }
        return cVarArrA;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void a(Uri.Builder builder) {
        ((C1859ts) this.j).a(builder, this.C);
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void b(Throwable th) {
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public Nt m() {
        return this.r.p().v();
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected boolean t() {
        List<ContentValues> listB = this.r.l().b();
        if (listB.isEmpty()) {
            return false;
        }
        a(listB.get(0));
        C1650ls c1650lsP = this.r.p();
        this.C = c1650lsP;
        List<String> listH = c1650lsP.H();
        if (C1818sd.b(listH)) {
            return false;
        }
        a(this.C.S());
        if (!this.C.aa() || C1818sd.b(e())) {
            return false;
        }
        this.w = null;
        C1353aq.c[] cVarArrJ = J();
        c cVarA = a(this.C);
        this.z = cVarA;
        if (cVarA.a.isEmpty()) {
            return false;
        }
        this.F = this.D.j() + 1;
        ((C1859ts) this.j).a(this.F);
        this.u = a(this.z, cVarArrJ, listH);
        this.w = this.z.b;
        c(AbstractC1443e.a(this.u));
        return true;
    }

    @Override // com.yandex.metrica.impl.ob._b, com.yandex.metrica.impl.ob.Zb
    public boolean w() {
        boolean zW = super.w();
        if (zW) {
            L();
        }
        return zW;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void y() {
        this.r.o().c();
    }

    void a(ContentValues contentValues) {
        this.s.clear();
        for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
            this.s.put(entry.getKey(), entry.getValue().toString());
        }
        String asString = contentValues.getAsString("report_request_parameters");
        if (TextUtils.isEmpty(asString)) {
            N();
            return;
        }
        try {
            this.t = new C1596js(new Lx.a(asString));
            ((C1859ts) this.j).a(this.t);
        } catch (Throwable unused) {
            N();
        }
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public Zb.a d() {
        return Zb.a.REPORT;
    }

    private Hc(Qe qe, Hi hi, Wx wx, Jj jj) {
        this(qe, wx, hi, new C1859ts(), jj, new Qy(1024000, "event value in ReportTask", wx), C1490ft.a());
    }

    private boolean b(boolean z) {
        if (z) {
            return this.x >= 1048576;
        }
        return this.x >= 250880;
    }

    Hc(Qe qe, Wx wx, Hi hi, C1859ts c1859ts, Jj jj, Qy qy, Ja ja) {
        super(c1859ts);
        this.s = new LinkedHashMap();
        this.x = 0;
        this.y = -1;
        this.r = qe;
        this.v = hi;
        this.B = wx;
        this.A = qy;
        this.D = jj;
        this.E = ja;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public String b() {
        return super.b() + "_" + this.r.a().a();
    }

    C1353aq a(c cVar, C1353aq.c[] cVarArr, List<String> list) {
        C1353aq c1353aq = new C1353aq();
        C1353aq.d dVar = new C1353aq.d();
        dVar.b = C1549hy.a(this.t.b, this.C.B());
        dVar.c = C1549hy.a(this.t.a, this.C.h());
        this.x += C1363b.a(4, dVar);
        c1353aq.c = dVar;
        a(c1353aq);
        List<C1353aq.e> list2 = cVar.a;
        c1353aq.b = (C1353aq.e[]) list2.toArray(new C1353aq.e[list2.size()]);
        c1353aq.d = a(cVar.c);
        c1353aq.e = cVarArr;
        c1353aq.h = (String[]) list.toArray(new String[list.size()]);
        this.x += C1363b.d(8);
        return c1353aq;
    }

    void a(C1353aq c1353aq) {
        Ba.g().t().a((Kv) new Gc(this, c1353aq));
    }

    private C1353aq.a[] a(JSONObject jSONObject) {
        int length = jSONObject.length();
        if (length <= 0) {
            return null;
        }
        C1353aq.a[] aVarArr = new C1353aq.a[length];
        Iterator<String> itKeys = jSONObject.keys();
        int i = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                C1353aq.a aVar = new C1353aq.a();
                aVar.c = next;
                aVar.d = jSONObject.getString(next);
                aVarArr[i] = aVar;
            } catch (Throwable unused) {
            }
            i++;
        }
        return aVarArr;
    }

    private void a(boolean z) {
        M();
        C1353aq.e[] eVarArr = this.u.b;
        for (int i = 0; i < eVarArr.length; i++) {
            C1353aq.e eVar = eVarArr[i];
            this.v.a(this.w.get(i).longValue(), C1947xc.a(eVar.d.d).a(), eVar.e.length, z);
            C1947xc.a(eVar);
        }
        this.v.a(this.r.x().a());
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f5 A[LOOP:1: B:50:0x00ef->B:52:0x00f5, LOOP_END] */
    protected c a(C1650ls c1650ls) {
        JSONObject jSONObject;
        Iterator<Throwable> it;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        JSONObject jSONObject2 = new JSONObject();
        ArrayList arrayList3 = new ArrayList();
        Cursor cursor = null;
        try {
            Cursor cursorK = K();
            if (cursorK != null) {
                jSONObject = jSONObject2;
                C1658m.a aVar = null;
                while (true) {
                    try {
                        if (cursorK.moveToNext()) {
                            ContentValues contentValues = new ContentValues();
                            Fx.a(cursorK, contentValues);
                            Long asLong = contentValues.getAsLong("id");
                            if (asLong == null) {
                                Ja ja = this.E;
                                StringBuilder sb = new StringBuilder();
                                sb.append("no session_id in values: ");
                                sb.append(contentValues.toString());
                                ja.b("protobuf_serialization_error", sb.toString());
                            } else {
                                EnumC1952xh enumC1952xhA = EnumC1952xh.a(contentValues.getAsInteger("type"));
                                C1353aq.e.b bVarA = C1947xc.a(c1650ls.n(), C1947xc.a(enumC1952xhA), C1947xc.a(contentValues));
                                int iC = this.x + C1363b.c(1, Long.MAX_VALUE);
                                this.x = iC;
                                int iA = iC + C1363b.a(2, bVarA);
                                this.x = iA;
                                if (iA < 250880) {
                                    b bVarA2 = a(asLong.longValue(), bVarA, c1650ls, arrayList3, arrayList.size());
                                    if (bVarA2 == null) {
                                        continue;
                                    } else {
                                        if (aVar == null) {
                                            aVar = bVarA2.b;
                                        } else if (!aVar.equals(bVarA2.b)) {
                                        }
                                        arrayList2.add(asLong);
                                        arrayList.add(bVarA2.a);
                                        if (!TextUtils.isEmpty(bVarA2.b.a)) {
                                            jSONObject = new JSONObject(bVarA2.b.a);
                                        }
                                        try {
                                            if (bVarA2.c) {
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor = cursorK;
                                            jSONObject2 = jSONObject;
                                            try {
                                                arrayList3.add(th);
                                                C1818sd.a(cursor);
                                                jSONObject = jSONObject2;
                                            } catch (Throwable th2) {
                                                C1818sd.a(cursor);
                                                throw th2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        jSONObject2 = jSONObject;
                        jSONObject = jSONObject2;
                    } catch (Throwable th3) {
                        th = th3;
                        jSONObject2 = jSONObject;
                        cursor = cursorK;
                        arrayList3.add(th);
                        C1818sd.a(cursor);
                        jSONObject = jSONObject2;
                        it = arrayList3.iterator();
                        while (it.hasNext()) {
                            this.E.reportError("protobuf_serialization_error", it.next());
                        }
                        return new c(arrayList, arrayList2, jSONObject);
                    }
                }
            } else {
                try {
                    this.E.b("protobuf_serialization_error", "no sessions cursor");
                    jSONObject = jSONObject2;
                } catch (Throwable th4) {
                    th = th4;
                    cursor = cursorK;
                    arrayList3.add(th);
                    C1818sd.a(cursor);
                    jSONObject = jSONObject2;
                }
            }
            C1818sd.a(cursorK);
        } catch (Throwable th5) {
            th = th5;
        }
        it = arrayList3.iterator();
        while (it.hasNext()) {
            this.E.reportError("protobuf_serialization_error", it.next());
        }
        return new c(arrayList, arrayList2, jSONObject);
    }

    private int a(C1658m.a aVar) {
        try {
            C1353aq.a[] aVarArrA = a(new JSONObject(aVar.a));
            if (aVarArrA == null) {
                return 0;
            }
            int iA = 0;
            for (C1353aq.a aVar2 : aVarArrA) {
                iA += C1363b.a(7, aVar2);
            }
            return iA;
        } catch (Throwable unused) {
            return 0;
        }
    }

    b a(long j, C1353aq.e.b bVar, C1650ls c1650ls, List<Throwable> list, int i) {
        Cursor cursorA;
        boolean z;
        C1353aq.e eVar = new C1353aq.e();
        eVar.c = j;
        eVar.d = bVar;
        b bVar2 = null;
        try {
            cursorA = a(j, C1947xc.a(bVar.d));
            try {
                if (cursorA != null) {
                    ArrayList arrayList = new ArrayList();
                    C1658m.a aVar = null;
                    while (true) {
                        z = true;
                        if (cursorA.moveToNext()) {
                            ContentValues contentValues = new ContentValues();
                            Fx.a(cursorA, contentValues);
                            C1353aq.e.a aVarA = a(contentValues, c1650ls, list);
                            if (aVarA != null) {
                                C1658m.a aVarB = b(contentValues);
                                if (aVar == null) {
                                    if (this.y < 0) {
                                        int iA = a(aVarB);
                                        this.y = iA;
                                        this.x += iA;
                                    }
                                    aVar = aVarB;
                                } else {
                                    if (!aVar.equals(aVarB)) {
                                        break;
                                    }
                                    break;
                                }
                                a(aVarA);
                                this.x += C1363b.a(3, aVarA);
                                if (!arrayList.isEmpty() || i != 0) {
                                    z = false;
                                }
                                if (!b(z)) {
                                    arrayList.add(aVarA);
                                }
                            }
                        }
                        z = false;
                        break;
                    }
                    if (arrayList.size() > 0) {
                        eVar.e = (C1353aq.e.a[]) arrayList.toArray(new C1353aq.e.a[arrayList.size()]);
                        bVar2 = new b(eVar, aVar, z);
                    }
                } else {
                    Ja ja = this.E;
                    StringBuilder sb = new StringBuilder();
                    sb.append("no reports cursor for session: ");
                    sb.append(eVar);
                    ja.b("protobuf_serialization_error", sb.toString());
                }
                C1818sd.a(cursorA);
            } catch (Throwable th) {
                th = th;
                try {
                    list.add(th);
                } finally {
                    C1818sd.a(cursorA);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorA = null;
        }
        return bVar2;
    }

    private void a(C1353aq.e.a aVar) {
        byte[] bArrA = this.A.a(aVar.g);
        byte[] bArr = aVar.g;
        if (bArr != bArrA) {
            aVar.l += d(bArr) - d(bArrA);
            aVar.g = bArrA;
        }
    }

    C1353aq.e.a a(ContentValues contentValues, C1650ls c1650ls, List<Throwable> list) {
        try {
            C1459ep c1459ep = new C1459ep(contentValues);
            return C1947xc.a(c1459ep.j).a(c1459ep, c1650ls);
        } catch (Throwable th) {
            list.add(th);
            return null;
        }
    }

    private Cursor a(long j, EnumC1952xh enumC1952xh) {
        return this.v.b(j, enumC1952xh);
    }
}
