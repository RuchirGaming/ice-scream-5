package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: MraidMediaProcessor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ci {
    private static final String f = ci.class.getSimpleName();
    public n a;
    public cf b;
    public b c;
    public c d;
    public a e;

    /* JADX INFO: compiled from: MraidMediaProcessor.java */
    public final class b extends BroadcastReceiver {
        private String b;

        public b(String str) {
            this.b = str;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || !"android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
                return;
            }
            int intExtra = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", 2);
            String unused = ci.f;
            ci.a(ci.this, this.b, 2 != intExtra);
        }
    }

    /* JADX INFO: compiled from: MraidMediaProcessor.java */
    public final class a extends BroadcastReceiver {
        private String b;

        public a(String str) {
            this.b = str;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || !"android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
                return;
            }
            int intExtra = intent.getIntExtra("state", 0);
            String unused = ci.f;
            ci.b(ci.this, this.b, 1 == intExtra);
        }
    }

    /* JADX INFO: compiled from: MraidMediaProcessor.java */
    public final class c extends ContentObserver {
        private Context b;
        private int c;
        private String d;

        public c(String str, Context context, Handler handler) {
            super(handler);
            this.d = str;
            this.b = context;
            this.c = -1;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            AudioManager audioManager;
            super.onChange(z);
            Context context = this.b;
            if (context == null || (audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO)) == null) {
                return;
            }
            try {
                int streamVolume = audioManager.getStreamVolume(3);
                if (streamVolume != this.c) {
                    this.c = streamVolume;
                    ci.a(ci.this, this.d, streamVolume);
                }
            } catch (Exception unused) {
                String unused2 = ci.f;
            }
        }
    }

    public ci(n nVar) {
        this.a = nVar;
    }

    public static boolean a() {
        AudioManager audioManager;
        Context contextC = gu.c();
        return (contextC == null || (audioManager = (AudioManager) contextC.getSystemService(MimeTypes.BASE_TYPE_AUDIO)) == null || 2 == audioManager.getRingerMode()) ? false : true;
    }

    public final void b() {
        b bVar;
        Context contextC = gu.c();
        if (contextC == null || (bVar = this.c) == null) {
            return;
        }
        contextC.unregisterReceiver(bVar);
        this.c = null;
    }

    public final void c() {
        Context contextC = gu.c();
        if (contextC == null || this.d == null) {
            return;
        }
        contextC.getContentResolver().unregisterContentObserver(this.d);
        this.d = null;
    }

    public static boolean d() {
        AudioManager audioManager;
        Context contextC = gu.c();
        return (contextC == null || (audioManager = (AudioManager) contextC.getSystemService(MimeTypes.BASE_TYPE_AUDIO)) == null || !audioManager.isWiredHeadsetOn()) ? false : true;
    }

    public final void e() {
        a aVar;
        Context contextC = gu.c();
        if (contextC == null || (aVar = this.e) == null) {
            return;
        }
        contextC.unregisterReceiver(aVar);
        this.e = null;
    }

    static /* synthetic */ void a(ci ciVar, String str, boolean z) {
        n nVar = ciVar.a;
        if (nVar != null) {
            nVar.a(str, "fireDeviceMuteChangeEvent(" + z + ");");
        }
    }

    static /* synthetic */ void b(ci ciVar, String str, boolean z) {
        n nVar = ciVar.a;
        if (nVar != null) {
            nVar.a(str, "fireHeadphonePluggedEvent(" + z + ");");
        }
    }

    static /* synthetic */ void a(ci ciVar, String str, int i) {
        n nVar = ciVar.a;
        if (nVar != null) {
            nVar.a(str, "fireDeviceVolumeChangeEvent(" + i + ");");
        }
    }
}
