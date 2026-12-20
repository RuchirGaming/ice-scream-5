package com.inmobi.media;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsServiceConnection;

/* JADX INFO: compiled from: CustomTabHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class f {
    private static final String d = f.class.getSimpleName();
    public CustomTabsClient a;
    public CustomTabsServiceConnection b;
    public a c;

    /* JADX INFO: compiled from: CustomTabHelper.java */
    public interface a {
        void a();

        void a(int i);
    }

    public static void a(Context context, CustomTabsIntent customTabsIntent, Uri uri, h hVar) {
        String strA = g.a(context);
        try {
            try {
                if (strA == null) {
                    hVar.a(uri.toString());
                    return;
                }
                customTabsIntent.intent.setFlags(268435456);
                customTabsIntent.intent.setPackage(strA);
                customTabsIntent.launchUrl(context, uri);
            } catch (Exception unused) {
                gy.b(context, uri.toString());
            }
        } catch (Exception unused2) {
        }
    }

    public final void a(Context context) {
        String strA;
        if (this.a != null || context == null || (strA = g.a(context)) == null) {
            return;
        }
        CustomTabsServiceConnection customTabsServiceConnection = new CustomTabsServiceConnection() { // from class: com.inmobi.media.f.2
            @Override // androidx.browser.customtabs.CustomTabsServiceConnection
            public final void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
                f.this.a = customTabsClient;
                if (f.this.c != null) {
                    f.this.c.a();
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                f.this.a = null;
                if (f.this.c != null) {
                    a unused = f.this.c;
                }
            }

            @Override // android.content.ServiceConnection
            public final void onBindingDied(ComponentName componentName) {
                f.this.a = null;
                if (f.this.c != null) {
                    a unused = f.this.c;
                }
            }
        };
        this.b = customTabsServiceConnection;
        CustomTabsClient.bindCustomTabsService(context, strA, customTabsServiceConnection);
    }
}
