package com.adcolony.sdk;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class z {
    static z c = new z(3, false);
    static z d = new z(3, true);
    static z e = new z(2, false);
    static z f = new z(2, true);
    static z g = new z(1, false);
    static z h = new z(1, true);
    static z i = new z(0, false);
    static z j = new z(0, true);
    private int a;
    private boolean b;

    static class a {
        StringBuilder a = new StringBuilder();

        a() {
        }

        a a(char c) {
            if (c != '\n') {
                this.a.append(c);
            }
            return this;
        }

        a a(String str) {
            this.a.append(str);
            return this;
        }

        a a(Object obj) {
            if (obj != null) {
                this.a.append(obj.toString());
            } else {
                this.a.append("null");
            }
            return this;
        }

        a a(double d) {
            s0.a(d, 2, this.a);
            return this;
        }

        a a(int i) {
            this.a.append(i);
            return this;
        }

        a a(boolean z) {
            this.a.append(z);
            return this;
        }

        void a(z zVar) {
            zVar.a(this.a.toString());
        }
    }

    z(int i2, boolean z) {
        this.a = i2;
        this.b = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        com.adcolony.sdk.a.c().o().a(this.a, str, this.b);
    }
}
