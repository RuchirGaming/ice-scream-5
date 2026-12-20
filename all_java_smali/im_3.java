package com.inmobi.media;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;

/* JADX INFO: compiled from: UnifiedSdk.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class im {
    public static boolean a;
    private static final String b = im.class.getSimpleName();
    private static gx.c c = new a(0);

    public static void b(Context context) {
        gx gxVarA = gx.a();
        if (gxVarA != null) {
            gxVarA.a(context, c);
        }
    }

    /* JADX INFO: compiled from: UnifiedSdk.java */
    static class a implements gx.c {
        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.inmobi.media.gx.c
        public final void a(final boolean z) {
            gu.b(z);
            gu.a(new Runnable() { // from class: com.inmobi.media.im.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (z) {
                        im.c();
                    } else {
                        im.a();
                    }
                }
            });
        }
    }

    public static void c(final Context context) {
        if (a) {
            return;
        }
        fb.a();
        gr.a().b();
        hx.a().b();
        gu.a(new Runnable() { // from class: com.inmobi.media.im.1
            @Override // java.lang.Runnable
            public final void run() {
                if (gv.b(context) && hz.b(context).isEmpty()) {
                    gv.a(context, false);
                }
                hn.a();
                ir.c();
                hj.d();
                im.c();
                try {
                    au.a().b();
                    au.a().d();
                } catch (Exception unused) {
                    String unused2 = im.b;
                }
                im.a = true;
            }
        });
    }

    public static void a() {
        try {
            fb.b();
            gr grVarA = gr.a();
            gr.a.set(true);
            if (grVarA.c != null) {
                fx fxVar = grVarA.c;
                if (fxVar.e != null) {
                    fxVar.e.shutdownNow();
                    fxVar.e = null;
                }
                fxVar.a.set(false);
                fxVar.b.set(true);
                fxVar.d.clear();
                fxVar.c.clear();
                grVarA.c = null;
            }
            id.a().c();
            au.a().c();
        } catch (Exception unused) {
            ha.a((byte) 1, b, "SDK encountered unexpected error while stopping internal components");
        }
    }

    public static void a(ik ikVar) {
        try {
            gu.l();
            Context contextC = gu.c();
            if (contextC != null) {
                File file = new File(gu.c(contextC), "asConfigs");
                if (file.exists()) {
                    file.delete();
                }
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(file));
                objectOutputStream.writeObject(ikVar);
                objectOutputStream.close();
            }
        } catch (IOException unused) {
        }
    }

    public static ik b() {
        try {
            if (gu.c() == null) {
                return null;
            }
            File file = new File(gu.c(gu.c()), "asConfigs");
            if (!file.exists()) {
                return null;
            }
            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file));
            ik ikVar = (ik) objectInputStream.readObject();
            try {
                objectInputStream.close();
            } catch (IOException | ClassNotFoundException unused) {
            }
            return ikVar;
        } catch (IOException | ClassNotFoundException unused2) {
            return null;
        }
    }

    public static void a(Context context) {
        if (gv.a(context) == null || !gv.a(context).equals(gv.b())) {
            gv.a(context, hz.a(context));
            gv.a(context, gv.b());
            Context applicationContext = context.getApplicationContext();
            File fileB = gu.b(applicationContext);
            File fileC = gu.c(applicationContext);
            gu.a(fileB, (String) null);
            gu.a(fileC, (String) null);
            gu.d(applicationContext);
            if (!fileB.mkdir()) {
                fileB.isDirectory();
            }
            if (fileC.mkdir()) {
                return;
            }
            fileC.isDirectory();
        }
    }

    static /* synthetic */ void c() {
        try {
            hx.a().b();
            fb.a();
            ay.a().b();
            fq fqVarA = fq.a();
            fq.a.set(false);
            fqVarA.b = (fj) fb.a("crashReporting", gu.f(), fqVarA);
            fqVarA.d = fqVarA.b.url;
            if (fqVarA.c.a() > 0) {
                fqVarA.b();
            }
            gr.a().b();
            id.a().b();
            au.a().b();
            gr.a().a("SessionStarted", new HashMap());
        } catch (Exception unused) {
            ha.a((byte) 2, b, "SDK encountered unexpected error while starting internal components");
        }
    }
}
