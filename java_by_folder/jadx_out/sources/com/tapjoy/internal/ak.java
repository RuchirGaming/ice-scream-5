package com.tapjoy.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ak {

    public static final class a<K, V> implements an<K, V> {
        private final al<K, V> a;

        public a(al<K, V> alVar) {
            this.a = alVar;
        }

        @Override // com.tapjoy.internal.ai
        public final V a(K k) {
            aj<V> ajVarA;
            V vA;
            synchronized (this.a) {
                ajVarA = this.a.a((Object) k, false);
            }
            if (ajVarA == null) {
                return null;
            }
            synchronized (ajVarA) {
                vA = ajVarA.a();
            }
            return vA;
        }

        @Override // com.tapjoy.internal.ai
        public final void a(K k, V v) {
            aj<V> ajVarA;
            synchronized (this.a) {
                ajVarA = this.a.a((Object) k, true);
            }
            synchronized (ajVarA) {
                ajVarA.a(v);
            }
        }
    }
}
