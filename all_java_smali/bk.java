package com.my.target;

import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.net.URI;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bk {
    private final String cT;
    private final WebViewClient cU = new b();
    private a cV;
    private ga cW;
    private boolean cX;
    private boolean cY;

    public interface a {
        boolean a(int i, int i2, int i3, int i4, boolean z, int i5);

        boolean a(ConsoleMessage consoleMessage, bk bkVar);

        boolean a(String str, JsResult jsResult);

        boolean a(boolean z, bm bmVar);

        void aN();

        void aO();

        boolean aP();

        void b(Uri uri);

        boolean b(float f, float f2);

        void c(bk bkVar);

        boolean c(Uri uri);

        boolean m(String str);

        void onClose();

        void onVisibilityChanged(boolean z);
    }

    class b extends WebViewClient {
        private b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            bk.this.aM();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            ae.a("Error: " + str);
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            bk.this.a(webResourceRequest.getUrl());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            bk.this.a(Uri.parse(str));
            return true;
        }
    }

    public static class c {
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static int n(String str) {
            if (str == null) {
                return 53;
            }
            byte b = -1;
            switch (str.hashCode()) {
                case -1364013995:
                    if (str.equals(TtmlNode.CENTER)) {
                        b = 1;
                    }
                    break;
                case -1314880604:
                    if (str.equals("top-right")) {
                        b = 6;
                    }
                    break;
                case -1012429441:
                    if (str.equals(Constants.ForceClosePosition.TOP_LEFT)) {
                        b = 0;
                    }
                    break;
                case -655373719:
                    if (str.equals(Constants.ForceClosePosition.BOTTOM_LEFT)) {
                        b = 2;
                    }
                    break;
                case 1163912186:
                    if (str.equals(Constants.ForceClosePosition.BOTTOM_RIGHT)) {
                        b = 3;
                    }
                    break;
                case 1288627767:
                    if (str.equals("bottom-center")) {
                        b = 5;
                    }
                    break;
                case 1755462605:
                    if (str.equals("top-center")) {
                        b = 4;
                    }
                    break;
            }
            if (b == 0) {
                return 51;
            }
            if (b == 1) {
                return 17;
            }
            if (b == 2) {
                return 83;
            }
            if (b == 3) {
                return 85;
            }
            if (b != 4) {
                return b != 5 ? 53 : 81;
            }
            return 49;
        }
    }

    class d extends WebChromeClient {
        private d() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return bk.this.cV != null ? bk.this.cV.a(consoleMessage, bk.this) : super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            return bk.this.cV != null ? bk.this.cV.a(str2, jsResult) : super.onJsAlert(webView, str, str2, jsResult);
        }
    }

    class e implements ga.a {
        private e() {
        }

        @Override // com.my.target.ga.a
        public void aN() {
            if (bk.this.cV != null) {
                bk.this.cV.aN();
            }
        }

        @Override // com.my.target.ga.a
        public void onVisibilityChanged(boolean z) {
            if (bk.this.cV != null) {
                bk.this.cV.onVisibilityChanged(z);
            }
        }
    }

    private bk(String str) {
        this.cT = str;
    }

    private String a(Rect rect) {
        return rect.left + "," + rect.top + "," + rect.width() + "," + rect.height();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aM() {
        if (this.cX) {
            return;
        }
        this.cX = true;
        a aVar = this.cV;
        if (aVar != null) {
            aVar.c(this);
        }
    }

    private String b(Rect rect) {
        return rect.width() + "," + rect.height();
    }

    public static bk g(String str) {
        return new bk(str);
    }

    private void k(String str) {
        l("mraidbridge.nativeComplete(" + JSONObject.quote(str) + ")");
    }

    private void l(String str) {
        if (this.cW == null) {
            ae.a("Attempted to inject Javascript into MRAID WebView while was not attached:\n\t" + str);
            return;
        }
        String str2 = "javascript:window." + str + ";";
        ae.a("Injecting Javascript into MRAID WebView " + hashCode() + ": " + str2);
        this.cW.loadUrl(str2);
    }

    void a(Uri uri) {
        a aVar;
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if ("mytarget".equals(scheme)) {
            if ("onloadmraidjs".equals(host)) {
                ae.a("MraidBridge: JS call onLoad");
            }
            ae.a("MraidBridge: got mytarget scheme " + uri);
            return;
        }
        if (!"mraid".equals(scheme)) {
            try {
                new URI(uri.toString());
                ga gaVar = this.cW;
                if (gaVar == null || !gaVar.dX() || (aVar = this.cV) == null) {
                    return;
                }
                aVar.b(uri);
                return;
            } catch (Throwable unused) {
                ae.a("Invalid MRAID URL: " + uri);
                a("", "Mraid command sent an invalid URL");
                return;
            }
        }
        if (host.contains(",")) {
            host = host.substring(0, host.indexOf(",")).trim();
        }
        ae.a("Got mraid command " + uri);
        String string = uri.toString();
        JSONObject jSONObject = null;
        bl blVar = new bl(host, this.cT);
        k(blVar.toString());
        int iIndexOf = string.indexOf("{");
        int iLastIndexOf = string.lastIndexOf("}") + 1;
        if (iIndexOf >= 0 && iLastIndexOf > 0 && iIndexOf < iLastIndexOf) {
            try {
                if (iLastIndexOf <= string.length()) {
                    jSONObject = new JSONObject(string.substring(iIndexOf, iLastIndexOf));
                }
            } catch (Throwable th) {
                a(blVar.toString(), th.getMessage());
                return;
            }
        }
        a(blVar, jSONObject);
    }

    public void a(a aVar) {
        this.cV = aVar;
    }

    public void a(bn bnVar) {
        l("mraidbridge.setScreenSize(" + b(bnVar.aV()) + ");window.mraidbridge.setMaxSize(" + b(bnVar.aU()) + ");window.mraidbridge.setCurrentPosition(" + a(bnVar.aS()) + ");window.mraidbridge.setDefaultPosition(" + a(bnVar.aT()) + ")");
        StringBuilder sb = new StringBuilder();
        sb.append("mraidbridge.fireSizeChangeEvent(");
        sb.append(b(bnVar.aS()));
        sb.append(")");
        l(sb.toString());
    }

    public void a(ga gaVar) {
        this.cW = gaVar;
        WebSettings settings = gaVar.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
            if (Build.VERSION.SDK_INT >= 17 && IronSourceConstants.AD_UNIT_IS_MEDIATION_STATE.equals(this.cT)) {
                settings.setMediaPlaybackRequiresUserGesture(false);
            }
        }
        this.cW.setScrollContainer(false);
        this.cW.setVerticalScrollBarEnabled(false);
        this.cW.setHorizontalScrollBarEnabled(false);
        this.cW.setWebViewClient(this.cU);
        this.cW.setWebChromeClient(new d());
        this.cW.setVisibilityChangedListener(new e());
    }

    public void a(String str, String str2) {
        l("mraidbridge.fireErrorEvent(" + JSONObject.quote(str2) + ", " + JSONObject.quote(str) + ")");
    }

    public void a(ArrayList<String> arrayList) {
        l("mraidbridge.setSupports(" + TextUtils.join(",", arrayList) + ")");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    boolean a(bl blVar, JSONObject jSONObject) throws JSONException {
        ga gaVar;
        String string = blVar.toString();
        if (blVar.da && (gaVar = this.cW) != null && !gaVar.dX()) {
            a(string, "Cannot execute this command unless the user clicks");
            return false;
        }
        if (this.cV == null) {
            a(string, "Invalid state to execute this command");
            return false;
        }
        if (this.cW == null) {
            a(string, "The current WebView is being destroyed");
            return false;
        }
        byte b2 = -1;
        switch (string.hashCode()) {
            case -1910759310:
                if (string.equals("vpaidInit")) {
                    b2 = 6;
                }
                break;
            case -1886160473:
                if (string.equals("playVideo")) {
                    b2 = 9;
                }
                break;
            case -1289167206:
                if (string.equals(Tracker.Events.CREATIVE_EXPAND)) {
                    b2 = 3;
                }
                break;
            case -934437708:
                if (string.equals("resize")) {
                    b2 = 2;
                }
                break;
            case -733616544:
                if (string.equals("createCalendarEvent")) {
                    b2 = Ascii.VT;
                }
                break;
            case 0:
                if (string.equals("")) {
                    b2 = Ascii.FF;
                }
                break;
            case 3417674:
                if (string.equals(TtmlNode.TEXT_EMPHASIS_MARK_OPEN)) {
                    b2 = 4;
                }
                break;
            case 94756344:
                if (string.equals("close")) {
                    b2 = 0;
                }
                break;
            case 133423073:
                if (string.equals("setOrientationProperties")) {
                    b2 = 5;
                }
                break;
            case 459238621:
                if (string.equals("storePicture")) {
                    b2 = 10;
                }
                break;
            case 624734601:
                if (string.equals("setResizeProperties")) {
                    b2 = 1;
                }
                break;
            case 892543864:
                if (string.equals("vpaidEvent")) {
                    b2 = 7;
                }
                break;
            case 1797992422:
                if (string.equals("playheadEvent")) {
                    b2 = 8;
                }
                break;
        }
        switch (b2) {
            case 0:
                this.cV.onClose();
                return true;
            case 1:
                if (jSONObject != null) {
                    return this.cV.a(jSONObject.getInt("width"), jSONObject.getInt("height"), jSONObject.getInt("offsetX"), jSONObject.getInt("offsetY"), jSONObject.optBoolean("allowOffscreen", false), c.n(jSONObject.optString("customClosePosition")));
                }
                a(string, "setResizeProperties params cannot be null");
                return false;
            case 2:
                return this.cV.aP();
            case 3:
                return this.cV.c(jSONObject != null ? Uri.parse(jSONObject.getString("url")) : null);
            case 4:
                if (jSONObject == null) {
                    a(string, "open params cannot be null");
                    return false;
                }
                this.cV.b(Uri.parse(jSONObject.getString("url")));
                return true;
            case 5:
                if (jSONObject == null) {
                    a(string, "setOrientationProperties params cannot be null");
                    return false;
                }
                boolean z = jSONObject.getBoolean("allowOrientationChange");
                String string2 = jSONObject.getString("forceOrientation");
                bm bmVarO = bm.o(string2);
                if (bmVarO != null) {
                    return this.cV.a(z, bmVarO);
                }
                a(string, "wrong orientation " + string2);
                return false;
            case 6:
                this.cV.aO();
                return true;
            case 7:
                if (jSONObject != null) {
                    return this.cV.m(jSONObject.getString("event"));
                }
                a(string, "vpaidEvent params cannot be null");
                return false;
            case 8:
                if (jSONObject != null) {
                    return this.cV.b((float) jSONObject.getDouble("remain"), (float) jSONObject.getDouble(IronSourceConstants.EVENTS_DURATION));
                }
                a(string, "playheadEvent params cannot be null");
                return false;
            case 9:
                ae.a("playVideo is currently unsupported");
                return false;
            case 10:
                ae.a("storePicture is currently unsupported");
                return false;
            case 11:
                ae.a("createCalendarEvent is currently unsupported");
                return false;
            case 12:
                a(string, "Unspecified MRAID Javascript command");
                return false;
            default:
                return true;
        }
    }

    public void aL() {
        l("mraidbridge.fireReadyEvent()");
    }

    public void detach() {
        this.cW = null;
    }

    public void h(String str) {
        ga gaVar = this.cW;
        if (gaVar == null) {
            ae.a("MRAID bridge called setContentHtml before WebView was attached");
        } else {
            this.cX = false;
            gaVar.loadDataWithBaseURL("https://ad.mail.ru/", str, "text/html", C.UTF8_NAME, null);
        }
    }

    public void i(String str) {
        l("mraidbridge.setPlacementType(" + JSONObject.quote(str) + ")");
    }

    public boolean isVisible() {
        ga gaVar = this.cW;
        return gaVar != null && gaVar.isVisible();
    }

    public void j(String str) {
        l("mraidbridge.setState(" + JSONObject.quote(str) + ")");
    }

    public void q(boolean z) {
        if (z != this.cY) {
            l("mraidbridge.setIsViewable(" + z + ")");
        }
        this.cY = z;
    }
}
