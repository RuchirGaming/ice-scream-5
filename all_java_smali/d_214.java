package com.bytedance.sdk.openadsdk.core.g;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.z;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: PermissionsManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class d {
    private static final String a = d.class.getSimpleName();
    private static d e = null;
    private static final Map<String, Integer> f = new HashMap();
    private final Set<String> b = new HashSet(1);
    private final List<WeakReference<e>> c = new ArrayList(1);
    private final List<e> d = new ArrayList(1);

    public static d a() {
        if (e == null) {
            e = new d();
        }
        return e;
    }

    private d() {
        b();
    }

    private synchronized void b() {
        if (Build.VERSION.SDK_INT > 28) {
            c();
            return;
        }
        for (Field field : Manifest.permission.class.getFields()) {
            String str = null;
            try {
                str = (String) field.get("");
            } catch (IllegalAccessException e2) {
                Log.e(a, "Could not access field", e2);
            }
            this.b.add(str);
        }
    }

    private void c() {
        PackageInfo packageInfo;
        String[] strArr;
        Context contextA = n.a();
        if (contextA == null) {
            return;
        }
        try {
            PackageManager packageManager = contextA.getPackageManager();
            String packageName = contextA.getPackageName();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(packageName, 4096)) != null && (strArr = packageInfo.requestedPermissions) != null && strArr.length != 0) {
                for (int i = 0; i < strArr.length; i++) {
                    if (!TextUtils.isEmpty(strArr[i])) {
                        this.b.add(strArr[i]);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private synchronized void a(String[] strArr, e eVar) {
        if (eVar == null) {
            return;
        }
        eVar.a(strArr);
        this.d.add(eVar);
        this.c.add(new WeakReference<>(eVar));
    }

    private synchronized void a(e eVar) {
        Iterator<WeakReference<e>> it = this.c.iterator();
        while (it.hasNext()) {
            WeakReference<e> next = it.next();
            if (next.get() == eVar || next.get() == null) {
                it.remove();
            }
        }
        Iterator<e> it2 = this.d.iterator();
        while (it2.hasNext()) {
            if (it2.next() == eVar) {
                it2.remove();
            }
        }
    }

    public synchronized boolean a(Context context, String str) {
        boolean z = false;
        if (context == null) {
            return false;
        }
        if (z.e()) {
            if (a.a(context, str) && (b.a(context, str) == 0 || !this.b.contains(str))) {
                z = true;
            }
            return z;
        }
        return b.a(context, str) == 0 || !this.b.contains(str);
    }

    public synchronized void a(Activity activity, String[] strArr, e eVar) {
        if (activity == null) {
            return;
        }
        try {
            a(strArr, eVar);
            if (Build.VERSION.SDK_INT < 23) {
                b(activity, strArr, eVar);
            } else {
                List<String> listC = c(activity, strArr, eVar);
                if (listC.isEmpty()) {
                    a(eVar);
                } else {
                    b.a(activity, (String[]) listC.toArray(new String[listC.size()]), 1);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void b(Activity activity, String[] strArr, e eVar) {
        boolean zA;
        for (String str : strArr) {
            if (eVar != null) {
                try {
                    if (!this.b.contains(str)) {
                        zA = eVar.a(str, c.NOT_FOUND);
                    } else if (b.a(activity, str) != 0) {
                        zA = eVar.a(str, c.DENIED);
                    } else {
                        zA = eVar.a(str, c.GRANTED);
                    }
                    if (zA) {
                        break;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        a(eVar);
    }

    private List<String> c(Activity activity, String[] strArr, e eVar) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (this.b.contains(str)) {
                if (!a(activity, str)) {
                    arrayList.add(str);
                } else if (eVar != null) {
                    eVar.a(str, c.GRANTED);
                }
            } else if (eVar != null) {
                eVar.a(str, c.NOT_FOUND);
            }
        }
        return arrayList;
    }

    public synchronized void a(Activity activity, String[] strArr, int[] iArr) {
        try {
            new ArrayList(3);
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                String str = strArr[i];
                if ((iArr[i] == -1 || (z.e() && !a.a(activity, str))) && iArr[i] != -1) {
                    iArr[i] = -1;
                }
            }
            a(strArr, iArr, (String[]) null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(String[] strArr, int[] iArr, String[] strArr2) {
        int i;
        try {
            int length = strArr.length;
            if (iArr.length < length) {
                length = iArr.length;
            }
            Iterator<WeakReference<e>> it = this.c.iterator();
            while (it.hasNext()) {
                e eVar = it.next().get();
                while (i < length) {
                    i = (eVar == null || eVar.a(strArr[i], iArr[i])) ? 0 : i + 1;
                    it.remove();
                    break;
                }
            }
            Iterator<e> it2 = this.d.iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
