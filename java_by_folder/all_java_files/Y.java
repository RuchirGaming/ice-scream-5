package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Y extends ResultReceiver {
    private final a a;

    public interface a {
        void a(int i, Bundle bundle);
    }

    public Y(Handler handler, a aVar) {
        super(handler);
        this.a = aVar;
    }

    public static void a(ResultReceiver resultReceiver, G g) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            g.a(bundle);
            resultReceiver.send(1, bundle);
        }
    }

    @Override // android.os.ResultReceiver
    protected void onReceiveResult(int i, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.setClassLoader(Xw.class.getClassLoader());
        this.a.a(i, bundle);
    }

    public static void a(ResultReceiver resultReceiver, Tt tt, G g) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            tt.b(bundle);
            if (g != null) {
                g.a(bundle);
            }
            resultReceiver.send(2, bundle);
        }
    }
}
