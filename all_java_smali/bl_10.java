package com.my.target;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.tapjoy.TJAdUnitConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bl {
    public final boolean da;
    private final String db;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public bl(String str, String str2) {
        byte b;
        switch (str.hashCode()) {
            case -1910759310:
                if (!str.equals("vpaidInit")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case -1886160473:
                if (!str.equals("playVideo")) {
                    b = -1;
                } else {
                    b = Ascii.VT;
                }
                break;
            case -1289167206:
                if (!str.equals(Tracker.Events.CREATIVE_EXPAND)) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -934437708:
                if (!str.equals("resize")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case -733616544:
                if (!str.equals("createCalendarEvent")) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case 3417674:
                if (!str.equals(TtmlNode.TEXT_EMPHASIS_MARK_OPEN)) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 94756344:
                if (!str.equals("close")) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case 133423073:
                if (!str.equals("setOrientationProperties")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 459238621:
                if (!str.equals("storePicture")) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case 624734601:
                if (!str.equals("setResizeProperties")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 892543864:
                if (!str.equals("vpaidEvent")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 1797992422:
                if (!str.equals("playheadEvent")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                this.da = false;
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                this.da = true;
                break;
            case 10:
            case 11:
                this.da = TJAdUnitConstants.String.INLINE.equals(str2);
                break;
            default:
                this.da = false;
                str = "";
                break;
        }
        this.db = str;
    }

    public String toString() {
        return this.db;
    }
}
