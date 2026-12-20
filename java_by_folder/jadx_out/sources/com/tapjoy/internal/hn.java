package com.tapjoy.internal;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.LinkedList;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class hn implements Flushable {
    private final File a;
    private final Object b = this;
    private as<ew> c;

    public hn(File file) {
        this.a = file;
        try {
            this.c = ap.a(new f(file, new ay<ew>() { // from class: com.tapjoy.internal.hn.1
                @Override // com.tapjoy.internal.ba
                public final /* bridge */ /* synthetic */ void a(OutputStream outputStream, Object obj) {
                    ew ewVar = (ew) obj;
                    ek<ew> ekVar = ew.c;
                    ej.a(ewVar, "value == null");
                    ej.a(outputStream, "stream == null");
                    iu iuVarA = ix.a(ix.a(outputStream));
                    ekVar.a(iuVarA, ewVar);
                    iuVarA.a();
                }

                @Override // com.tapjoy.internal.az
                public final /* synthetic */ Object b(InputStream inputStream) {
                    ek<ew> ekVar = ew.c;
                    ej.a(inputStream, "stream == null");
                    return ekVar.a(ix.a(ix.a(inputStream)));
                }
            }));
        } catch (Exception unused) {
            c();
        }
    }

    private void c() {
        this.a.delete();
        as<ew> asVar = this.c;
        if (asVar instanceof Closeable) {
            try {
                ((Closeable) asVar).close();
            } catch (Exception unused) {
            }
        }
        this.c = new aq(new LinkedList());
    }

    @Override // java.io.Flushable
    public final void flush() {
        synchronized (this.b) {
            if (this.c instanceof Flushable) {
                try {
                    ((Flushable) this.c).flush();
                } catch (Exception unused) {
                    c();
                }
            }
        }
    }

    public final int a() {
        int size;
        synchronized (this.b) {
            try {
                try {
                    size = this.c.size();
                } catch (Exception unused) {
                    c();
                    return 0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return size;
    }

    public final boolean b() {
        boolean zIsEmpty;
        synchronized (this.b) {
            try {
                try {
                    zIsEmpty = this.c.isEmpty();
                } catch (Exception unused) {
                    c();
                    return true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zIsEmpty;
    }

    public final void a(int i) {
        synchronized (this.b) {
            try {
                this.c.b(i);
            } catch (Exception unused) {
                c();
            }
        }
    }

    @Nullable
    public final ew b(int i) {
        ew ewVarA;
        synchronized (this.b) {
            try {
                try {
                    ewVarA = this.c.a(i);
                } catch (Exception unused) {
                    c();
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ewVarA;
    }

    public final void a(ew ewVar) {
        synchronized (this.b) {
            try {
                this.c.add(ewVar);
            } catch (Exception unused) {
                c();
                try {
                    this.c.add(ewVar);
                } catch (Exception unused2) {
                }
            }
        }
    }
}
