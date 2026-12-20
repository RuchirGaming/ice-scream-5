package com.yandex.metrica.impl.ob;

import android.net.Uri;
import com.yandex.metrica.impl.ob.InterfaceC1782qs;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Zb<T extends InterfaceC1782qs> {
    private String a;
    private byte[] d;
    private int e;
    private byte[] f;
    protected Map<String, List<String>> g;
    private List<String> i;
    protected final T j;
    private Long k;
    private Integer l;
    private int b = 1;
    private final Map<String, List<String>> c = new HashMap();
    private int h = -1;
    private b m = b.EMPTY;

    public enum a {
        REPORT,
        LOCATION,
        STARTUP,
        DIAGNOSTIC
    }

    /* JADX INFO: Access modifiers changed from: private */
    enum b {
        EMPTY,
        PENDING,
        PREPARING,
        EXECUTING,
        SUCCESS,
        FAILED,
        SHOULD_NOT_EXECUTE,
        REMOVED
    }

    public Zb(T t) {
        this.j = t;
    }

    protected boolean A() {
        return true;
    }

    public void B() {
        if (a(b.REMOVED)) {
            b bVar = this.m;
            if (bVar == b.SUCCESS) {
                y();
            } else if (bVar == b.FAILED || bVar == b.SHOULD_NOT_EXECUTE) {
                C();
            }
            this.m = b.REMOVED;
        }
    }

    protected void C() {
    }

    public boolean D() {
        return false;
    }

    public boolean E() {
        return this.m != b.REMOVED && this.h + 1 < this.i.size();
    }

    protected void a() {
        Uri.Builder builderBuildUpon = Uri.parse(c()).buildUpon();
        a(builderBuildUpon);
        a(builderBuildUpon.build().toString());
    }

    protected abstract void a(Uri.Builder builder);

    protected boolean a(int i) {
        return (i == 400 || i == 500) ? false : true;
    }

    public void b(int i) {
        this.e = i;
    }

    protected abstract void b(Throwable th);

    protected String c() {
        return this.i.get(this.h);
    }

    public abstract a d();

    public List<String> e() {
        return this.i;
    }

    public AbstractC1485fo f() {
        return new C1565io().a(p());
    }

    public int g() {
        return this.b;
    }

    public Map<String, List<String>> h() {
        return this.c;
    }

    public byte[] i() {
        return this.d;
    }

    public int j() {
        return this.e;
    }

    public byte[] k() {
        return this.f;
    }

    Map<String, List<String>> l() {
        return this.g;
    }

    public Nt m() {
        return null;
    }

    public Long n() {
        return this.k;
    }

    public Integer o() {
        return this.l;
    }

    public String p() {
        return this.a;
    }

    public void q() {
        this.h++;
    }

    protected boolean r() {
        return this.e == 400;
    }

    public final boolean s() {
        if (!a(b.PREPARING)) {
            return false;
        }
        this.m = b.PREPARING;
        return t();
    }

    protected abstract boolean t();

    public boolean u() {
        if (!a(b.EXECUTING)) {
            return false;
        }
        this.m = b.EXECUTING;
        q();
        a();
        return true;
    }

    public final boolean v() {
        if (!a(b.SUCCESS, b.FAILED)) {
            return false;
        }
        boolean zW = w();
        if (zW) {
            this.m = b.SUCCESS;
        } else {
            this.m = b.FAILED;
        }
        return zW;
    }

    protected abstract boolean w();

    public void x() {
        if (a(b.SHOULD_NOT_EXECUTE)) {
            this.m = b.SHOULD_NOT_EXECUTE;
        }
    }

    protected abstract void y();

    public final boolean z() {
        if (!a(b.PENDING)) {
            return false;
        }
        boolean zA = A();
        this.m = b.PENDING;
        return zA;
    }

    public void b(byte[] bArr) {
        this.f = bArr;
    }

    public String b() {
        return getClass().getName();
    }

    public final void a(Throwable th) {
        if (a(b.FAILED)) {
            b(th);
            this.m = b.FAILED;
        }
    }

    public void a(String str) {
        this.a = str;
    }

    public void a(byte[] bArr) {
        this.b = 2;
        this.d = bArr;
    }

    void a(Map<String, List<String>> map) {
        this.g = map;
    }

    public void a(List<String> list) {
        this.i = list;
    }

    public void a(Long l) {
        this.k = l;
    }

    public void a(Integer num) {
        this.l = num;
    }

    public void a(String str, String... strArr) {
        this.c.put(str, Arrays.asList(strArr));
    }

    protected void a(long j) {
        a(Long.valueOf(j));
        a(Integer.valueOf(C1495fy.a(TimeUnit.MILLISECONDS.toSeconds(j))));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x003d  */
    private boolean a(b... bVarArr) {
        b bVar = this.m;
        int length = bVarArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            switch (Yb.a[bVarArr[i].ordinal()]) {
                case 2:
                    if (bVar != b.EMPTY) {
                        z = false;
                    }
                    break;
                case 3:
                case 4:
                    if (bVar != b.PENDING) {
                        z = false;
                    }
                    break;
                case 5:
                    if (bVar != b.PREPARING && bVar != b.SUCCESS && bVar != b.FAILED) {
                        z = false;
                    }
                    break;
                case 6:
                case 7:
                    if (bVar != b.EXECUTING) {
                        z = false;
                    }
                    break;
                case 8:
                    if (this.m == b.EMPTY || bVar == b.REMOVED) {
                        z = false;
                    }
                    break;
                default:
                    z = false;
                    break;
            }
            if (!z) {
                return false;
            }
            i++;
        }
    }
}
