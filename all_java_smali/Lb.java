package com.yandex.metrica.impl.ob;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Lb implements Mb {
    private final C1736oy<String, Integer> a = new C1736oy<>();
    private final Map<b, a> b = new LinkedHashMap();
    private final Map<b, a> c = new LinkedHashMap();

    interface a {
        boolean a(Intent intent, Lb lb);
    }

    interface b {
        void a();
    }

    private void e(Intent intent) {
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            this.a.a(action, Integer.valueOf(d(intent)));
        }
        a(intent, this.b);
    }

    private void f(Intent intent) {
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            this.a.b(action, Integer.valueOf(d(intent)));
        }
        a(intent, this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(Intent intent) {
        return h(intent) && d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(Intent intent) {
        if (b(intent.getAction())) {
            return !a(d(intent));
        }
        return false;
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void c(Intent intent) {
        if (intent != null) {
            f(intent);
        }
    }

    public void d(b bVar) {
        this.b.put(bVar, new Hb(this));
    }

    private boolean d() {
        return c() == 1;
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void b(Intent intent) {
        if (intent != null) {
            e(intent);
        }
    }

    public void c(b bVar) {
        this.c.put(bVar, a());
    }

    private int c() {
        Collection<Integer> collectionB = b();
        int i = 0;
        if (!C1818sd.b(collectionB)) {
            Iterator<Integer> it = collectionB.iterator();
            while (it.hasNext()) {
                if (!a(it.next().intValue())) {
                    i++;
                }
            }
        }
        return i;
    }

    private int d(Intent intent) {
        Uri data = intent.getData();
        if (data != null && data.getPath().equals("/client")) {
            try {
                return Integer.parseInt(data.getQueryParameter("pid"));
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    public void b(b bVar) {
        this.b.put(bVar, a());
    }

    private boolean b(String str) {
        return "com.yandex.metrica.IMetricaService".equals(str);
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void a(Intent intent) {
        if (intent != null) {
            e(intent);
        }
    }

    private void a(Intent intent, Map<b, a> map) {
        for (Map.Entry<b, a> entry : map.entrySet()) {
            if (entry.getValue().a(intent, this)) {
                entry.getKey().a();
            }
        }
    }

    private Collection<Integer> b() {
        return this.a.a("com.yandex.metrica.IMetricaService");
    }

    public void e(b bVar) {
        this.b.put(bVar, new Ib(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        return c() == 0;
    }

    public void a(b bVar) {
        this.c.put(bVar, new Jb(this));
    }

    private a a() {
        return new Kb(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        return "com.yandex.metrica.ACTION_C_BG_L".equals(str);
    }

    private boolean a(int i) {
        return i == Process.myPid();
    }
}
