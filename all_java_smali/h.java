package com.adcolony.sdk;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import com.google.android.exoplayer2.util.MimeTypes;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class h extends ContentObserver {
    private AudioManager a;
    private AdColonyInterstitial b;

    h(Handler handler, AdColonyInterstitial adColonyInterstitial) {
        super(handler);
        Context contextB = a.b();
        if (contextB != null) {
            this.a = (AudioManager) contextB.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            this.b = adColonyInterstitial;
            contextB.getApplicationContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
        }
    }

    void a() {
        Context contextB = a.b();
        if (contextB != null) {
            contextB.getApplicationContext().getContentResolver().unregisterContentObserver(this);
        }
        this.b = null;
        this.a = null;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        AdColonyInterstitial adColonyInterstitial;
        if (this.a == null || (adColonyInterstitial = this.b) == null || adColonyInterstitial.d() == null) {
            return;
        }
        double streamVolume = (this.a.getStreamVolume(3) / 15.0f) * 100.0f;
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "audio_percentage", streamVolume);
        x.a(jSONObjectB, "ad_session_id", this.b.d().a());
        x.b(jSONObjectB, "id", this.b.d().c());
        new c0("AdContainer.on_audio_change", this.b.d().k(), jSONObjectB).d();
    }
}
