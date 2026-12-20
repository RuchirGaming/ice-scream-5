package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.util.Xml;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.sdk.constants.Constants;
import com.my.target.bt;
import com.my.target.common.models.AudioData;
import com.my.target.common.models.VideoData;
import com.tapjoy.TJAdUnitConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ec<T extends bt> {
    private static final String[] fo = {MimeTypes.VIDEO_MP4, "application/vnd.apple.mpegurl", "application/x-mpegurl"};
    private static final String[] fp = {"linkTxt"};
    private final a adConfig;
    private final Context context;
    private String ctaText;
    private final bp fi;
    private boolean fu;
    private bp fv;
    private final ArrayList<cy> ds = new ArrayList<>();
    private final ArrayList<cx> fq = new ArrayList<>();
    private final ArrayList<bz> fr = new ArrayList<>();
    private final ArrayList<cy> fs = new ArrayList<>();
    private final ArrayList<cf<T>> ft = new ArrayList<>();

    private ec(a aVar, bp bpVar, Context context) {
        this.adConfig = aVar;
        this.fi = bpVar;
        this.context = context;
    }

    private static String R(String str) {
        return str.replaceAll("&amp;", Constants.RequestParameters.AMPERSAND).replaceAll("&lt;", "<").replaceAll("&gt;", ">").trim();
    }

    public static <T extends bt> ec<T> a(a aVar, bp bpVar, Context context) {
        return new ec<>(aVar, bpVar, context);
    }

    private static String a(String str, XmlPullParser xmlPullParser) {
        return xmlPullParser.getAttributeValue(null, str);
    }

    private void a(float f, String str, by byVar) {
        cx cxVarJ = cx.J(str);
        if (byVar == null || byVar.getDuration() <= 0.0f) {
            cxVarJ.m(f);
            this.fq.add(cxVarJ);
        } else {
            cxVarJ.l(byVar.getDuration() * (f / 100.0f));
            byVar.getStatHolder().b(cxVarJ);
        }
    }

    private void a(String str, String str2, by byVar) {
        if (byVar == null) {
            this.fs.add(cy.c(str, str2));
        } else {
            byVar.getStatHolder().b(cy.c(str, str2));
        }
    }

    private static void a(XmlPullParser xmlPullParser) {
        if (e(xmlPullParser) != 2) {
            return;
        }
        int i = 1;
        while (i != 0) {
            int iB = b(xmlPullParser);
            if (iB == 2) {
                i++;
            } else if (iB == 3) {
                i--;
            }
        }
    }

    private void a(XmlPullParser xmlPullParser, int i) {
        String strC = null;
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("Impression".equals(name)) {
                    j(xmlPullParser);
                } else if ("Creatives".equals(name)) {
                    k(xmlPullParser);
                } else if ("Extensions".equals(name)) {
                    i(xmlPullParser);
                } else if ("VASTAdTagURI".equals(name)) {
                    strC = c(xmlPullParser);
                } else {
                    a(xmlPullParser);
                }
            }
        }
        if (strC == null) {
            ae.a("got VAST wrapper, but no vastAdTagUri");
            return;
        }
        bp bpVarP = bp.p(strC);
        this.fv = bpVarP;
        bpVarP.f(i + 1);
        this.fv.c(this.ds);
        bp bpVar = this.fv;
        String ctaText = this.ctaText;
        if (ctaText == null) {
            ctaText = this.fi.getCtaText();
        }
        bpVar.setCtaText(ctaText);
        this.fv.b(this.fr);
        this.fv.a(this.fi.bg());
        this.fv.b(this.fi.bh());
        this.fv.c(this.fi.bi());
        this.fv.d(this.fi.bj());
        this.fv.e(this.fi.bk());
        this.fv.f(this.fi.bm());
        this.fv.g(this.fi.bn());
        this.fv.setAllowCloseDelay(this.fi.getAllowCloseDelay());
        this.fv.h(this.fi.bo());
        cz czVarBl = this.fv.bl();
        czVarBl.e(this.fs);
        czVarBl.f(this.fq);
        czVarBl.a(this.fi.bl(), -1.0f);
        this.fi.b(this.fv);
    }

    private void a(XmlPullParser xmlPullParser, by byVar) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String strA = a("event", xmlPullParser);
                    String strA2 = a("offset", xmlPullParser);
                    if (strA != null) {
                        if (!NotificationCompat.CATEGORY_PROGRESS.equals(strA) || TextUtils.isEmpty(strA2)) {
                            c(strA, c(xmlPullParser), byVar);
                        } else if (strA2.endsWith("%")) {
                            try {
                                a(Integer.parseInt(strA2.replace("%", "")), c(xmlPullParser), byVar);
                            } catch (Throwable unused) {
                                ae.a("Unable to parse progress stat with value " + strA2);
                            }
                        } else {
                            b(strA2, c(xmlPullParser), byVar);
                        }
                    }
                    ae.a("Added VAST tracking \"" + strA + "\"");
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private void a(XmlPullParser xmlPullParser, cf cfVar, String str) {
        while (d(xmlPullParser) == 2) {
            String name = xmlPullParser.getName();
            if (e(xmlPullParser) == 2) {
                if ("Duration".equals(name)) {
                    if (cfVar == null) {
                        continue;
                    } else if (!a(xmlPullParser, cfVar)) {
                        return;
                    } else {
                        b(cfVar, str);
                    }
                } else if ("TrackingEvents".equals(name)) {
                    a(xmlPullParser, (by) cfVar);
                } else if ("MediaFiles".equals(name)) {
                    if (cfVar == null) {
                        continue;
                    } else {
                        c(xmlPullParser, cfVar);
                        if (cfVar.getMediaData() == null) {
                            ae.a("Unable to find valid mediafile!");
                            return;
                        }
                    }
                } else if ("VideoClicks".equals(name)) {
                    b(xmlPullParser, cfVar);
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private void a(XmlPullParser xmlPullParser, String str) {
        if ("linkTxt".equals(str)) {
            String strC = c(xmlPullParser);
            this.ctaText = ip.decode(strC);
            ae.a("VAST linkTxt raw text: " + strC);
        }
    }

    private void a(XmlPullParser xmlPullParser, String str, String str2) {
        while (d(xmlPullParser) == 2) {
            b(xmlPullParser, str, str2);
        }
    }

    private boolean a(XmlPullParser xmlPullParser, cf cfVar) {
        float fT;
        try {
            fT = T(c(xmlPullParser));
        } catch (Throwable unused) {
            fT = 0.0f;
        }
        if (fT <= 0.0f) {
            return false;
        }
        cfVar.setDuration(fT);
        return true;
    }

    private static int b(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.next();
        } catch (Throwable th) {
            ae.a(th.getMessage());
            return Integer.MIN_VALUE;
        }
    }

    private void b(String str, String str2, by byVar) {
        float fT;
        try {
            fT = T(str);
        } catch (Throwable unused) {
            fT = -1.0f;
        }
        if (fT < 0.0f) {
            ae.a("Unable to parse progress stat with value " + str);
            return;
        }
        cx cxVarJ = cx.J(str2);
        cxVarJ.l(fT);
        if (byVar != null) {
            byVar.getStatHolder().b(cxVarJ);
        } else {
            this.fs.add(cxVarJ);
        }
    }

    private void b(String str, String str2, String str3) {
        ae.a("Vast parser error " + str2 + " with banner Id " + str + ": " + str3);
    }

    private void b(XmlPullParser xmlPullParser, cf cfVar) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("ClickThrough".equals(name)) {
                    if (cfVar != null) {
                        String strC = c(xmlPullParser);
                        if (!TextUtils.isEmpty(strC)) {
                            cfVar.setTrackingLink(R(strC));
                        }
                    }
                } else if ("ClickTracking".equals(name)) {
                    String strC2 = c(xmlPullParser);
                    if (!TextUtils.isEmpty(strC2)) {
                        this.fs.add(cy.c(TJAdUnitConstants.String.CLICK, strC2));
                    }
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private void b(XmlPullParser xmlPullParser, String str) {
        String id;
        String str2;
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                cf<T> cfVarNewBanner = null;
                String str3 = null;
                if ("Linear".equals(name)) {
                    if (!this.fu) {
                        cfVarNewBanner = cf.newBanner();
                        cfVarNewBanner.setId(str != null ? str : "");
                    }
                    a(xmlPullParser, cfVarNewBanner, a("skipoffset", xmlPullParser));
                    if (cfVarNewBanner != null) {
                        if (cfVarNewBanner.getDuration() <= 0.0f) {
                            id = cfVarNewBanner.getId();
                            str2 = "VAST has no valid Duration";
                        } else if (cfVarNewBanner.getMediaData() != null) {
                            this.ft.add(cfVarNewBanner);
                        } else {
                            id = cfVarNewBanner.getId();
                            str2 = "VAST has no valid mediaData";
                        }
                        b(id, "Required field", str2);
                    }
                } else if (name == null || !name.equals("CompanionAds")) {
                    a(xmlPullParser);
                } else {
                    String strA = a("required", xmlPullParser);
                    if (strA == null || TtmlNode.COMBINE_ALL.equals(strA) || "any".equals(strA) || "none".equals(strA)) {
                        str3 = strA;
                    } else {
                        b(str, "Bad value", "Wrong companion required attribute:" + strA);
                    }
                    a(xmlPullParser, str, str3);
                }
            }
        }
    }

    private void b(XmlPullParser xmlPullParser, String str, String str2) {
        if (e(xmlPullParser) != 2) {
            return;
        }
        String name = xmlPullParser.getName();
        if (name == null || !name.equals("Companion")) {
            a(xmlPullParser);
            return;
        }
        String strA = a("width", xmlPullParser);
        String strA2 = a("height", xmlPullParser);
        String strA3 = a("id", xmlPullParser);
        bz bzVarNewBanner = bz.newBanner();
        if (strA3 == null) {
            strA3 = "";
        }
        bzVarNewBanner.setId(strA3);
        try {
            bzVarNewBanner.setWidth(Integer.parseInt(strA));
            bzVarNewBanner.setHeight(Integer.parseInt(strA2));
        } catch (Throwable unused) {
            b(str, "Bad value", "Unable  to convert required companion attributes, width = " + strA + " height = " + strA2);
        }
        bzVarNewBanner.setRequired(str2);
        String strA4 = a("assetWidth", xmlPullParser);
        String strA5 = a("assetHeight", xmlPullParser);
        try {
            if (!TextUtils.isEmpty(strA4)) {
                bzVarNewBanner.setAssetWidth(Integer.parseInt(strA4));
            }
            if (!TextUtils.isEmpty(strA5)) {
                bzVarNewBanner.setAssetHeight(Integer.parseInt(strA5));
            }
        } catch (Throwable th) {
            ae.a("wrong VAST asset dimensions: " + th.getMessage());
        }
        String strA6 = a("expandedWidth", xmlPullParser);
        String strA7 = a("expandedHeight", xmlPullParser);
        try {
            if (!TextUtils.isEmpty(strA6)) {
                bzVarNewBanner.setExpandedWidth(Integer.parseInt(strA6));
            }
            if (!TextUtils.isEmpty(strA7)) {
                bzVarNewBanner.setExpandedHeight(Integer.parseInt(strA7));
            }
        } catch (Throwable th2) {
            ae.a("wrong VAST expanded dimensions " + th2.getMessage());
        }
        bzVarNewBanner.setAdSlotID(a("adSlotID", xmlPullParser));
        bzVarNewBanner.setApiFramework(a("apiFramework", xmlPullParser));
        this.fr.add(bzVarNewBanner);
        while (d(xmlPullParser) == 2) {
            String name2 = xmlPullParser.getName();
            if ("StaticResource".equals(name2)) {
                bzVarNewBanner.setStaticResource(ip.decode(c(xmlPullParser)));
            } else if ("HTMLResource".equals(name2)) {
                bzVarNewBanner.setHtmlResource(ip.decode(c(xmlPullParser)));
            } else if ("IFrameResource".equals(name2)) {
                bzVarNewBanner.setIframeResource(ip.decode(c(xmlPullParser)));
            } else if ("CompanionClickThrough".equals(name2)) {
                String strC = c(xmlPullParser);
                if (!TextUtils.isEmpty(strC)) {
                    bzVarNewBanner.setTrackingLink(R(strC));
                }
            } else if ("CompanionClickTracking".equals(name2)) {
                String strC2 = c(xmlPullParser);
                if (!TextUtils.isEmpty(strC2)) {
                    bzVarNewBanner.getStatHolder().b(cy.c(TJAdUnitConstants.String.CLICK, strC2));
                }
            } else if ("TrackingEvents".equals(name2)) {
                a(xmlPullParser, bzVarNewBanner);
            } else {
                a(xmlPullParser);
            }
        }
    }

    private static String c(XmlPullParser xmlPullParser) {
        String text;
        if (b(xmlPullParser) == 4) {
            text = xmlPullParser.getText();
            d(xmlPullParser);
        } else {
            ae.a("No text: " + xmlPullParser.getName());
            text = "";
        }
        return text.trim();
    }

    private void c(String str, String str2, by byVar) {
        String str3;
        float f;
        String str4 = "playbackStarted";
        if (!"start".equalsIgnoreCase(str)) {
            if ("firstQuartile".equalsIgnoreCase(str)) {
                f = 25.0f;
            } else if ("midpoint".equalsIgnoreCase(str)) {
                f = 50.0f;
            } else if ("thirdQuartile".equalsIgnoreCase(str)) {
                f = 75.0f;
            } else if ("complete".equalsIgnoreCase(str)) {
                f = 100.0f;
            } else if (!Tracker.Events.CREATIVE_VIEW.equalsIgnoreCase(str)) {
                if ("mute".equalsIgnoreCase(str)) {
                    str3 = "volumeOff";
                } else if ("unmute".equalsIgnoreCase(str)) {
                    str3 = "volumeOn";
                } else if (Tracker.Events.CREATIVE_PAUSE.equalsIgnoreCase(str)) {
                    str3 = "playbackPaused";
                } else if (Tracker.Events.CREATIVE_RESUME.equalsIgnoreCase(str)) {
                    str3 = "playbackResumed";
                } else if (Tracker.Events.CREATIVE_FULLSCREEN.equalsIgnoreCase(str)) {
                    str3 = "fullscreenOn";
                } else if ("exitFullscreen".equalsIgnoreCase(str)) {
                    str3 = "fullscreenOff";
                } else {
                    str4 = "closedByUser";
                    if (!Tracker.Events.CREATIVE_SKIP.equalsIgnoreCase(str)) {
                        if ("error".equalsIgnoreCase(str)) {
                            a("error", str2, byVar);
                            return;
                        } else if ("ClickTracking".equalsIgnoreCase(str)) {
                            str3 = TJAdUnitConstants.String.CLICK;
                        } else if (!"close".equalsIgnoreCase(str) && !"closeLinear".equalsIgnoreCase(str)) {
                            return;
                        }
                    }
                }
                a(str3, str2, byVar);
                return;
            }
            a(f, str2, byVar);
            return;
        }
        a(str4, str2, byVar);
    }

    private void c(XmlPullParser xmlPullParser, cf cfVar) {
        if ("instreamads".equals(this.adConfig.getFormat()) || Tracker.Events.CREATIVE_FULLSCREEN.equals(this.adConfig.getFormat()) || "rewarded".equals(this.adConfig.getFormat())) {
            e(xmlPullParser, cfVar);
        } else if ("instreamaudioads".equals(this.adConfig.getFormat())) {
            d(xmlPullParser, cfVar);
        }
    }

    private void cW() {
        ArrayList<cy> arrayListBd = this.fi.bd();
        if (arrayListBd != null) {
            this.ds.addAll(arrayListBd);
        }
        ArrayList<bz> companionBanners = this.fi.getCompanionBanners();
        if (companionBanners != null) {
            this.fr.addAll(companionBanners);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f A[LOOP:1: B:13:0x0049->B:15:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0072 A[LOOP:2: B:17:0x006c->B:19:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083 A[SYNTHETIC] */
    private void cX() {
        String ctaText;
        Iterator<bz> it;
        for (int i = 0; i < this.ft.size(); i++) {
            cf<T> cfVar = this.ft.get(i);
            cz statHolder = cfVar.getStatHolder();
            statHolder.a(this.fi.bl(), cfVar.getDuration());
            if (TextUtils.isEmpty(this.ctaText)) {
                if (!TextUtils.isEmpty(this.fi.getCtaText())) {
                    ctaText = this.fi.getCtaText();
                }
                for (cx cxVar : this.fq) {
                    a(cxVar.cv(), cxVar.getUrl(), cfVar);
                }
                statHolder.e(this.fs);
                it = this.fr.iterator();
                while (it.hasNext()) {
                    cfVar.addCompanion(it.next());
                }
                if (i == 0) {
                    statHolder.e(this.ds);
                }
            } else {
                ctaText = this.ctaText;
            }
            cfVar.setCtaText(ctaText);
            while (r3.hasNext()) {
                a(cxVar.cv(), cxVar.getUrl(), cfVar);
            }
            statHolder.e(this.fs);
            it = this.fr.iterator();
            while (it.hasNext()) {
                cfVar.addCompanion(it.next());
            }
            if (i == 0) {
                statHolder.e(this.ds);
            }
        }
    }

    private static int d(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.nextTag();
        } catch (Throwable th) {
            ae.a(th.getMessage());
            return Integer.MIN_VALUE;
        }
    }

    private void d(XmlPullParser xmlPullParser, cf<AudioData> cfVar) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                if ("MediaFile".equals(xmlPullParser.getName())) {
                    String strA = a("type", xmlPullParser);
                    String strA2 = a("bitrate", xmlPullParser);
                    String strR = R(c(xmlPullParser));
                    AudioData audioData = null;
                    if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strR) && strA.toLowerCase(Locale.ROOT).trim().startsWith(MimeTypes.BASE_TYPE_AUDIO)) {
                        int i = 0;
                        if (strA2 != null) {
                            try {
                                i = Integer.parseInt(strA2);
                            } catch (Throwable unused) {
                            }
                        }
                        AudioData audioDataNewAudioData = AudioData.newAudioData(strR);
                        audioDataNewAudioData.setBitrate(i);
                        audioData = audioDataNewAudioData;
                    }
                    if (audioData == null) {
                        ae.a("Skipping unsupported VAST file (mimetype=" + strA + ",url=" + strR);
                    } else {
                        cfVar.setMediaData(audioData);
                    }
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private static int e(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.getEventType();
        } catch (Throwable th) {
            ae.a(th.getMessage());
            return Integer.MIN_VALUE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0088 A[SYNTHETIC] */
    private void e(XmlPullParser xmlPullParser, cf<VideoData> cfVar) {
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                if ("MediaFile".equals(xmlPullParser.getName())) {
                    String strA = a("type", xmlPullParser);
                    String strA2 = a("bitrate", xmlPullParser);
                    String strA3 = a("width", xmlPullParser);
                    String strA4 = a("height", xmlPullParser);
                    String strR = R(c(xmlPullParser));
                    VideoData videoDataNewVideoData = null;
                    if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strR)) {
                        int i3 = 0;
                        for (String str : fo) {
                            if (str.equals(strA)) {
                                if (strA3 != null) {
                                    try {
                                        i = Integer.parseInt(strA3);
                                    } catch (Throwable unused) {
                                        i = 0;
                                        i2 = 0;
                                        if (i <= 0) {
                                            break;
                                        }
                                        videoDataNewVideoData = VideoData.newVideoData(strR, i, i2);
                                        videoDataNewVideoData.setBitrate(i3);
                                        break;
                                        if (videoDataNewVideoData == null) {
                                            ae.a("Skipping unsupported VAST file (mimeType=" + strA + ",width=" + strA3 + ",height=" + strA4 + ",url=" + strR);
                                        } else {
                                            arrayList.add(videoDataNewVideoData);
                                        }
                                    }
                                } else {
                                    i = 0;
                                }
                                if (strA4 != null) {
                                    try {
                                        i2 = Integer.parseInt(strA4);
                                    } catch (Throwable unused2) {
                                        i2 = 0;
                                    }
                                } else {
                                    i2 = 0;
                                }
                                if (strA2 != null) {
                                    try {
                                        i3 = Integer.parseInt(strA2);
                                    } catch (Throwable unused3) {
                                    }
                                }
                                if (i <= 0 && i2 > 0) {
                                    videoDataNewVideoData = VideoData.newVideoData(strR, i, i2);
                                    videoDataNewVideoData.setBitrate(i3);
                                    break;
                                } else {
                                    break;
                                    break;
                                }
                            }
                        }
                    }
                    if (videoDataNewVideoData == null) {
                        ae.a("Skipping unsupported VAST file (mimeType=" + strA + ",width=" + strA3 + ",height=" + strA4 + ",url=" + strR);
                    } else {
                        arrayList.add(videoDataNewVideoData);
                    }
                } else {
                    a(xmlPullParser);
                }
            }
        }
        cfVar.setMediaData(VideoData.chooseBest(arrayList, this.adConfig.getVideoQuality()));
    }

    private void f(XmlPullParser xmlPullParser) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2 && "Ad".equals(xmlPullParser.getName())) {
                g(xmlPullParser);
            }
        }
    }

    private void g(XmlPullParser xmlPullParser) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("Wrapper".equals(name)) {
                    this.fu = true;
                    ae.a("VAST file contains wrapped ad information.");
                    int iBe = this.fi.be();
                    if (iBe < 5) {
                        a(xmlPullParser, iBe);
                    } else {
                        ae.a("got VAST wrapper, but max redirects limit exceeded");
                        a(xmlPullParser);
                    }
                } else if ("InLine".equals(name)) {
                    this.fu = false;
                    ae.a("VAST file contains inline ad information.");
                    h(xmlPullParser);
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private void h(XmlPullParser xmlPullParser) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("Impression".equals(name)) {
                    j(xmlPullParser);
                } else if (name != null && name.equals("Creatives")) {
                    k(xmlPullParser);
                } else if (name == null || !name.equals("Extensions")) {
                    a(xmlPullParser);
                } else {
                    i(xmlPullParser);
                }
            }
        }
        cX();
    }

    private void i(XmlPullParser xmlPullParser) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                if ("Extension".equals(xmlPullParser.getName())) {
                    String strA = a("type", xmlPullParser);
                    for (String str : fp) {
                        if (str.equals(strA)) {
                            a(xmlPullParser, strA);
                        } else {
                            a(xmlPullParser);
                        }
                    }
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private void j(XmlPullParser xmlPullParser) {
        String strC = c(xmlPullParser);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        this.ds.add(cy.c("playbackStarted", strC));
        ae.a("Impression tracker url for wrapper: " + strC);
    }

    private void k(XmlPullParser xmlPullParser) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                if ("Creative".equals(xmlPullParser.getName())) {
                    b(xmlPullParser, a("id", xmlPullParser));
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    public void S(String str) {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        try {
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            cW();
            for (int iE = e(xmlPullParserNewPullParser); iE != 1 && iE != Integer.MIN_VALUE; iE = b(xmlPullParserNewPullParser)) {
                if (iE == 2 && "VAST".equalsIgnoreCase(xmlPullParserNewPullParser.getName())) {
                    f(xmlPullParserNewPullParser);
                }
            }
        } catch (Throwable th) {
            ae.a("Unable to parse VAST: " + th.getMessage());
        }
    }

    float T(String str) {
        String strSubstring;
        long j = 0;
        try {
            if (str.contains(".")) {
                int iIndexOf = str.indexOf(".");
                j = Long.parseLong(str.substring(iIndexOf + 1));
                if (j > 1000) {
                    return -1.0f;
                }
                strSubstring = str.substring(0, iIndexOf);
            } else {
                strSubstring = str;
            }
            String[] strArrSplit = strSubstring.split(":", 3);
            long j2 = Integer.parseInt(strArrSplit[0]);
            long j3 = Integer.parseInt(strArrSplit[1]);
            long j4 = Integer.parseInt(strArrSplit[2]);
            if (j2 >= 24 || j3 >= 60 || j4 >= 60) {
                return -1.0f;
            }
            Long.signum(j4);
            return (((j + (j4 * 1000)) + (j3 * DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS)) + (j2 * 3600000)) / 1000.0f;
        } catch (Throwable unused) {
            return -1.0f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0064  */
    void b(cf cfVar, String str) {
        float fT;
        if (str == null) {
            fT = -1.0f;
        } else if (str.contains("%")) {
            int i = Integer.parseInt(str.substring(0, str.length() - 1));
            ae.a("Linear skipoffset is " + str + " [%]");
            fT = (cfVar.getDuration() / 100.0f) * ((float) i);
        } else if (str.contains(":")) {
            try {
                fT = T(str);
            } catch (Throwable unused) {
                b(cfVar.getId(), "Bad value", "Failed to convert ISO time skipoffset string " + str);
                fT = -1.0f;
            }
        } else {
            fT = -1.0f;
        }
        if (fT > 0.0f) {
            cfVar.setAllowCloseDelay(fT);
        }
    }

    public ArrayList<cf<T>> cU() {
        return this.ft;
    }

    public bp cV() {
        return this.fv;
    }
}
