package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsIntent;

/* JADX INFO: compiled from: ChromeTabManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cb implements Application.ActivityLifecycleCallbacks, f.a {
    private final f a;
    private String b;
    private Context c;
    private h d;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    public cb(String str, Context context, h hVar) {
        this.b = str;
        f fVar = new f();
        this.a = fVar;
        fVar.c = this;
        this.c = context.getApplicationContext();
        this.d = hVar;
        gu.a(context, this);
    }

    public final void b() {
        this.a.a(this.c);
    }

    @Override // com.inmobi.media.f.a
    public final void a() {
        Uri uri = Uri.parse(this.b);
        f fVar = this.a;
        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder(fVar.a == null ? null : fVar.a.newSession(new CustomTabsCallback() { // from class: com.inmobi.media.f.1
            public AnonymousClass1() {
            }

            @Override // androidx.browser.customtabs.CustomTabsCallback
            public final void onNavigationEvent(int i, Bundle bundle) {
                super.onNavigationEvent(i, bundle);
                String unused = f.d;
                if (f.this.c != null) {
                    f.this.c.a(i);
                }
            }
        }));
        builder.enableUrlBarHiding();
        f.a(this.c, builder.build(), uri, this.d);
    }

    @Override // com.inmobi.media.f.a
    public final void a(int i) {
        if (i == 5) {
            this.d.e();
        } else {
            if (i != 6) {
                return;
            }
            this.d.f();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        f fVar = this.a;
        Context context = this.c;
        if (fVar.b != null) {
            context.unbindService(fVar.b);
            fVar.a = null;
            fVar.b = null;
        }
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
    }
}
