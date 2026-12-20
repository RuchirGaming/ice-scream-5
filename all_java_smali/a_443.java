package com.bytedance.sdk.openadsdk.multipro.c;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.d.f;
import com.bytedance.sdk.openadsdk.d.g;
import com.bytedance.sdk.openadsdk.d.h;
import com.bytedance.sdk.openadsdk.d.m;
import com.bytedance.sdk.openadsdk.d.o;
import com.bytedance.sdk.openadsdk.d.p;
import com.bytedance.sdk.openadsdk.multipro.e;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdEventProviderImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a implements com.bytedance.sdk.openadsdk.multipro.a {
    private Context a;

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Uri a(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public String a() {
        return "t_event_ad_event";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void b() {
    }

    private static ContentResolver f() {
        try {
            if (n.a() != null) {
                return n.a().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void c() {
        if (n.a() == null) {
            return;
        }
        try {
            ContentResolver contentResolverF = f();
            if (contentResolverF != null) {
                contentResolverF.getType(Uri.parse(g() + "adEventStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(boolean z) {
        if (n.a() == null) {
            return;
        }
        try {
            ContentResolver contentResolverF = f();
            if (contentResolverF != null) {
                contentResolverF.getType(Uri.parse(g() + "logStatusStart" + ("?isRealTime=" + String.valueOf(z))));
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        q.b("AdEventProviderImpl", "dispatch event");
        try {
            ContentResolver contentResolverF = f();
            if (contentResolverF != null) {
                contentResolverF.getType(Uri.parse(g() + "adEventDispatch?event=" + com.bytedance.sdk.openadsdk.multipro.c.a(str)));
            }
        } catch (Throwable th) {
            q.e("AdEventProviderImpl", "dispatch event Throwable:" + th.toString());
        }
    }

    public static void a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(com.bytedance.sdk.openadsdk.multipro.c.a(it.next()));
                sb.append(",");
            }
            String str = "?track=" + String.valueOf(com.bytedance.sdk.openadsdk.multipro.c.a(sb.toString()));
            ContentResolver contentResolverF = f();
            if (contentResolverF != null) {
                contentResolverF.getType(Uri.parse(g() + "trackUrl" + str));
            }
        } catch (Throwable unused) {
        }
    }

    public static void d() {
        try {
            ContentResolver contentResolverF = f();
            if (contentResolverF != null) {
                contentResolverF.getType(Uri.parse(g() + "trackFailed"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void e() {
        try {
            ContentResolver contentResolverF = f();
            if (contentResolverF != null) {
                contentResolverF.getType(Uri.parse(g() + "logStatusInit"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverF = f();
            if (contentResolverF != null) {
                contentResolverF.getType(Uri.parse(g() + "logStatusUpload?event=" + com.bytedance.sdk.openadsdk.multipro.c.a(str)));
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverF = f();
            if (contentResolverF != null) {
                contentResolverF.getType(Uri.parse(g() + "logStatusDispatch" + ("?event=" + com.bytedance.sdk.openadsdk.multipro.c.a(str) + "&isRealTime=" + String.valueOf(z))));
            }
        } catch (Throwable unused) {
        }
    }

    private static String g() {
        return e.b + "/t_event_ad_event/";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void a(Context context) {
        this.a = context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public String a(Uri uri) {
        String str = uri.getPath().split("/")[2];
        if ("adEventStart".equals(str)) {
            q.b("AdEventProviderImpl", "====ad event function will be start====");
            b.a().a();
        } else if ("logStatusStart".equals(str)) {
            q.b("AdEventProviderImpl", "====log stats function will be start====");
            if (Boolean.valueOf(uri.getQueryParameter("isRealTime")).booleanValue()) {
                b.c().a();
            } else {
                b.b().a();
            }
        } else if ("adEventDispatch".equals(str)) {
            q.b("AdEventProviderImpl", "dispatch FUN_AD_EVENT_DISPATCH");
            com.bytedance.sdk.openadsdk.d.a aVarA = com.bytedance.sdk.openadsdk.d.a.a(com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter("event")));
            if (aVarA != null) {
                b.a().a(aVarA);
            }
        } else if ("logStatusDispatch".equals(str)) {
            Boolean boolValueOf = Boolean.valueOf(uri.getQueryParameter("isRealTime"));
            com.bytedance.sdk.openadsdk.i.b.c.a aVarA2 = com.bytedance.sdk.openadsdk.i.b.c.a.a(com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter("event")));
            if (aVarA2 == null) {
                return null;
            }
            if (boolValueOf.booleanValue()) {
                b.c().a(aVarA2);
            } else {
                b.b().a(aVarA2);
            }
        } else if ("trackUrl".equals(str)) {
            try {
                String[] strArrSplit = com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter("track")).split(",");
                if (strArrSplit.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : strArrSplit) {
                        String strB = com.bytedance.sdk.openadsdk.multipro.c.b(str2);
                        if (!TextUtils.isEmpty(strB)) {
                            arrayList.add(strB);
                        }
                    }
                    d.a().a(arrayList);
                }
            } catch (Throwable unused) {
            }
        } else if ("trackFailed".equals(str)) {
            d.a().a();
            q.b("AdEventProviderImpl", "track failed: ");
        } else if ("logStatusInit".equals(str)) {
            c.a().a();
        } else if ("logStatusUpload".equals(str)) {
            String strB2 = com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter("event"));
            if (!TextUtils.isEmpty(strB2)) {
                c.a().a(C0077a.b(strB2));
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: AdEventProviderImpl.java */
    private static class b {
        private static volatile com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.d.a> a;
        private static volatile com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.i.b.c.a> b;
        private static volatile com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.i.b.c.a> c;

        static com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.d.a> a() {
            if (a == null) {
                synchronized (n.class) {
                    if (a == null) {
                        a = new com.bytedance.sdk.openadsdk.d.c<>(new g(n.a()), n.f(), h.b.a(), d());
                    }
                }
            }
            return a;
        }

        public static com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.i.b.c.a> b() {
            if (c == null) {
                synchronized (n.class) {
                    if (c == null) {
                        c = a("ttad_bk_batch_stats", "AdStatsEventBatchThread", false);
                    }
                }
            }
            return c;
        }

        public static com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.i.b.c.a> c() {
            if (b == null) {
                synchronized (n.class) {
                    if (b == null) {
                        b = a("ttad_bk_stats", "AdStatsEventThread", true);
                    }
                }
            }
            return b;
        }

        public static com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.i.b.c.a> a(String str, String str2, boolean z) {
            h.b bVarB;
            f mVar;
            if (z) {
                mVar = new o(n.a());
                bVarB = h.b.a();
            } else {
                bVarB = h.b.b();
                mVar = new m(n.a());
            }
            h.a aVarD = d();
            return new com.bytedance.sdk.openadsdk.d.c<>(mVar, null, bVarB, aVarD, new p(str, str2, mVar, null, bVarB, aVarD));
        }

        private static h.a d() {
            return new h.a() { // from class: com.bytedance.sdk.openadsdk.multipro.c.a.b.1
                @Override // com.bytedance.sdk.openadsdk.d.h.a
                public boolean a() {
                    return t.a(n.a());
                }
            };
        }
    }

    /* JADX INFO: compiled from: AdEventProviderImpl.java */
    private static class d {
        private static volatile com.bytedance.sdk.openadsdk.m.a a;

        public static com.bytedance.sdk.openadsdk.m.a a() {
            if (a == null) {
                synchronized (com.bytedance.sdk.openadsdk.m.a.class) {
                    if (a == null) {
                        a = new com.bytedance.sdk.openadsdk.m.b(n.a(), new com.bytedance.sdk.openadsdk.m.h(n.a()));
                    }
                }
            }
            return a;
        }
    }

    /* JADX INFO: compiled from: AdEventProviderImpl.java */
    private static class c {
        private static volatile com.bytedance.sdk.openadsdk.i.b.c a;

        public static com.bytedance.sdk.openadsdk.i.b.c a() {
            if (a == null) {
                synchronized (com.bytedance.sdk.openadsdk.i.b.c.class) {
                    if (a == null) {
                        a = new com.bytedance.sdk.openadsdk.i.b.c();
                    }
                }
            }
            return a;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdEventProviderImpl.java */
    private static class C0077a implements com.bytedance.sdk.openadsdk.i.a.a {
        JSONObject a;

        /* JADX INFO: Access modifiers changed from: private */
        public static C0077a b(String str) {
            return new C0077a(str);
        }

        private C0077a(String str) {
            try {
                this.a = new JSONObject(str);
            } catch (Throwable unused) {
            }
        }

        @Override // com.bytedance.sdk.openadsdk.i.a.a
        public JSONObject a() {
            return this.a;
        }
    }
}
