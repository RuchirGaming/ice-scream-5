package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class wv {
    public static final b a;
    public static final b b;
    public static final b c;
    public static final b d;
    private final ExecutorService e;
    private c<? extends d> f;
    private IOException g;

    public interface a<T extends d> {
        b a(T t, long j, long j2, IOException iOException, int i);

        void a(T t, long j, long j2);

        void a(T t, long j, long j2, boolean z);
    }

    public interface d {
        void a();

        void b() throws InterruptedException, IOException;
    }

    public interface e {
        void h();
    }

    public static final class g extends IOException {
        public g(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    static {
        byte b2 = 0;
        long j = C.TIME_UNSET;
        a = a(false, C.TIME_UNSET);
        b = a(true, C.TIME_UNSET);
        c = new b(2, j, b2);
        d = new b(3, j, b2);
    }

    public static final class b {
        private final int a;
        private final long b;

        /* synthetic */ b(int i, long j, byte b) {
            this(i, j);
        }

        private b(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public final boolean a() {
            int i = this.a;
            return i == 0 || i == 1;
        }
    }

    public wv(String str) {
        this.e = yw.a(str);
    }

    public static b a(boolean z, long j) {
        return new b(z ? 1 : 0, j, (byte) 0);
    }

    public final boolean a() {
        return this.g != null;
    }

    public final void b() {
        this.g = null;
    }

    public final <T extends d> long a(T t, a<T> aVar, int i) {
        Looper looper = (Looper) xu.a(Looper.myLooper());
        this.g = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new c(looper, t, aVar, i, jElapsedRealtime).a(0L);
        return jElapsedRealtime;
    }

    public final boolean c() {
        return this.f != null;
    }

    public final void d() {
        ((c) xu.a(this.f)).a(false);
    }

    public final void a(e eVar) {
        c<? extends d> cVar = this.f;
        if (cVar != null) {
            cVar.a(true);
        }
        this.e.execute(new f(eVar));
        this.e.shutdown();
    }

    private final class c<T extends d> extends Handler implements Runnable {
        public final int a;
        private final T c;
        private final long d;
        private a<T> e;
        private IOException f;
        private int g;
        private Thread h;
        private boolean i;
        private volatile boolean j;

        public c(Looper looper, T t, a<T> aVar, int i, long j) {
            super(looper);
            this.c = t;
            this.e = aVar;
            this.a = i;
            this.d = j;
        }

        public final void a(long j) {
            xu.b(wv.this.f == null);
            wv.this.f = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                a();
            }
        }

        public final void a(boolean z) {
            this.j = z;
            this.f = null;
            if (hasMessages(0)) {
                this.i = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.i = true;
                    this.c.a();
                    Thread thread = this.h;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z) {
                b();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((a) xu.b(this.e)).a(this.c, jElapsedRealtime, jElapsedRealtime - this.d, true);
                this.e = null;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = !this.i;
                    this.h = Thread.currentThread();
                }
                if (z) {
                    yv.a("load:" + this.c.getClass().getSimpleName());
                    try {
                        this.c.b();
                        yv.a();
                    } catch (Throwable th) {
                        yv.a();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.h = null;
                    Thread.interrupted();
                }
                if (this.j) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e) {
                if (this.j) {
                    return;
                }
                obtainMessage(2, e).sendToTarget();
            } catch (Error e2) {
                ye.b("LoadTask", "Unexpected error loading stream", e2);
                if (!this.j) {
                    obtainMessage(3, e2).sendToTarget();
                }
                throw e2;
            } catch (InterruptedException unused) {
                xu.b(this.i);
                if (this.j) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (Exception e3) {
                ye.b("LoadTask", "Unexpected exception loading stream", e3);
                if (this.j) {
                    return;
                }
                obtainMessage(2, new g(e3)).sendToTarget();
            } catch (OutOfMemoryError e4) {
                ye.b("LoadTask", "OutOfMemory error loading stream", e4);
                if (this.j) {
                    return;
                }
                obtainMessage(2, new g(e4)).sendToTarget();
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            long jMin;
            if (this.j) {
                return;
            }
            if (message.what == 0) {
                a();
                return;
            }
            if (message.what == 3) {
                throw ((Error) message.obj);
            }
            b();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.d;
            a aVar = (a) xu.b(this.e);
            if (this.i) {
                aVar.a(this.c, jElapsedRealtime, j, false);
                return;
            }
            int i = message.what;
            if (i == 1) {
                try {
                    aVar.a(this.c, jElapsedRealtime, j);
                    return;
                } catch (RuntimeException e) {
                    ye.b("LoadTask", "Unexpected exception handling load completed", e);
                    wv.this.g = new g(e);
                    return;
                }
            }
            if (i != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f = iOException;
            int i2 = this.g + 1;
            this.g = i2;
            b bVarA = aVar.a(this.c, jElapsedRealtime, j, iOException, i2);
            if (bVarA.a != 3) {
                if (bVarA.a != 2) {
                    if (bVarA.a == 1) {
                        this.g = 1;
                    }
                    if (bVarA.b != C.TIME_UNSET) {
                        jMin = bVarA.b;
                    } else {
                        jMin = Math.min((this.g - 1) * 1000, 5000);
                    }
                    a(jMin);
                    return;
                }
                return;
            }
            wv.this.g = this.f;
        }

        private void a() {
            this.f = null;
            wv.this.e.execute((Runnable) xu.b(wv.this.f));
        }

        private void b() {
            wv.this.f = null;
        }
    }

    private static final class f implements Runnable {
        private final e a;

        public f(e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.h();
        }
    }
}
