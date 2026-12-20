package com.yandex.mobile.ads;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.Window;
import android.widget.RelativeLayout;
import com.yandex.mobile.ads.impl.k;
import com.yandex.mobile.ads.impl.m;
import com.yandex.mobile.ads.impl.p;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class AdActivity extends Activity {
    public static final String a = AdActivity.class.getCanonicalName();
    private RelativeLayout b;
    private k c;

    @Override // android.app.Activity
    protected final void onCreate(Bundle bundle) {
        k kVarA;
        super.onCreate(bundle);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.b = relativeLayout;
        Intent intent = getIntent();
        if (intent != null) {
            Window window = getWindow();
            kVarA = m.a().a(this, relativeLayout, new p(this, a(intent)), intent, window);
        } else {
            kVarA = null;
        }
        this.c = kVarA;
        if (kVarA != null) {
            kVarA.a();
            this.c.b();
            setContentView(this.b);
            return;
        }
        finish();
    }

    private static ResultReceiver a(Intent intent) {
        try {
            return (ResultReceiver) intent.getParcelableExtra("extra_receiver");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.app.Activity
    protected final void onDestroy() {
        k kVar = this.c;
        if (kVar != null) {
            kVar.d();
            this.c.g();
        }
        RelativeLayout relativeLayout = this.b;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected final void onPause() {
        k kVar = this.c;
        if (kVar != null) {
            kVar.f();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected final void onResume() {
        super.onResume();
        k kVar = this.c;
        if (kVar != null) {
            kVar.e();
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        k kVar = this.c;
        if (kVar == null || kVar.c()) {
            super.onBackPressed();
        }
    }
}
