package com.adcolony.sdk;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class a0 {
    static final SimpleDateFormat e = new SimpleDateFormat("yyyyMMdd'T'HHmmss.SSSZ", Locale.US);
    static final String f = "message";
    static final String g = "timestamp";
    private Date a;
    private int b;
    protected String c;
    private w d;

    static class a {
        protected a0 a = new a0();

        a() {
        }

        a a(int i) {
            this.a.b = i;
            return this;
        }

        a a(w wVar) {
            this.a.d = wVar;
            return this;
        }

        a a(String str) {
            this.a.c = str;
            return this;
        }

        a a(Date date) {
            this.a.a = date;
            return this;
        }

        a0 a() {
            if (this.a.a == null) {
                this.a.a = new Date(System.currentTimeMillis());
            }
            return this.a;
        }
    }

    a0() {
    }

    int b() {
        return this.b;
    }

    String c() {
        int i = this.b;
        if (i == -1) {
            return "Fatal";
        }
        if (i == 0) {
            return "Error";
        }
        if (i == 1) {
            return "Warn";
        }
        if (i != 2) {
            return i != 3 ? "UNKNOWN LOG LEVEL" : "Debug";
        }
        return "Info";
    }

    String d() {
        return this.c;
    }

    String e() {
        return e.format(this.a);
    }

    public String toString() {
        return e() + " " + c() + "/" + a().a() + ": " + d();
    }

    void a(w wVar) {
        this.d = wVar;
    }

    void a(int i) {
        this.b = i;
    }

    w a() {
        return this.d;
    }
}
