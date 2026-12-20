package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import com.ironsource.sdk.constants.Constants;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class md {
    public static final md a = new md(new int[]{2}, 8);
    private static final md b = new md(new int[]{2, 5, 6}, 8);
    private final int[] c;
    private final int d;

    public static md a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        if ((yw.a >= 17 && "Amazon".equals(yw.c)) && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
            return b;
        }
        if (intentRegisterReceiver == null || intentRegisterReceiver.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
            return a;
        }
        return new md(intentRegisterReceiver.getIntArrayExtra("android.media.extra.ENCODINGS"), intentRegisterReceiver.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
    }

    private md(int[] iArr, int i) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.c = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.c = new int[0];
        }
        this.d = i;
    }

    public final boolean a(int i) {
        return Arrays.binarySearch(this.c, i) >= 0;
    }

    public final int a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md)) {
            return false;
        }
        md mdVar = (md) obj;
        return Arrays.equals(this.c, mdVar.c) && this.d == mdVar.d;
    }

    public final int hashCode() {
        return this.d + (Arrays.hashCode(this.c) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.d + ", supportedEncodings=" + Arrays.toString(this.c) + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
