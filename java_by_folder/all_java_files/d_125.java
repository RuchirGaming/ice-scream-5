package com.fyber.inneractive.sdk.config.a.a;

import com.fyber.inneractive.sdk.config.a.k;
import com.fyber.inneractive.sdk.config.a.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class d extends p {
    public String a;
    public List<com.fyber.inneractive.sdk.config.a.b> b = new ArrayList();
    public Map<String, k> d = new HashMap();

    public abstract d c();

    public d(String str) {
        this.a = str;
    }

    @Override // com.fyber.inneractive.sdk.config.a.p, com.fyber.inneractive.sdk.config.a.n
    public final String b(String str) {
        return a(str, (String) null);
    }

    @Override // com.fyber.inneractive.sdk.config.a.p, com.fyber.inneractive.sdk.config.a.n
    public final int a(String str, int i) {
        Integer numC = c(str);
        return numC != null ? numC.intValue() : i;
    }

    @Override // com.fyber.inneractive.sdk.config.a.p, com.fyber.inneractive.sdk.config.a.n
    public final double a(String str, double d) {
        Double dE = e(str);
        return dE != null ? dE.doubleValue() : d;
    }

    @Override // com.fyber.inneractive.sdk.config.a.p, com.fyber.inneractive.sdk.config.a.n
    public final boolean a(String str, boolean z) {
        Boolean boolD = d(str);
        return boolD != null ? boolD.booleanValue() : z;
    }

    public String toString() {
        return String.format("id: %s, params: %s exp: %s", this.a, this.c, this.b);
    }

    protected final void a(d dVar) {
        dVar.a = this.a;
        dVar.c = this.c;
        dVar.b = new ArrayList(this.b);
        dVar.d = new HashMap(this.d);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // com.fyber.inneractive.sdk.config.a.p, com.fyber.inneractive.sdk.config.a.n
    public final String a(String str, String str2) {
        String strB;
        Iterator<String> it = this.d.keySet().iterator();
        while (it.hasNext()) {
            strB = this.d.get(it.next()).b(str);
            if (strB != null) {
                if (strB == null) {
                    return super.a(str, str2);
                }
                return strB;
            }
        }
        strB = null;
        if (strB == null) {
            return super.a(str, str2);
        }
        return strB;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // com.fyber.inneractive.sdk.config.a.p, com.fyber.inneractive.sdk.config.a.n
    public final Integer c(String str) {
        Integer numC;
        Iterator<String> it = this.d.keySet().iterator();
        while (it.hasNext()) {
            numC = this.d.get(it.next()).c(str);
            if (numC != null) {
                if (numC == null) {
                    return super.c(str);
                }
                return numC;
            }
        }
        numC = null;
        if (numC == null) {
            return super.c(str);
        }
        return numC;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // com.fyber.inneractive.sdk.config.a.p, com.fyber.inneractive.sdk.config.a.n
    public final Double e(String str) {
        Double dE;
        Iterator<String> it = this.d.keySet().iterator();
        while (it.hasNext()) {
            dE = this.d.get(it.next()).e(str);
            if (dE != null) {
                if (dE == null) {
                    return super.e(str);
                }
                return dE;
            }
        }
        dE = null;
        if (dE == null) {
            return super.e(str);
        }
        return dE;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // com.fyber.inneractive.sdk.config.a.p, com.fyber.inneractive.sdk.config.a.n
    public final Boolean d(String str) {
        Boolean boolD;
        Iterator<String> it = this.d.keySet().iterator();
        while (it.hasNext()) {
            boolD = this.d.get(it.next()).d(str);
            if (boolD != null) {
                if (boolD == null) {
                    return super.d(str);
                }
                return boolD;
            }
        }
        boolD = null;
        if (boolD == null) {
            return super.d(str);
        }
        return boolD;
    }
}
