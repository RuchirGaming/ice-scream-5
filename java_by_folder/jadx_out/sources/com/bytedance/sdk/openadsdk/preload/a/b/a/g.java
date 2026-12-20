package com.bytedance.sdk.openadsdk.preload.a.b.a;

import com.bytedance.sdk.openadsdk.preload.a.q;
import com.bytedance.sdk.openadsdk.preload.a.t;
import com.bytedance.sdk.openadsdk.preload.a.v;
import com.bytedance.sdk.openadsdk.preload.a.w;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: MapTypeAdapterFactory.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class g implements w {
    final boolean a;
    private final com.bytedance.sdk.openadsdk.preload.a.b.c b;

    public g(com.bytedance.sdk.openadsdk.preload.a.b.c cVar, boolean z) {
        this.b = cVar;
        this.a = z;
    }

    @Override // com.bytedance.sdk.openadsdk.preload.a.w
    public <T> v<T> a(com.bytedance.sdk.openadsdk.preload.a.f fVar, com.bytedance.sdk.openadsdk.preload.a.c.a<T> aVar) {
        Type typeB = aVar.b();
        if (!Map.class.isAssignableFrom(aVar.a())) {
            return null;
        }
        Type[] typeArrB = com.bytedance.sdk.openadsdk.preload.a.b.b.b(typeB, com.bytedance.sdk.openadsdk.preload.a.b.b.e(typeB));
        return new a(fVar, typeArrB[0], a(fVar, typeArrB[0]), typeArrB[1], fVar.a((com.bytedance.sdk.openadsdk.preload.a.c.a) com.bytedance.sdk.openadsdk.preload.a.c.a.a(typeArrB[1])), this.b.a(aVar));
    }

    private v<?> a(com.bytedance.sdk.openadsdk.preload.a.f fVar, Type type) {
        if (type == Boolean.TYPE || type == Boolean.class) {
            return n.f;
        }
        return fVar.a((com.bytedance.sdk.openadsdk.preload.a.c.a) com.bytedance.sdk.openadsdk.preload.a.c.a.a(type));
    }

    /* JADX INFO: compiled from: MapTypeAdapterFactory.java */
    private final class a<K, V> extends v<Map<K, V>> {
        private final v<K> b;
        private final v<V> c;
        private final com.bytedance.sdk.openadsdk.preload.a.b.i<? extends Map<K, V>> d;

        public a(com.bytedance.sdk.openadsdk.preload.a.f fVar, Type type, v<K> vVar, Type type2, v<V> vVar2, com.bytedance.sdk.openadsdk.preload.a.b.i<? extends Map<K, V>> iVar) {
            this.b = new m(fVar, vVar, type);
            this.c = new m(fVar, vVar2, type2);
            this.d = iVar;
        }

        @Override // com.bytedance.sdk.openadsdk.preload.a.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<K, V> b(com.bytedance.sdk.openadsdk.preload.a.d.a aVar) throws IOException {
            com.bytedance.sdk.openadsdk.preload.a.d.b bVarF = aVar.f();
            if (bVarF == com.bytedance.sdk.openadsdk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            Map<K, V> mapA = this.d.a();
            if (bVarF == com.bytedance.sdk.openadsdk.preload.a.d.b.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.e()) {
                    aVar.a();
                    K kB = this.b.b(aVar);
                    if (mapA.put(kB, this.c.b(aVar)) != null) {
                        throw new t("duplicate key: " + kB);
                    }
                    aVar.b();
                }
                aVar.b();
            } else {
                aVar.c();
                while (aVar.e()) {
                    com.bytedance.sdk.openadsdk.preload.a.b.f.a.a(aVar);
                    K kB2 = this.b.b(aVar);
                    if (mapA.put(kB2, this.c.b(aVar)) != null) {
                        throw new t("duplicate key: " + kB2);
                    }
                }
                aVar.d();
            }
            return mapA;
        }

        @Override // com.bytedance.sdk.openadsdk.preload.a.v
        public void a(com.bytedance.sdk.openadsdk.preload.a.d.c cVar, Map<K, V> map) throws IOException {
            if (map == null) {
                cVar.f();
                return;
            }
            if (!g.this.a) {
                cVar.d();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.a(String.valueOf(entry.getKey()));
                    this.c.a(cVar, entry.getValue());
                }
                cVar.e();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                com.bytedance.sdk.openadsdk.preload.a.l lVarA = this.b.a(entry2.getKey());
                arrayList.add(lVarA);
                arrayList2.add(entry2.getValue());
                z |= lVarA.g() || lVarA.h();
            }
            if (z) {
                cVar.b();
                int size = arrayList.size();
                while (i < size) {
                    cVar.b();
                    com.bytedance.sdk.openadsdk.preload.a.b.l.a((com.bytedance.sdk.openadsdk.preload.a.l) arrayList.get(i), cVar);
                    this.c.a(cVar, (V) arrayList2.get(i));
                    cVar.c();
                    i++;
                }
                cVar.c();
                return;
            }
            cVar.d();
            int size2 = arrayList.size();
            while (i < size2) {
                cVar.a(a((com.bytedance.sdk.openadsdk.preload.a.l) arrayList.get(i)));
                this.c.a(cVar, (V) arrayList2.get(i));
                i++;
            }
            cVar.e();
        }

        private String a(com.bytedance.sdk.openadsdk.preload.a.l lVar) {
            if (lVar.i()) {
                q qVarM = lVar.m();
                if (qVarM.o()) {
                    return String.valueOf(qVarM.a());
                }
                if (qVarM.n()) {
                    return Boolean.toString(qVarM.f());
                }
                if (qVarM.p()) {
                    return qVarM.b();
                }
                throw new AssertionError();
            }
            if (lVar.j()) {
                return "null";
            }
            throw new AssertionError();
        }
    }
}
