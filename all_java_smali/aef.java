package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.model.MediaFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aef {
    private final com.yandex.mobile.ads.instream.model.b a;
    private final afk b;
    private final aej c;
    private final afn d;
    private final acf e;
    private aeg f;
    private boolean g;

    static /* synthetic */ boolean b(aef aefVar) {
        aefVar.g = false;
        return false;
    }

    public aef(Context context, com.yandex.mobile.ads.instream.model.b bVar, com.yandex.mobile.ads.instream.a aVar, acf acfVar, com.yandex.mobile.ads.instream.view.b bVar2, afk afkVar) {
        this.a = bVar;
        this.e = acfVar;
        this.b = afkVar;
        this.c = new aej(context, aVar, bVar2, bVar.a(), new a(this, (byte) 0));
        this.d = new afn(context, this.a.b());
    }

    public final void a(aeg aegVar) {
        this.f = aegVar;
    }

    public final void a() {
        g();
    }

    public final void b() {
        h();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.aef$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[afj.values().length];
            a = iArr;
            try {
                iArr[afj.PREPARING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[afj.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[afj.PLAYING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[afj.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[afj.INITIAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[afj.PREPARED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[afj.FINISHED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[afj.UNKNOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public final void c() {
        int i = AnonymousClass1.a[this.b.a(this.a).ordinal()];
        if (i == 1) {
            this.b.a(this.a, afj.INITIAL);
        } else if (i == 2 || i == 3) {
            this.b.a(this.a, afj.PAUSED);
            this.c.c();
        }
    }

    public final void d() {
        c();
        this.e.a();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    public final void e() {
        int i = AnonymousClass1.a[this.b.a(this.a).ordinal()];
        if (i == 1) {
            this.b.a(this.a, afj.INITIAL);
        } else if (i == 2 || i == 3) {
            this.g = true;
            this.b.a(this.a, afj.INITIAL);
            this.c.c();
        } else if (i == 4) {
            this.b.a(this.a, afj.INITIAL);
        } else if (i == 6) {
            this.g = false;
            this.b.a(this.a, afj.INITIAL);
        }
        this.e.a();
    }

    public final void f() {
        int i = AnonymousClass1.a[this.b.a(this.a).ordinal()];
        if (i == 2 || i == 3) {
            this.e.a(this.a.a());
            this.c.d();
        } else if (i == 5) {
            g();
        } else {
            if (i != 6) {
                return;
            }
            h();
        }
    }

    private void g() {
        if (this.b.a(this.a).equals(afj.INITIAL)) {
            this.b.a(this.a, afj.PREPARING);
            this.c.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.b.a(this.a).equals(afj.PREPARED)) {
            aeg aegVar = this.f;
            if (aegVar != null) {
                aegVar.b();
            }
            this.c.b();
        }
    }

    private class a implements avi<MediaFile> {
        private a() {
        }

        /* synthetic */ a(aef aefVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.avi
        public final void a() {
            boolean z = aef.this.g;
            aef.b(aef.this);
            if (afj.PREPARING.equals(aef.this.b.a(aef.this.a))) {
                aef.this.b.a(aef.this.a, afj.PREPARED);
                if (z) {
                    aef.this.h();
                } else if (aef.this.f != null) {
                    aef.this.f.a();
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.avi
        public final void b() {
            if (aef.this.b.a(aef.this.a).equals(afj.PREPARED)) {
                aef.this.b.a(aef.this.a, afj.PLAYING);
                aef.this.d.a();
                aef.this.e.a(aef.this.a.a());
                if (aef.this.f != null) {
                    aef.this.f.c();
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.avi
        public final void c() {
            if (aef.this.b.a(aef.this.a).equals(afj.PLAYING)) {
                aef.this.b.a(aef.this.a, afj.PAUSED);
            }
        }

        @Override // com.yandex.mobile.ads.impl.avi
        public final void d() {
            if (aef.this.b.a(aef.this.a).equals(afj.PAUSED)) {
                aef.this.b.a(aef.this.a, afj.PLAYING);
            }
        }

        @Override // com.yandex.mobile.ads.impl.avi
        public final void e() {
            afj afjVarA = aef.this.b.a(aef.this.a);
            if (afjVarA.equals(afj.PLAYING) || afjVarA.equals(afj.PAUSED)) {
                aef.this.b.a(aef.this.a, afj.FINISHED);
                aef.this.d.b();
                aef.this.e.a();
                if (aef.this.f != null) {
                    aef.this.f.d();
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.avi
        public final void f() {
            aef.this.b.a(aef.this.a, afj.ERROR);
            aef.this.d.c();
            aef.this.e.a();
            if (aef.this.f != null) {
                aef.this.f.e();
            }
        }
    }
}
