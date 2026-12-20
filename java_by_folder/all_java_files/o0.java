package com.adcolony.sdk;

import android.content.Context;
import android.os.StatFs;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class o0 {
    private String a;
    private String b;
    private String c;
    private String d;
    private File e;
    private File f;
    private File g;

    o0() {
    }

    double a(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (RuntimeException unused) {
            return 0.0d;
        }
    }

    String b() {
        return this.c;
    }

    String c() {
        return this.b;
    }

    String d() {
        return this.d;
    }

    boolean e() {
        i iVarC = a.c();
        this.a = f() + "/adc3/";
        this.b = this.a + "media/";
        File file = new File(this.b);
        this.e = file;
        if (!file.isDirectory()) {
            this.e.delete();
            this.e.mkdirs();
        }
        if (!this.e.isDirectory()) {
            iVarC.b(true);
            return false;
        }
        if (a(this.b) < 2.097152E7d) {
            new z.a().a("Not enough memory available at media path, disabling AdColony.").a(z.g);
            iVarC.b(true);
            return false;
        }
        this.c = f() + "/adc3/data/";
        File file2 = new File(this.c);
        this.f = file2;
        if (!file2.isDirectory()) {
            this.f.delete();
        }
        this.f.mkdirs();
        this.d = this.a + "tmp/";
        File file3 = new File(this.d);
        this.g = file3;
        if (!file3.isDirectory()) {
            this.g.delete();
            this.g.mkdirs();
        }
        return true;
    }

    String f() {
        Context contextB = a.b();
        return contextB == null ? "" : contextB.getFilesDir().getAbsolutePath();
    }

    boolean g() {
        File file = this.e;
        if (file == null || this.f == null || this.g == null) {
            return false;
        }
        if (!file.isDirectory()) {
            this.e.delete();
        }
        if (!this.f.isDirectory()) {
            this.f.delete();
        }
        if (!this.g.isDirectory()) {
            this.g.delete();
        }
        this.e.mkdirs();
        this.f.mkdirs();
        this.g.mkdirs();
        return true;
    }

    String a() {
        return this.a;
    }
}
