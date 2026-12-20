package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.tapjoy.internal.hb;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class TJInstallReferrer implements InvocationHandler {
    private String a = "Tapjoy";
    private Object b;
    private Context c;
    private SharedPreferences d;

    public void init(Context context) {
        this.c = context.getApplicationContext();
        Object objA = a();
        this.b = objA;
        if (objA == null) {
            Log.e(this.a, "Failed to activate InstallReferrerClient. No available InstallReferrrerClient.");
            return;
        }
        Class clsB = b();
        if (clsB == null) {
            Log.e(this.a, "InstallReferrerClient setup failed. No available InstallReferrrerStateListener.");
            return;
        }
        Object objA2 = a(clsB);
        if (objA2 == null) {
            Log.e(this.a, "InstallReferrerClient setup failed. No available InstallReferrrerStateListener object.");
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.tapjoy.referrer", 0);
        this.d = sharedPreferences;
        if (sharedPreferences.getBoolean("TJInstallReferrerDidSetUp", false)) {
            return;
        }
        try {
            if (this.b != null) {
                Log.e(this.a, "startConnection");
                try {
                    a(this.b, "startConnection", new Class[]{clsB}, objA2);
                } catch (Exception e) {
                    Log.e(this.a, e.getMessage());
                } catch (NoClassDefFoundError e2) {
                    Log.e(this.a, e2.getMessage());
                }
            }
        } catch (Exception e3) {
            Log.e(this.a, e3.getMessage());
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        Context context;
        if (method == null) {
            Log.e(this.a, "Failed to invoke null method");
            return null;
        }
        String name = method.getName();
        if (name == null) {
            Log.e(this.a, "Failed to invoke null method name");
            return null;
        }
        if (objArr == null) {
            Log.e(this.a, "Invoking method with null args");
            objArr = new Object[0];
        }
        if (name.equals("onInstallReferrerSetupFinished")) {
            if (objArr.length != 1) {
                Log.e(this.a, "Invalid args");
                return null;
            }
            Object obj2 = objArr[0];
            if (!(obj2 instanceof Integer)) {
                Log.e(this.a, "Invalid args type.");
                return null;
            }
            Integer num = (Integer) obj2;
            if (num == null) {
                Log.e(this.a, "onInstallReferrerSetupFinished response code can't be null");
                return null;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                try {
                    SharedPreferences.Editor editorEdit = this.d.edit();
                    editorEdit.putBoolean("TJInstallReferrerDidSetUp", true);
                    editorEdit.apply();
                    Object objC = c();
                    if (objC == null) {
                        editorEdit.putBoolean("TJInstallReferrerDidSetUp", false);
                        Log.e(this.a, "Failed to get ReferrerDetails instance.");
                    } else {
                        String strA = a(objC);
                        hb.a();
                        hb.a(this.c, strA);
                    }
                    if (this.b != null) {
                        try {
                            a(this.b, "endConnection", null, new Object[0]);
                        } catch (Exception e) {
                            Log.e(this.a, e.getMessage());
                        }
                    }
                } catch (Exception e2) {
                    Log.e(this.a, e2.getMessage());
                }
            } else if (iIntValue != 1 && iIntValue == 2) {
                Log.e(this.a, "Install referrer isn't supported on the current Play Store app.");
            } else {
                Log.e(this.a, "Install referrer service isn't available");
            }
        } else if (name.equals("onInstallReferrerServiceDisconnected") && (context = this.c) != null) {
            init(context);
        }
        return null;
    }

    private Object a() {
        Object objA;
        try {
            if (this.c == null || (objA = a(Class.forName("com.android.installreferrer.api.InstallReferrerClient"), "newBuilder", null, new Class[]{Context.class}, this.c)) == null) {
                return null;
            }
            return a(objA, "build", null, new Object[0]);
        } catch (Exception e) {
            Log.e(this.a, e.getMessage());
            return null;
        } catch (NoClassDefFoundError e2) {
            Log.e(this.a, e2.getMessage());
            return null;
        }
    }

    private Class b() {
        try {
            return Class.forName("com.android.installreferrer.api.InstallReferrerStateListener");
        } catch (Exception e) {
            Log.e(this.a, e.getMessage());
            return null;
        } catch (NoClassDefFoundError e2) {
            Log.e(this.a, e2.getMessage());
            return null;
        }
    }

    private Object a(Class cls) {
        try {
            return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, this);
        } catch (Exception e) {
            Log.e(this.a, e.getMessage());
            return null;
        }
    }

    private Object c() {
        Object obj = this.b;
        if (obj != null) {
            try {
                return a(obj, "getInstallReferrer", null, new Object[0]);
            } catch (Exception e) {
                Log.e(this.a, e.getMessage());
            }
        }
        return null;
    }

    private String a(Object obj) {
        try {
            return String.valueOf(a(obj, "getInstallReferrer", null, new Object[0]));
        } catch (Exception e) {
            Log.e(this.a, e.getMessage());
            return null;
        }
    }

    private static Object a(Object obj, String str, Class[] clsArr, Object... objArr) {
        try {
            return a(obj.getClass(), str, obj, clsArr, objArr);
        } catch (Exception e) {
            Log.e("Tapjoy", e.getMessage());
            return null;
        }
    }

    private static Object a(Class cls, String str, Object obj, Class[] clsArr, Object... objArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            if (method == null) {
                return null;
            }
            return method.invoke(obj, objArr);
        } catch (Exception e) {
            Log.e("Tapjoy", e.getMessage());
            return null;
        }
    }
}
