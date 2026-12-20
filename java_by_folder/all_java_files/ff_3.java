package com.inmobi.media;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ConfigNetworkClient.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class ff implements Runnable {
    private static final String a = ff.class.getSimpleName();
    private fg b;
    private a c;
    private final fg d;

    /* JADX INFO: compiled from: ConfigNetworkClient.java */
    public interface a {
        void a(fh.a aVar);

        void a(String str);
    }

    ff(a aVar, fg fgVar, fg fgVar2) {
        this.c = aVar;
        this.b = fgVar;
        this.d = fgVar2;
    }

    private void a(fg fgVar, Map<String, fh.a> map) {
        for (Map.Entry<String, fh.a> entry : map.entrySet()) {
            fh.a value = entry.getValue();
            String key = entry.getKey();
            if (!value.a()) {
                this.c.a(value);
                fgVar.c.remove(key);
            }
        }
    }

    private static fh a(fg fgVar) {
        return new fh(fgVar, new gk(fgVar).a(), SystemClock.elapsedRealtime() - SystemClock.elapsedRealtime());
    }

    private boolean a(fg fgVar, int i, Map<String, fh.a> map) throws InterruptedException {
        if (i > fgVar.a) {
            Iterator<Map.Entry<String, fa>> it = fgVar.c.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (map.containsKey(key)) {
                    this.c.a(map.get(key));
                }
            }
            return true;
        }
        Thread.sleep(fgVar.b * 1000);
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = 0;
        int i2 = 0;
        while (i2 <= this.b.a) {
            try {
                fh fhVarA = a(this.b);
                Map<String, fh.a> map = fhVarA.a;
                if (!(fhVarA.a() && this.d != null)) {
                    a(this.b, map);
                    if (this.b.c.isEmpty()) {
                        break;
                    }
                    i2++;
                    if (a(this.b, i2, map)) {
                        break;
                    }
                } else {
                    while (i <= this.d.a) {
                        fh fhVarA2 = a(this.d);
                        Map<String, fh.a> map2 = fhVarA2.a;
                        if (!fhVarA2.a()) {
                            a(this.d, map2);
                            if (this.d.c.isEmpty()) {
                                break;
                            }
                            i++;
                            if (a(this.d, i, map2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    this.c.a(this.d.b());
                    return;
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
        this.c.a(this.b.b());
    }
}
