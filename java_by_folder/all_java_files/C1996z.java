package com.yandex.metrica.impl.ob;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1996z implements Te {
    public static final a.EnumC0200a a = a.EnumC0200a.UNKNOWN;
    private final Context b;
    private final Gy c;
    private volatile a d;
    private final List<b> e = new ArrayList();
    private final BroadcastReceiver f = new C1970y(this);

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z$a */
    public static class a {
        public final Integer a;
        public final EnumC0200a b;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z$a$a, reason: collision with other inner class name */
        public enum EnumC0200a {
            UNKNOWN(-1),
            NONE(0),
            USB(1),
            WIRELESS(2),
            AC(3);

            private final int g;

            EnumC0200a(int i) {
                this.g = i;
            }

            public static EnumC0200a a(Integer num) {
                if (num != null) {
                    for (EnumC0200a enumC0200a : values()) {
                        if (enumC0200a.getId() == num.intValue()) {
                            return enumC0200a;
                        }
                    }
                }
                return UNKNOWN;
            }

            public int getId() {
                return this.g;
            }
        }

        public a(Integer num, EnumC0200a enumC0200a) {
            this.a = num;
            this.b = enumC0200a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z$b */
    public interface b {
        void a(a.EnumC0200a enumC0200a);
    }

    public C1996z(Context context, Gy gy) {
        this.b = context;
        this.c = gy;
    }

    private synchronized a d() {
        return a(this.b.registerReceiver(this.f, new IntentFilter("android.intent.action.BATTERY_CHANGED")));
    }

    private synchronized void e() {
        this.b.unregisterReceiver(this.f);
    }

    public void c() {
        this.d = d();
    }

    @Override // com.yandex.metrica.impl.ob.Te
    public void destroy() {
        this.d = null;
        e();
    }

    private a.EnumC0200a c(Intent intent) {
        int intExtra = intent.getIntExtra("plugged", -1);
        a.EnumC0200a enumC0200a = a.EnumC0200a.NONE;
        if (intExtra == 1) {
            return a.EnumC0200a.AC;
        }
        if (intExtra != 2) {
            return intExtra != 4 ? enumC0200a : a.EnumC0200a.WIRELESS;
        }
        return a.EnumC0200a.USB;
    }

    public a.EnumC0200a b() {
        a aVar = this.d;
        return aVar == null ? a.EnumC0200a.UNKNOWN : aVar.b;
    }

    public synchronized void b(b bVar) {
        this.e.remove(bVar);
    }

    private Integer b(Intent intent) {
        int intExtra = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra <= 0 || intExtra2 <= 0) {
            return null;
        }
        return Integer.valueOf((intExtra * 100) / intExtra2);
    }

    public Integer a() {
        a aVar = this.d;
        if (aVar == null) {
            return null;
        }
        return aVar.a;
    }

    public synchronized void a(b bVar) {
        this.e.add(bVar);
        bVar.a(b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(a.EnumC0200a enumC0200a) {
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a(enumC0200a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a a(Intent intent) {
        Integer numB;
        a.EnumC0200a enumC0200aC;
        a.EnumC0200a enumC0200a = a;
        if (intent != null) {
            numB = b(intent);
            enumC0200aC = c(intent);
        } else {
            numB = null;
            enumC0200aC = enumC0200a;
        }
        return new a(numB, enumC0200aC);
    }
}
