package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.AdSessionConfiguration;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.ErrorType;
import com.iab.omid.library.inmobi.adsession.Owner;
import com.iab.omid.library.inmobi.adsession.video.InteractionType;
import com.iab.omid.library.inmobi.adsession.video.PlayerState;
import com.iab.omid.library.inmobi.adsession.video.VastProperties;
import com.iab.omid.library.inmobi.adsession.video.VideoEvents;

/* JADX INFO: compiled from: OmidAdSessionManagerImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dv implements du {
    private AdSessionContext a;
    private final boolean b;
    private String c;
    private byte d;
    private AdSession e;
    private dt f;

    public dv(String str, AdSessionContext adSessionContext) {
        this(str, adSessionContext, false);
    }

    public dv(String str, AdSessionContext adSessionContext, boolean z) {
        this.d = (byte) 0;
        this.c = str;
        this.a = adSessionContext;
        this.b = z;
    }

    private static boolean a(byte b, byte b2) {
        if (b == b2) {
            return true;
        }
        fq.a().a(new gq(new Exception("Omid AdSession State Error currentState :: " + ((int) b) + ", expectedState :: " + ((int) b2))));
        return false;
    }

    @Override // com.inmobi.media.du
    public final void a(int i, int i2, float f, VastProperties vastProperties) {
        if (a(this.d, (byte) 2)) {
            if (i == 0) {
                this.f.a();
            } else if (i == 17) {
                ErrorType errorType = ErrorType.VIDEO;
                if (a(this.d, (byte) 2)) {
                    this.e.error(errorType, "Unknown Player error");
                }
            }
            dt dtVar = this.f;
            if (dtVar.a != null) {
                switch (i) {
                    case 1:
                        dtVar.a.playerStateChange(PlayerState.FULLSCREEN);
                        break;
                    case 2:
                        dtVar.a.playerStateChange(PlayerState.NORMAL);
                        break;
                    case 4:
                        dtVar.a.adUserInteraction(InteractionType.CLICK);
                        break;
                    case 5:
                        dtVar.a.loaded(vastProperties);
                        break;
                    case 6:
                        dtVar.a.start(i2, f);
                        break;
                    case 7:
                        dtVar.a.pause();
                        break;
                    case 8:
                        dtVar.a.resume();
                        break;
                    case 9:
                        dtVar.a.firstQuartile();
                        break;
                    case 10:
                        dtVar.a.midpoint();
                        break;
                    case 11:
                        dtVar.a.thirdQuartile();
                        break;
                    case 12:
                        dtVar.a.complete();
                        break;
                    case 13:
                    case 14:
                        VideoEvents videoEvents = dtVar.a;
                        if (13 == i) {
                            f = 0.0f;
                        }
                        videoEvents.volumeChange(f);
                        break;
                    case 15:
                        dtVar.a.skipped();
                        break;
                    case 16:
                        dtVar.a.resume();
                        break;
                    case 18:
                        dtVar.a.adUserInteraction(InteractionType.INVITATION_ACCEPTED);
                        break;
                }
            }
        }
    }

    @Override // com.inmobi.media.du
    public final void a(int i) {
        if (a(this.d, (byte) 2) && i == 0) {
            this.f.a();
        }
    }

    private void a(View view) {
        if (a(this.d, (byte) 1)) {
            this.e.addFriendlyObstruction(view);
        }
    }

    @Override // com.inmobi.media.du
    public final void a() {
        this.e.getAdSessionId();
        if (a(this.d, (byte) 2)) {
            this.e.finish();
            this.e = null;
            this.d = (byte) 3;
        }
    }

    @Override // com.inmobi.media.du
    public final void a(AdSessionContext adSessionContext) {
        if (adSessionContext == null) {
            return;
        }
        this.a = adSessionContext;
    }

    private void a(View view, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (!childAt.equals(view)) {
                a(childAt);
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) childAt;
                    if (viewGroup2.getChildCount() > 0) {
                        a(view, viewGroup2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.inmobi.media.du
    public final void a(View view, View[] viewArr, View view2) {
        if (this.e == null) {
            boolean z = this.b;
            Owner owner = Owner.JAVASCRIPT;
            String str = this.c;
            byte b = -1;
            switch (str.hashCode()) {
                case -2139264536:
                    if (str.equals("native_display_ad")) {
                        b = 1;
                    }
                    break;
                case -1329992236:
                    if (str.equals("html_display_ad")) {
                        b = 3;
                    }
                    break;
                case -1191784049:
                    if (str.equals("native_video_ad")) {
                        b = 0;
                    }
                    break;
                case 538665083:
                    if (str.equals("html_video_ad")) {
                        b = 2;
                    }
                    break;
            }
            Owner owner2 = null;
            if (b == 0) {
                owner = Owner.NATIVE;
                owner2 = Owner.NATIVE;
            } else if (b == 1) {
                owner = Owner.NATIVE;
            } else if (b == 2) {
                owner = Owner.JAVASCRIPT;
                owner2 = Owner.JAVASCRIPT;
            } else if (b == 3) {
                owner = Owner.JAVASCRIPT;
            }
            AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(owner, owner2, z), this.a);
            this.e = adSessionCreateAdSession;
            this.f = new dt(adSessionCreateAdSession, this.c);
            this.d = (byte) 1;
        }
        if (a(this.d, (byte) 1)) {
            this.e.registerAdView(view);
        }
        if (viewArr != null) {
            for (View view3 : viewArr) {
                a(view3);
            }
        }
        if (view2 != null && view != null && (view2 instanceof ViewGroup)) {
            a(view, (ViewGroup) view2);
        }
        if (a(this.d, (byte) 1)) {
            this.e.start();
            this.d = (byte) 2;
        }
        this.e.getAdSessionId();
    }
}
