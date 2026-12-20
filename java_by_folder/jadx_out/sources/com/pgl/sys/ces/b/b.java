package com.pgl.sys.ces.b;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class b implements SensorEventListener {
    private static b f;
    private SensorManager a;
    private int b;
    private int c = 0;
    private float[] d = new float[3];
    private List<String> e = new ArrayList();

    private b(Context context) {
        this.a = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            try {
                this.a = (SensorManager) applicationContext.getSystemService("sensor");
            } catch (Throwable unused) {
            }
        }
    }

    public static b a(Context context) {
        if (f == null) {
            synchronized (b.class) {
                if (f == null) {
                    f = new b(context);
                }
            }
        }
        return f;
    }

    private synchronized void d() {
        try {
            if (this.a != null) {
                if (this.b == 0) {
                    if (!this.a.registerListener(this, this.a.getDefaultSensor(1), 3)) {
                        return;
                    }
                }
                this.b++;
            }
        } catch (Exception unused) {
        }
    }

    private synchronized void e() {
        try {
            if (this.a != null) {
                int i = this.b - 1;
                this.b = i;
                if (i == 0) {
                    this.a.unregisterListener(this);
                }
            }
        } catch (Exception unused) {
        }
    }

    public String a() {
        StringBuilder sb;
        String string = null;
        try {
            try {
                d();
                synchronized (this) {
                    int i = 0;
                    while (this.c == 0 && i < 10) {
                        i++;
                        wait(100L);
                    }
                }
                DecimalFormat decimalFormat = new DecimalFormat("0.0");
                sb = new StringBuilder();
                sb.append(decimalFormat.format(this.d[0]));
                sb.append(",");
                sb.append(decimalFormat.format(this.d[1]));
                sb.append(",");
                sb.append(decimalFormat.format(this.d[2]));
            } catch (Throwable unused) {
                DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
                sb = new StringBuilder();
                sb.append(decimalFormat2.format(this.d[0]));
                sb.append(",");
                sb.append(decimalFormat2.format(this.d[1]));
                sb.append(",");
                sb.append(decimalFormat2.format(this.d[2]));
            }
            string = sb.toString();
        } catch (Throwable unused2) {
        }
        e();
        this.c = 0;
        return string;
    }

    public void b() {
        String strA = a();
        if (strA == null) {
            return;
        }
        this.e.add(strA);
        try {
            int size = this.e.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.e.subList(size - 10, size));
                this.e.clear();
                this.e = arrayList;
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized String c() {
        String strSubstring = "";
        int size = this.e.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return this.e.get(0);
        }
        try {
            List<String> list = this.e;
            int i = size - 10;
            if (i <= 0) {
                i = 0;
            }
            List<String> listSubList = list.subList(i, size);
            for (int i2 = 0; i2 < listSubList.size(); i2++) {
                strSubstring = strSubstring + listSubList.get(i2) + "|";
            }
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        } catch (Throwable unused) {
        }
        return strSubstring;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.d = sensorEvent.values;
        this.c = 1;
    }
}
