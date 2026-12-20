package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.TapjoyConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gc {
    private static final gc b;
    private static gc c;
    public final ga a = new ga();
    private Context d;

    static {
        gc gcVar = new gc();
        b = gcVar;
        c = gcVar;
    }

    public static gc a() {
        return c;
    }

    public static ga b() {
        return c.a;
    }

    gc() {
    }

    public final synchronized void a(Context context) {
        if (context != null) {
            if (this.d == null) {
                this.d = context;
                SharedPreferences sharedPreferencesC = c();
                String string = c().getString(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS, null);
                if (string != null) {
                    try {
                        bi biVarB = bi.b(string);
                        try {
                            Map<String, Object> mapD = biVarB.d();
                            biVarB.close();
                            this.a.a((Map) mapD);
                        } catch (Throwable th) {
                            biVarB.close();
                            throw th;
                        }
                    } catch (Exception unused) {
                        sharedPreferencesC.edit().remove(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS).apply();
                    }
                }
                Observer observer = new Observer() { // from class: com.tapjoy.internal.gc.1
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        Object objCast;
                        gh.a(gc.this.a.a("usage_tracking_enabled", false));
                        Iterator<gl.a> it = gc.this.a.b.iterator();
                        while (it.hasNext()) {
                            Object objA = it.next().a("usage_tracking_exclude");
                            if (objA != null && List.class.isInstance(objA)) {
                                objCast = List.class.cast(objA);
                                gh.a((Collection<String>) objCast);
                            }
                        }
                        objCast = null;
                        gh.a((Collection<String>) objCast);
                    }
                };
                this.a.addObserver(observer);
                observer.update(this.a, null);
            }
        }
    }

    public final SharedPreferences c() {
        return this.d.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
    }
}
