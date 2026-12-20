package com.tapjoy.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.tapjoy.TapjoyConstants;
import java.sql.Timestamp;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class o extends p {
    public final Context a;
    public final q b;
    private boolean c = false;

    public o(Context context, q qVar) {
        this.a = context.getApplicationContext();
        this.b = qVar;
    }

    private boolean b() {
        boolean zE = this.b.e(this.a);
        if (!zE) {
            return zE;
        }
        long jF = this.b.f(this.a);
        if (jF == 0 || System.currentTimeMillis() <= jF) {
            return zE;
        }
        new Timestamp(jF);
        return false;
    }

    public final void a(String... strArr) {
        a(this.a);
        d(strArr[0]);
    }

    public final boolean a() {
        String strA = this.b.a(this.a);
        if (js.c(strA)) {
            return false;
        }
        d(strA);
        return true;
    }

    private void d(String str) {
        String strB = this.b.b(this.a);
        if (strB.length() == 0) {
            e(str);
            return;
        }
        if (!str.equals(this.b.a(this.a))) {
            e(str);
            return;
        }
        int iD = this.b.d(this.a);
        int iA = y.a(this.a);
        if (iD != Integer.MIN_VALUE && iD != iA) {
            Integer.valueOf(iD);
            Integer.valueOf(iA);
            e(str);
        } else if (this.b.c(this.a)) {
            e(str);
        } else {
            if (b()) {
                return;
            }
            a(this.a, strB);
        }
    }

    private void e(String str) {
        this.b.a(this.a, str);
        this.b.a(this.a, true);
        if ((this.c || !b(this.a, str)) && c(this.a, str)) {
        }
    }

    private static boolean b(Context context, String str) {
        try {
            int iB = y.b(context.getPackageManager(), "com.google.android.gms");
            if (iB >= 3159130) {
                Integer.valueOf(iB);
                Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                intent.setPackage("com.google.android.gms");
                b(context, intent);
                intent.putExtra("sender", str);
                return context.startService(intent) != null;
            }
            Integer.valueOf(iB);
            return false;
        } catch (RuntimeException unused) {
        }
    }

    private static boolean c(Context context, String str) {
        try {
            Integer.valueOf(y.b(context.getPackageManager(), "com.google.android.gsf"));
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gsf");
            b(context, intent);
            intent.putExtra("sender", str);
            return context.startService(intent) != null;
        } catch (RuntimeException unused) {
        }
    }

    private static void b(Context context, Intent intent) {
        intent.putExtra(TapjoyConstants.TJC_APP_PLACEMENT, PendingIntent.getBroadcast(context, 0, new Intent(), 0));
    }

    private void a(Context context) {
        this.b.b(context, PathInterpolatorCompat.MAX_NUM_POINTS);
    }

    public final boolean a(Intent intent) {
        String str;
        String stringExtra;
        boolean zC;
        String action = intent.getAction();
        if ("com.google.android.c2dm.intent.REGISTRATION".equals(action)) {
            String stringExtra2 = intent.getStringExtra("registration_id");
            String stringExtra3 = intent.getStringExtra("unregistered");
            String stringExtra4 = intent.getStringExtra("error");
            if (stringExtra2 != null) {
                if (stringExtra2.length() > 0) {
                    if (stringExtra2.startsWith("|")) {
                        return false;
                    }
                    f(stringExtra2);
                    return false;
                }
                if (stringExtra3 == null && stringExtra4 == null && !this.c) {
                    this.c = true;
                    a();
                    return true;
                }
            }
            if (stringExtra3 != null) {
                String strB = this.b.b(this.a);
                a(this.a);
                this.b.b(this.a, false);
                this.b.b(this.a, "");
                this.b.a(this.a, true);
                a(strB);
                return false;
            }
            if (stringExtra4 == null) {
                return false;
            }
            if ("SERVICE_NOT_AVAILABLE".equals(stringExtra4)) {
                zC = b(stringExtra4);
            } else {
                if (!this.c) {
                    b(stringExtra4);
                    this.c = true;
                    a();
                } else {
                    zC = c(stringExtra4);
                }
                return true;
            }
            if (zC) {
                int iG = this.b.g(this.a);
                Integer.valueOf(iG);
                Intent intent2 = new Intent("com.google.android.gcm.intent.RETRY");
                intent2.setPackage(this.a.getPackageName());
                ((AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(3, SystemClock.elapsedRealtime() + ((long) iG), PendingIntent.getBroadcast(this.a, 0, intent2, 0));
                if (iG < 3600000) {
                    this.b.b(this.a, iG * 2);
                }
            }
            return true;
        }
        if ("com.google.android.c2dm.intent.RECEIVE".equals(action)) {
            String stringExtra5 = intent.getStringExtra("message_type");
            if (stringExtra5 != null) {
                if ("deleted_messages".equals(stringExtra5) && (stringExtra = intent.getStringExtra("total_deleted")) != null) {
                    try {
                        int i = Integer.parseInt(stringExtra);
                        Integer.valueOf(i);
                        a(i);
                    } catch (NumberFormatException unused) {
                    }
                }
                return false;
            }
            return a(this.a, intent);
        }
        if (!"com.google.android.gcm.intent.RETRY".equals(action) || (str = intent.getPackage()) == null || !str.equals(this.a.getPackageName())) {
            return false;
        }
        a();
        return true;
    }

    private synchronized void f(String str) {
        a(this.a);
        this.b.a(this.a, false);
        this.b.a(this.a, y.a(this.a));
        if (!str.equals(this.b.b(this.a))) {
            this.b.b(this.a, false);
            this.b.b(this.a, str);
            a(this.a, str);
        } else {
            if (b()) {
                return;
            }
            a(this.a, str);
        }
    }
}
