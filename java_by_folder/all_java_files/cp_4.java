package com.google.android.play.core.assetpacks;

import android.content.Intent;
import android.os.Bundle;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class cp {
    private static final com.google.android.play.core.internal.ag a = new com.google.android.play.core.internal.ag("ExtractorSessionStoreView");
    private final bb b;
    private final com.google.android.play.core.internal.ck<w> c;
    private final bz d;
    private final com.google.android.play.core.internal.ck<Executor> e;
    private final Map<Integer, cm> f = new HashMap();
    private final ReentrantLock g = new ReentrantLock();

    cp(bb bbVar, com.google.android.play.core.internal.ck<w> ckVar, bz bzVar, com.google.android.play.core.internal.ck<Executor> ckVar2) {
        this.b = bbVar;
        this.c = ckVar;
        this.d = bzVar;
        this.e = ckVar2;
    }

    private final Map<String, cm> q(final List<String> list) {
        return (Map) r(new co(this, list) { // from class: com.google.android.play.core.assetpacks.cf
            private final cp a;
            private final List b;

            {
                this.a = this;
                this.b = list;
            }

            @Override // com.google.android.play.core.assetpacks.co
            public final Object a() {
                return this.a.j(this.b);
            }
        });
    }

    private final <T> T r(co<T> coVar) {
        try {
            a();
            return coVar.a();
        } finally {
            b();
        }
    }

    private final cm s(int i) {
        Map<Integer, cm> map = this.f;
        Integer numValueOf = Integer.valueOf(i);
        cm cmVar = map.get(numValueOf);
        if (cmVar != null) {
            return cmVar;
        }
        throw new bv(String.format("Could not find session %d while trying to get it", numValueOf), i);
    }

    private static String t(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            throw new bv("Session without pack received.");
        }
        return stringArrayList.get(0);
    }

    private static <T> List<T> u(List<T> list) {
        return list == null ? Collections.emptyList() : list;
    }

    final void a() {
        this.g.lock();
    }

    final void b() {
        this.g.unlock();
    }

    final Map<Integer, cm> c() {
        return this.f;
    }

    final boolean d(final Bundle bundle) {
        return ((Boolean) r(new co(this, bundle) { // from class: com.google.android.play.core.assetpacks.cc
            private final cp a;
            private final Bundle b;

            {
                this.a = this;
                this.b = bundle;
            }

            @Override // com.google.android.play.core.assetpacks.co
            public final Object a() {
                return this.a.l(this.b);
            }
        })).booleanValue();
    }

    final boolean e(final Bundle bundle) {
        return ((Boolean) r(new co(this, bundle) { // from class: com.google.android.play.core.assetpacks.cd
            private final cp a;
            private final Bundle b;

            {
                this.a = this;
                this.b = bundle;
            }

            @Override // com.google.android.play.core.assetpacks.co
            public final Object a() {
                return this.a.k(this.b);
            }
        })).booleanValue();
    }

    final void f(final String str, final int i, final long j) {
        r(new co(this, str, i, j) { // from class: com.google.android.play.core.assetpacks.ce
            private final cp a;
            private final String b;
            private final int c;
            private final long d;

            {
                this.a = this;
                this.b = str;
                this.c = i;
                this.d = j;
            }

            @Override // com.google.android.play.core.assetpacks.co
            public final Object a() {
                this.a.m(this.b, this.c, this.d);
                return null;
            }
        });
    }

    final void g(final int i) {
        r(new co(this, i) { // from class: com.google.android.play.core.assetpacks.ch
            private final cp a;
            private final int b;

            {
                this.a = this;
                this.b = i;
            }

            @Override // com.google.android.play.core.assetpacks.co
            public final Object a() {
                this.a.o(this.b);
                return null;
            }
        });
    }

    final Map<String, Integer> h(final List<String> list) {
        return (Map) r(new co(this, list) { // from class: com.google.android.play.core.assetpacks.ci
            private final cp a;
            private final List b;

            {
                this.a = this;
                this.b = list;
            }

            @Override // com.google.android.play.core.assetpacks.co
            public final Object a() {
                return this.a.i(this.b);
            }
        });
    }

    final /* synthetic */ Map i(List list) {
        int i;
        Map<String, cm> mapQ = q(list);
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            final cm cmVar = mapQ.get(str);
            if (cmVar == null) {
                i = 8;
            } else {
                if (db.f(cmVar.c.c)) {
                    try {
                        cmVar.c.c = 6;
                        this.e.a().execute(new Runnable(this, cmVar) { // from class: com.google.android.play.core.assetpacks.cj
                            private final cp a;
                            private final cm b;

                            {
                                this.a = this;
                                this.b = cmVar;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.g(this.b.a);
                            }
                        });
                        this.d.a(str);
                    } catch (bv unused) {
                        a.d("Session %d with pack %s does not exist, no need to cancel.", Integer.valueOf(cmVar.a), str);
                    }
                }
                i = cmVar.c.c;
            }
            map.put(str, Integer.valueOf(i));
        }
        return map;
    }

    final /* synthetic */ Map j(List list) {
        HashMap map = new HashMap();
        for (cm cmVar : this.f.values()) {
            String str = cmVar.c.a;
            if (list.contains(str)) {
                cm cmVar2 = (cm) map.get(str);
                if ((cmVar2 == null ? -1 : cmVar2.a) < cmVar.a) {
                    map.put(str, cmVar);
                }
            }
        }
        return map;
    }

    final /* synthetic */ Boolean k(Bundle bundle) {
        boolean z;
        int i = bundle.getInt(TapjoyConstants.TJC_SESSION_ID);
        if (i == 0) {
            return true;
        }
        Map<Integer, cm> map = this.f;
        Integer numValueOf = Integer.valueOf(i);
        if (!map.containsKey(numValueOf)) {
            return true;
        }
        cm cmVar = this.f.get(numValueOf);
        if (cmVar.c.c == 6) {
            z = false;
        } else {
            z = !db.i(cmVar.c.c, bundle.getInt(com.google.android.play.core.internal.i.e("status", t(bundle))));
        }
        return Boolean.valueOf(z);
    }

    final /* synthetic */ Boolean l(Bundle bundle) {
        int i = bundle.getInt(TapjoyConstants.TJC_SESSION_ID);
        if (i == 0) {
            return false;
        }
        Map<Integer, cm> map = this.f;
        Integer numValueOf = Integer.valueOf(i);
        boolean z = true;
        if (map.containsKey(numValueOf)) {
            cm cmVarS = s(i);
            int i2 = bundle.getInt(com.google.android.play.core.internal.i.e("status", cmVarS.c.a));
            if (db.i(cmVarS.c.c, i2)) {
                a.a("Found stale update for session %s with status %d.", numValueOf, Integer.valueOf(cmVarS.c.c));
                cl clVar = cmVarS.c;
                String str = clVar.a;
                int i3 = clVar.c;
                if (i3 == 4) {
                    this.c.a().f(i, str);
                } else if (i3 == 5) {
                    this.c.a().g(i);
                } else if (i3 == 6) {
                    this.c.a().b(Arrays.asList(str));
                }
            } else {
                cmVarS.c.c = i2;
                if (db.g(i2)) {
                    g(i);
                    this.d.a(cmVarS.c.a);
                } else {
                    for (cn cnVar : cmVarS.c.e) {
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList(com.google.android.play.core.internal.i.f("chunk_intents", cmVarS.c.a, cnVar.a));
                        if (parcelableArrayList != null) {
                            for (int i4 = 0; i4 < parcelableArrayList.size(); i4++) {
                                if (parcelableArrayList.get(i4) != null && ((Intent) parcelableArrayList.get(i4)).getData() != null) {
                                    cnVar.d.get(i4).a = true;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            String strT = t(bundle);
            long j = bundle.getLong(com.google.android.play.core.internal.i.e("pack_version", strT));
            int i5 = bundle.getInt(com.google.android.play.core.internal.i.e("status", strT));
            long j2 = bundle.getLong(com.google.android.play.core.internal.i.e("total_bytes_to_download", strT));
            ArrayList<String> stringArrayList = bundle.getStringArrayList(com.google.android.play.core.internal.i.e("slice_ids", strT));
            ArrayList arrayList = new ArrayList();
            for (String str2 : u(stringArrayList)) {
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(com.google.android.play.core.internal.i.f("chunk_intents", strT, str2));
                ArrayList arrayList2 = new ArrayList();
                Iterator it = u(parcelableArrayList2).iterator();
                while (it.hasNext()) {
                    if (((Intent) it.next()) == null) {
                        z = false;
                    }
                    arrayList2.add(new ck(z));
                    z = true;
                }
                String string = bundle.getString(com.google.android.play.core.internal.i.f("uncompressed_hash_sha256", strT, str2));
                long j3 = bundle.getLong(com.google.android.play.core.internal.i.f("uncompressed_size", strT, str2));
                int i6 = bundle.getInt(com.google.android.play.core.internal.i.f("patch_format", strT, str2), 0);
                arrayList.add(i6 != 0 ? new cn(str2, string, j3, arrayList2, 0, i6) : new cn(str2, string, j3, arrayList2, bundle.getInt(com.google.android.play.core.internal.i.f("compression_format", strT, str2), 0), 0));
                z = true;
            }
            this.f.put(Integer.valueOf(i), new cm(i, bundle.getInt("app_version_code"), new cl(strT, j, i5, j2, arrayList)));
        }
        return true;
    }

    final /* synthetic */ void m(String str, int i, long j) {
        cm cmVar = q(Arrays.asList(str)).get(str);
        if (cmVar == null || db.g(cmVar.c.c)) {
            a.b(String.format("Could not find pack %s while trying to complete it", str), new Object[0]);
        }
        this.b.B(str, i, j);
        cmVar.c.c = 4;
    }

    final /* synthetic */ void n(int i) {
        s(i).c.c = 5;
    }

    final /* synthetic */ void o(int i) {
        cm cmVarS = s(i);
        if (!db.g(cmVarS.c.c)) {
            throw new bv(String.format("Could not safely delete session %d because it is not in a terminal state.", Integer.valueOf(i)), i);
        }
        bb bbVar = this.b;
        cl clVar = cmVarS.c;
        bbVar.B(clVar.a, cmVarS.b, clVar.b);
        cl clVar2 = cmVarS.c;
        int i2 = clVar2.c;
        if (i2 == 5 || i2 == 6) {
            this.b.C(clVar2.a, cmVarS.b, clVar2.b);
        }
    }

    final void p(final int i) {
        r(new co(this, i) { // from class: com.google.android.play.core.assetpacks.cg
            private final cp a;
            private final int b;

            {
                this.a = this;
                this.b = i;
            }

            @Override // com.google.android.play.core.assetpacks.co
            public final Object a() {
                this.a.n(this.b);
                return null;
            }
        });
    }
}
