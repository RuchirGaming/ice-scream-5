package com.applovin.impl.sdk.e;

import android.net.Uri;
import android.os.Bundle;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.text.Typography;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
abstract class c extends a implements com.applovin.impl.mediation.h.a {
    protected final com.applovin.impl.sdk.a.g a;
    private AppLovinAdLoadListener c;
    private final com.applovin.impl.sdk.p d;
    private final Collection<Character> e;
    private final com.applovin.impl.sdk.d.e f;
    private boolean g;

    c(String str, com.applovin.impl.sdk.a.g gVar, com.applovin.impl.sdk.k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super(str, kVar);
        if (gVar == null) {
            throw new IllegalArgumentException("No ad specified.");
        }
        this.a = gVar;
        this.c = appLovinAdLoadListener;
        this.d = kVar.Y();
        this.e = j();
        this.f = new com.applovin.impl.sdk.d.e();
    }

    private Uri a(Uri uri, String str) {
        StringBuilder sb;
        String str2;
        if (uri != null) {
            String string = uri.toString();
            if (StringUtils.isValidString(string)) {
                a("Caching " + str + " image...");
                return g(string);
            }
            sb = new StringBuilder();
            sb.append("Failed to cache ");
            sb.append(str);
            str2 = " image";
        } else {
            sb = new StringBuilder();
            sb.append("No ");
            sb.append(str);
            str2 = " image to cache";
        }
        sb.append(str2);
        a(sb.toString());
        return null;
    }

    private Uri a(String str, String str2) {
        StringBuilder sb;
        String strReplace = str2.replace("/", "_");
        String strK = this.a.K();
        if (StringUtils.isValidString(strK)) {
            strReplace = strK + strReplace;
        }
        File fileA = this.d.a(strReplace, this.b.J());
        if (fileA == null) {
            return null;
        }
        if (fileA.exists()) {
            this.f.b(fileA.length());
            sb = new StringBuilder();
        } else {
            if (!this.d.a(fileA, str + str2, Arrays.asList(str), this.f)) {
                return null;
            }
            sb = new StringBuilder();
        }
        sb.append("file://");
        sb.append(fileA.getAbsolutePath());
        return Uri.parse(sb.toString());
    }

    private Uri g(String str) {
        return b(str, this.a.J(), true);
    }

    private Collection<Character> j() {
        HashSet hashSet = new HashSet();
        for (char c : ((String) this.b.a(com.applovin.impl.sdk.c.b.bh)).toCharArray()) {
            hashSet.add(Character.valueOf(c));
        }
        hashSet.add(Character.valueOf(Typography.quote));
        return hashSet;
    }

    Uri a(String str, List<String> list, boolean z) {
        String str2;
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        a("Caching video " + str + "...");
        String strA = this.d.a(f(), str, this.a.K(), list, z, this.f);
        if (!StringUtils.isValidString(strA)) {
            d("Failed to cache video");
            h();
            Bundle bundle = new Bundle();
            bundle.putLong("ad_id", this.a.getAdIdNumber());
            bundle.putInt("load_response_code", this.f.j());
            Exception excI = this.f.i();
            if (excI != null) {
                bundle.putString("load_exception_message", excI.getMessage());
            }
            this.b.af().a(bundle, "video_caching_failed");
            return null;
        }
        File fileA = this.d.a(strA, f());
        if (fileA != null) {
            Uri uriFromFile = Uri.fromFile(fileA);
            if (uriFromFile != null) {
                a("Finish caching video for ad #" + this.a.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + strA);
                return uriFromFile;
            }
            str2 = "Unable to create URI from cached video file = " + fileA;
        } else {
            str2 = "Unable to cache video = " + str + "Video file was missing or null";
        }
        d(str2);
        return null;
    }

    String a(String str, List<String> list) throws Throwable {
        if (StringUtils.isValidString(str)) {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                a("Nothing to cache, skipping...");
                return null;
            }
            String lastPathSegment = uri.getLastPathSegment();
            if (StringUtils.isValidString(this.a.K())) {
                lastPathSegment = this.a.K() + lastPathSegment;
            }
            File fileA = this.d.a(lastPathSegment, f());
            ByteArrayOutputStream byteArrayOutputStreamA = (fileA == null || !fileA.exists()) ? null : this.d.a(fileA);
            if (byteArrayOutputStreamA == null) {
                byteArrayOutputStreamA = this.d.a(str, list, true, this.f);
                if (byteArrayOutputStreamA != null) {
                    this.d.a(byteArrayOutputStreamA, fileA);
                    this.f.a(byteArrayOutputStreamA.size());
                }
            } else {
                this.f.b(byteArrayOutputStreamA.size());
            }
            try {
                return byteArrayOutputStreamA.toString(C.UTF8_NAME);
            } catch (UnsupportedEncodingException e) {
                a("UTF-8 encoding not supported.", e);
            } catch (Throwable th) {
                a("String resource at " + str + " failed to load.", th);
                return null;
            }
        }
        return null;
    }

    String a(String str, List<String> list, com.applovin.impl.sdk.a.g gVar) {
        StringBuilder sb;
        if (!StringUtils.isValidString(str)) {
            return str;
        }
        if (!((Boolean) this.b.a(com.applovin.impl.sdk.c.b.bi)).booleanValue()) {
            a("Resource caching is disabled, skipping cache...");
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str);
        boolean zShouldCancelHtmlCachingIfShown = gVar.shouldCancelHtmlCachingIfShown();
        boolean zAN = gVar.aN();
        for (String str2 : list) {
            int iIndexOf = 0;
            int i = 0;
            while (iIndexOf < sb2.length()) {
                if (b()) {
                    return str;
                }
                iIndexOf = sb2.indexOf(str2, i);
                if (iIndexOf == -1) {
                    break;
                }
                int length = sb2.length();
                int i2 = iIndexOf;
                while (!this.e.contains(Character.valueOf(sb2.charAt(i2))) && i2 < length) {
                    i2++;
                }
                if (i2 <= iIndexOf || i2 == length) {
                    d("Unable to cache resource; ad HTML is invalid.");
                    return str;
                }
                String strSubstring = sb2.substring(str2.length() + iIndexOf, i2);
                if (!StringUtils.isValidString(strSubstring)) {
                    sb = new StringBuilder();
                    sb.append("Skip caching of non-resource ");
                } else {
                    if (zShouldCancelHtmlCachingIfShown && gVar.hasShown()) {
                        a("Cancelling HTML caching due to ad being shown already");
                        this.f.a();
                        return str;
                    }
                    if (zAN) {
                        if (gVar.d().equals(str2 + strSubstring)) {
                            sb = new StringBuilder();
                            sb.append("Postponing caching for \"");
                            sb.append(strSubstring);
                            strSubstring = "\" video resource";
                        }
                        i = i2;
                    }
                    Uri uriA = a(str2, strSubstring);
                    if (uriA != null) {
                        sb2.replace(iIndexOf, i2, uriA.toString());
                        gVar.b(uriA);
                        this.f.e();
                    } else {
                        this.f.f();
                    }
                    i = i2;
                }
                sb.append(strSubstring);
                a(sb.toString());
                i = i2;
            }
        }
        return sb2.toString();
    }

    protected void a() {
        this.b.F().b(this);
    }

    @Override // com.applovin.impl.mediation.h.a
    public void a(com.applovin.impl.mediation.a.a aVar) {
        if (aVar.e().equalsIgnoreCase(this.a.M())) {
            d("Updating flag for timeout...");
            this.g = true;
        }
        this.b.F().b(this);
    }

    void a(AppLovinAdBase appLovinAdBase) {
        com.applovin.impl.sdk.d.d.a(this.f, appLovinAdBase, this.b);
    }

    Uri b(String str, List<String> list, boolean z) {
        String str2;
        try {
            String strA = this.d.a(f(), str, this.a.K(), list, z, this.f);
            if (!StringUtils.isValidString(strA)) {
                return null;
            }
            File fileA = this.d.a(strA, f());
            if (fileA != null) {
                Uri uriFromFile = Uri.fromFile(fileA);
                if (uriFromFile != null) {
                    return uriFromFile;
                }
                str2 = "Unable to extract Uri from image file";
            } else {
                str2 = "Unable to retrieve File from cached image filename = " + strA;
            }
            d(str2);
            return null;
        } catch (Throwable th) {
            a("Failed to cache image at url = " + str, th);
            return null;
        }
    }

    protected boolean b() {
        return this.g;
    }

    void c() {
        a("Caching mute images...");
        Uri uriA = a(this.a.aE(), "mute");
        if (uriA != null) {
            this.a.c(uriA);
        }
        Uri uriA2 = a(this.a.aF(), "unmute");
        if (uriA2 != null) {
            this.a.d(uriA2);
        }
        a("Ad updated with muteImageFilename = " + this.a.aE() + ", unmuteImageFilename = " + this.a.aF());
    }

    Uri e(String str) {
        return a(str, this.a.J(), true);
    }

    String f(final String str) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        com.applovin.impl.sdk.network.c cVarA = com.applovin.impl.sdk.network.c.a(this.b).a(str).b("GET").a("").a(0).a();
        final AtomicReference atomicReference = new AtomicReference(null);
        this.b.P().a(cVarA, new com.applovin.impl.sdk.network.b.a(), new com.applovin.impl.sdk.network.b.c<String>() { // from class: com.applovin.impl.sdk.e.c.1
            @Override // com.applovin.impl.sdk.network.b.c
            public void a(int i, String str2) {
                c.this.d("Failed to load resource from '" + str + "'");
            }

            @Override // com.applovin.impl.sdk.network.b.c
            public void a(String str2, int i) {
                atomicReference.set(str2);
            }
        });
        String str2 = (String) atomicReference.get();
        if (str2 != null) {
            this.f.a(str2.length());
        }
        return str2;
    }

    void h() {
        AppLovinAdLoadListener appLovinAdLoadListener = this.c;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.failedToReceiveAd(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
            this.c = null;
        }
    }

    void i() {
        a("Rendered new ad:" + this.a);
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.e.c.2
            @Override // java.lang.Runnable
            public void run() {
                if (c.this.c != null) {
                    c.this.c.adReceived(c.this.a);
                    c.this.c = null;
                }
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.L()) {
            a("Subscribing to timeout events...");
            this.b.F().a(this);
        }
    }
}
