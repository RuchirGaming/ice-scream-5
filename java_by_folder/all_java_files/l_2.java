package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class l extends com.my.target.b<bs> {

    static class a implements com.my.target.b.a<bs> {
        private final int duration;

        a(int i) {
            this.duration = i;
        }

        @Override // com.my.target.b.a
        public boolean a() {
            return false;
        }

        @Override // com.my.target.b.a
        public c<bs> b() {
            return m.a(this.duration);
        }

        @Override // com.my.target.b.a
        public d<bs> c() {
            return null;
        }

        @Override // com.my.target.b.a
        public e d() {
            return n.b(this.duration);
        }
    }

    public interface b extends com.my.target.b.InterfaceC0165b {
    }

    private l(com.my.target.a aVar, int i) {
        super(new a(i), aVar);
    }

    public static com.my.target.b<bs> a(com.my.target.a aVar, int i) {
        return new l(aVar, i);
    }
}
