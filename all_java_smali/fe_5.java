package com.my.target;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fe extends fb {
    private boolean hB = false;

    fe() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    public void M(Context context) {
        String str;
        Object objInvoke;
        String str2;
        String string = null;
        try {
            Class<?> cls = Class.forName("com.huawei.hms.ads.identifier.AdvertisingIdClient");
            if (cls != null) {
                ae.a("send huawei AId");
                boolean z = true;
                Method method = cls.getMethod("getAdvertisingIdInfo", Context.class);
                if (method == null || (objInvoke = method.invoke(null, context)) == null) {
                    str = null;
                } else {
                    Method method2 = objInvoke.getClass().getMethod("getId", new Class[0]);
                    if (method2 != null) {
                        str2 = (String) method2.invoke(objInvoke, new Object[0]);
                        try {
                            ae.a("huawei AId: " + str2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        str2 = null;
                    }
                    Method method3 = objInvoke.getClass().getMethod("isLimitAdTrackingEnabled", new Class[0]);
                    if (method3 != null) {
                        Boolean bool = (Boolean) method3.invoke(objInvoke, new Object[0]);
                        StringBuilder sb = new StringBuilder();
                        sb.append(bool.booleanValue() ? 0 : 1);
                        sb.append("");
                        string = sb.toString();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("huawei ad tracking enabled: ");
                        if (bool.booleanValue()) {
                            z = false;
                        }
                        sb2.append(z);
                        ae.a(sb2.toString());
                    }
                    str = string;
                    string = str2;
                }
            } else {
                str = null;
            }
        } catch (Throwable unused2) {
        }
        synchronized (this) {
            addParam("oaid", string);
            addParam("oaid_tracking_enabled", str);
        }
        ij.ac(context).aj(string);
        ij.ac(context).ak(str);
    }

    @Override // com.my.target.fb
    public synchronized void collectData(final Context context) {
        if (af.isMainThread()) {
            ae.a("You must not call collectData method from main thread");
            return;
        }
        if (this.hB) {
            return;
        }
        ij ijVarAc = ij.ac(context);
        try {
            Class.forName("com.huawei.hms.ads.identifier.AdvertisingIdClient");
            String strEW = ijVarAc.eW();
            String strEX = ijVarAc.eX();
            if (strEW == null || strEW.length() == 0) {
                M(context);
            } else {
                addParam("oaid", strEW);
                addParam("oaid_tracking_enabled", strEX);
                af.b(new Runnable() { // from class: com.my.target.fe.1
                    @Override // java.lang.Runnable
                    public void run() {
                        fe.this.M(context);
                    }
                });
            }
            this.hB = true;
        } catch (Throwable unused) {
            ijVarAc.aj(null);
            ijVarAc.ak(null);
            this.hB = true;
        }
    }
}
