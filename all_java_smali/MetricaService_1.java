package com.yandex.metrica;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Binder;
import android.os.IBinder;
import com.yandex.metrica.impl.ob.Ba;
import com.yandex.metrica.impl.ob.C1421dd;
import com.yandex.metrica.impl.ob.C1742pe;
import com.yandex.metrica.impl.ob.C1843tc;
import com.yandex.metrica.impl.ob.C1920wb;
import com.yandex.metrica.impl.ob.C1975ye;
import com.yandex.metrica.impl.ob.Gb;
import com.yandex.metrica.impl.ob.InterfaceC1606kb;
import com.yandex.metrica.impl.ob.Nx;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class MetricaService extends Service {
    private InterfaceC1606kb b;
    private c a = new k(this);
    private final IMetricaService.a c = new l(this);

    static class a extends Binder {
        a() {
        }
    }

    static class b extends Binder {
        b() {
        }
    }

    public interface c {
        void a(int i);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder aVar;
        String action = intent.getAction();
        if ("com.yandex.metrica.ACTION_BIND_TO_LOCAL_SERVER".equals(action)) {
            aVar = new b();
        } else {
            aVar = "com.yandex.metrica.ACTION_C_BG_L".equals(action) ? new a() : this.c;
        }
        this.b.b(intent);
        return aVar;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a(configuration);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Ba.a(getApplicationContext());
        a(getResources().getConfiguration());
        Nx.a(getApplicationContext());
        C1920wb c1920wb = new C1920wb(new Gb(getApplicationContext(), this.a));
        this.b = c1920wb;
        c1920wb.onCreate();
        Ba.g().a(new C1421dd(this.b));
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.b.onDestroy();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        super.onRebind(intent);
        this.b.a(intent);
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        this.b.a(intent, i);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        this.b.a(intent, i, i2);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        this.b.c(intent);
        String action = intent.getAction();
        if ("com.yandex.metrica.ACTION_BIND_TO_LOCAL_SERVER".equals(action)) {
            return false;
        }
        return "com.yandex.metrica.ACTION_C_BG_L".equals(action) || !a(intent);
    }

    private void a(Configuration configuration) {
        C1742pe.a().b(new C1975ye(C1843tc.a(configuration.locale)));
    }

    private boolean a(Intent intent) {
        return intent == null || intent.getData() == null;
    }
}
