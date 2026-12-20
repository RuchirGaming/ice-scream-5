package com.adcolony.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.os.Vibrator;
import android.view.View;
import androidx.core.app.ActivityCompat;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.controller.BannerJSAdapter;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class q0 {

    class a implements e0 {
        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.m(c0Var);
        }
    }

    class b implements e0 {
        b() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.f(c0Var);
        }
    }

    class c implements e0 {
        c() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.a(c0Var);
        }
    }

    class d implements e0 {
        d() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.c(c0Var);
        }
    }

    class e implements e0 {
        e() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.o(c0Var);
        }
    }

    class f implements e0 {
        f() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.k(c0Var);
        }
    }

    class g implements e0 {
        g() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.j(c0Var);
        }
    }

    class h implements MediaScannerConnection.OnScanCompletedListener {
        final /* synthetic */ JSONObject a;
        final /* synthetic */ c0 b;

        h(JSONObject jSONObject, c0 c0Var) {
            this.a = jSONObject;
            this.b = c0Var;
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public void onScanCompleted(String str, Uri uri) {
            s0.a("Screenshot saved to Gallery!", 0);
            x.b(this.a, BannerJSAdapter.SUCCESS, true);
            this.b.a(this.a).d();
        }
    }

    class i implements Runnable {
        final /* synthetic */ String a;

        i(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObjectB = x.b();
            x.a(jSONObjectB, "type", "open_hook");
            x.a(jSONObjectB, TJAdUnitConstants.String.MESSAGE, this.a);
            new c0("CustomMessage.controller_send", 0, jSONObjectB).d();
        }
    }

    class j implements e0 {
        j() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.h(c0Var);
        }
    }

    class k implements e0 {
        k() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.i(c0Var);
        }
    }

    class l implements e0 {
        l() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.n(c0Var);
        }
    }

    class m implements e0 {
        m() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.l(c0Var);
        }
    }

    class n implements e0 {
        n() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.p(c0Var);
        }
    }

    class o implements e0 {
        o() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.g(c0Var);
        }
    }

    class p implements e0 {
        p() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.e(c0Var);
        }
    }

    class q implements e0 {
        q() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.d(c0Var);
        }
    }

    class r implements e0 {
        r() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q0.this.b(c0Var);
        }
    }

    q0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        com.adcolony.sdk.d dVarB = com.adcolony.sdk.a.c().b();
        String strI = x.i(jSONObjectB, "ad_session_id");
        AdColonyInterstitial adColonyInterstitial = dVarB.a().get(strI);
        AdColonyAdView adColonyAdView = dVarB.b().get(strI);
        if ((adColonyInterstitial == null || adColonyInterstitial.getListener() == null || adColonyInterstitial.d() == null) && (adColonyAdView == null || adColonyAdView.getListener() == null)) {
            return false;
        }
        if (adColonyAdView == null) {
            new c0("AdUnit.make_in_app_purchase", adColonyInterstitial.d().k()).d();
        }
        a(strI);
        b(strI);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        String strI = x.i(x.g(jSONObjectB, "clickOverride"), "url");
        String strI2 = x.i(jSONObjectB, "ad_session_id");
        com.adcolony.sdk.d dVarB = com.adcolony.sdk.a.c().b();
        AdColonyInterstitial adColonyInterstitial = dVarB.a().get(strI2);
        AdColonyAdView adColonyAdView = dVarB.b().get(strI2);
        if (adColonyInterstitial != null) {
            adColonyInterstitial.b(strI);
            return true;
        }
        if (adColonyAdView == null) {
            return false;
        }
        adColonyAdView.setClickOverride(strI);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        String strI = x.i(jSONObjectB, "ad_session_id");
        int iE = x.e(jSONObjectB, "orientation");
        com.adcolony.sdk.d dVarB = com.adcolony.sdk.a.c().b();
        AdColonyAdView adColonyAdView = dVarB.b().get(strI);
        AdColonyInterstitial adColonyInterstitial = dVarB.a().get(strI);
        Context contextB = com.adcolony.sdk.a.b();
        if (adColonyAdView != null) {
            adColonyAdView.setOrientation(iE);
        } else if (adColonyInterstitial != null) {
            adColonyInterstitial.a(iE);
        }
        if (adColonyInterstitial == null && adColonyAdView == null) {
            new z.a().a("Invalid ad session id sent with set orientation properties message: ").a(strI).a(z.j);
            return false;
        }
        if (!(contextB instanceof com.adcolony.sdk.b)) {
            return true;
        }
        ((com.adcolony.sdk.b) contextB).a(adColonyAdView == null ? adColonyInterstitial.g() : adColonyAdView.getOrientation());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(c0 c0Var) {
        AdColonyAdView adColonyAdView = com.adcolony.sdk.a.c().b().b().get(x.i(c0Var.b(), "ad_session_id"));
        if (adColonyAdView == null) {
            return false;
        }
        adColonyAdView.setNoCloseButton(x.c(c0Var.b(), "use_custom_close"));
        return true;
    }

    boolean g(c0 c0Var) {
        JSONObject jSONObjectB = x.b();
        JSONObject jSONObjectB2 = c0Var.b();
        String strI = x.i(jSONObjectB2, "url");
        String strI2 = x.i(jSONObjectB2, "ad_session_id");
        AdColonyAdView adColonyAdView = com.adcolony.sdk.a.c().b().b().get(strI2);
        if (adColonyAdView != null && !adColonyAdView.getTrustedDemandSource() && !adColonyAdView.getUserInteraction()) {
            return false;
        }
        if (strI.startsWith("browser")) {
            strI = strI.replaceFirst("browser", "http");
        }
        if (strI.startsWith("safari")) {
            strI = strI.replaceFirst("safari", "http");
        }
        d(strI);
        if (!s0.a(new Intent("android.intent.action.VIEW", Uri.parse(strI)))) {
            s0.a("Failed to launch browser.", 0);
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
        c0Var.a(jSONObjectB).d();
        c(strI2);
        a(strI2);
        b(strI2);
        return true;
    }

    boolean h(c0 c0Var) {
        JSONObject jSONObjectB = x.b();
        JSONObject jSONObjectB2 = c0Var.b();
        String strI = x.i(jSONObjectB2, "product_id");
        String strI2 = x.i(jSONObjectB2, "ad_session_id");
        if (strI.equals("")) {
            strI = x.i(jSONObjectB2, "handle");
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strI));
        d(strI);
        if (!s0.a(intent)) {
            s0.a("Unable to open.", 0);
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
        c0Var.a(jSONObjectB).d();
        c(strI2);
        a(strI2);
        b(strI2);
        return true;
    }

    boolean i(c0 c0Var) {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB != null && (contextB instanceof Activity)) {
            try {
                if (ActivityCompat.checkSelfPermission(contextB, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    s0.a("Error saving screenshot.", 0);
                    JSONObject jSONObjectB = c0Var.b();
                    x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
                    c0Var.a(jSONObjectB).d();
                    return false;
                }
                a(x.i(c0Var.b(), "ad_session_id"));
                JSONObject jSONObjectB2 = x.b();
                String str = Environment.getExternalStorageDirectory().toString() + "/Pictures/AdColony_Screenshots/AdColony_Screenshot_" + System.currentTimeMillis() + ".jpg";
                View rootView = ((Activity) contextB).getWindow().getDecorView().getRootView();
                rootView.setDrawingCacheEnabled(true);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rootView.getDrawingCache());
                rootView.setDrawingCacheEnabled(false);
                try {
                    File file = new File(Environment.getExternalStorageDirectory().getPath() + "/Pictures");
                    File file2 = new File(Environment.getExternalStorageDirectory().getPath() + "/Pictures/AdColony_Screenshots");
                    file.mkdirs();
                    file2.mkdirs();
                } catch (Exception unused) {
                }
                try {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        MediaScannerConnection.scanFile(contextB, new String[]{str}, null, new h(jSONObjectB2, c0Var));
                        return true;
                    } catch (FileNotFoundException unused2) {
                        s0.a("Error saving screenshot.", 0);
                        x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, false);
                        c0Var.a(jSONObjectB2).d();
                        return false;
                    }
                } catch (IOException unused3) {
                    s0.a("Error saving screenshot.", 0);
                    x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, false);
                    c0Var.a(jSONObjectB2).d();
                    return false;
                }
            } catch (NoClassDefFoundError unused4) {
                s0.a("Error saving screenshot.", 0);
                JSONObject jSONObjectB3 = c0Var.b();
                x.b(jSONObjectB3, BannerJSAdapter.SUCCESS, false);
                c0Var.a(jSONObjectB3).d();
            }
        }
        return false;
    }

    boolean l(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        JSONObject jSONObjectB2 = x.b();
        String strI = x.i(jSONObjectB, "ad_session_id");
        JSONArray jSONArrayB = x.b(jSONObjectB, "recipients");
        String str = "";
        for (int i2 = 0; i2 < jSONArrayB.length(); i2++) {
            if (i2 != 0) {
                str = str + ";";
            }
            str = str + x.d(jSONArrayB, i2);
        }
        if (!s0.a(new Intent("android.intent.action.VIEW", Uri.parse("smsto:" + str)).putExtra("sms_body", x.i(jSONObjectB, TtmlNode.TAG_BODY)))) {
            s0.a("Failed to create sms.", 0);
            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB2).d();
            return false;
        }
        x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, true);
        c0Var.a(jSONObjectB2).d();
        c(strI);
        a(strI);
        b(strI);
        return true;
    }

    boolean m(c0 c0Var) {
        JSONObject jSONObjectB = x.b();
        JSONObject jSONObjectB2 = c0Var.b();
        Intent intentPutExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", x.i(jSONObjectB2, "text") + " " + x.i(jSONObjectB2, "url"));
        String strI = x.i(jSONObjectB2, "ad_session_id");
        if (!s0.a(intentPutExtra, true)) {
            s0.a("Unable to create social post.", 0);
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
        c0Var.a(jSONObjectB).d();
        c(strI);
        a(strI);
        b(strI);
        return true;
    }

    boolean n(c0 c0Var) {
        JSONObject jSONObjectB = x.b();
        JSONObject jSONObjectB2 = c0Var.b();
        Intent data = new Intent("android.intent.action.DIAL").setData(Uri.parse("tel:" + x.i(jSONObjectB2, "phone_number")));
        String strI = x.i(jSONObjectB2, "ad_session_id");
        if (!s0.a(data)) {
            s0.a("Failed to dial number.", 0);
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
        c0Var.a(jSONObjectB).d();
        c(strI);
        a(strI);
        b(strI);
        return true;
    }

    boolean p(c0 c0Var) {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return false;
        }
        int iA = x.a(c0Var.b(), "length_ms", TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL);
        JSONObject jSONObjectB = x.b();
        JSONArray jSONArrayD = s0.d(contextB);
        boolean z = false;
        for (int i2 = 0; i2 < jSONArrayD.length(); i2++) {
            if (x.d(jSONArrayD, i2).equals("android.permission.VIBRATE")) {
                z = true;
            }
        }
        if (!z) {
            new z.a().a("No vibrate permission detected.").a(z.g);
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
        try {
            Vibrator vibrator = (Vibrator) contextB.getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(iA);
                x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
                c0Var.a(jSONObjectB).d();
                return true;
            }
        } catch (Exception unused) {
            new z.a().a("Vibrate command failed.").a(z.g);
        }
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
        c0Var.a(jSONObjectB).d();
        return false;
    }

    void a() {
        com.adcolony.sdk.a.a("System.open_store", new j());
        com.adcolony.sdk.a.a("System.save_screenshot", new k());
        com.adcolony.sdk.a.a("System.telephone", new l());
        com.adcolony.sdk.a.a("System.sms", new m());
        com.adcolony.sdk.a.a("System.vibrate", new n());
        com.adcolony.sdk.a.a("System.open_browser", new o());
        com.adcolony.sdk.a.a("System.mail", new p());
        com.adcolony.sdk.a.a("System.launch_app", new q());
        com.adcolony.sdk.a.a("System.create_calendar_event", new r());
        com.adcolony.sdk.a.a("System.social_post", new a());
        com.adcolony.sdk.a.a("System.make_in_app_purchase", new b());
        com.adcolony.sdk.a.a("System.close", new c());
        com.adcolony.sdk.a.a("System.expand", new d());
        com.adcolony.sdk.a.a("System.use_custom_close", new e());
        com.adcolony.sdk.a.a("System.set_orientation_properties", new f());
        com.adcolony.sdk.a.a("System.click_override", new g());
    }

    /* JADX WARN: Code duplicated, block: B:48:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ed  */
    boolean b(c0 c0Var) {
        JSONArray jSONArrayB;
        JSONArray jSONArrayB2;
        String upperCase;
        JSONArray jSONArrayB3;
        String strI;
        long j2;
        Intent intentPutExtra;
        JSONObject jSONObjectB = x.b();
        JSONObject jSONObjectB2 = c0Var.b();
        String strI2 = x.i(jSONObjectB2, "ad_session_id");
        JSONObject jSONObjectG = x.g(jSONObjectB2, "params");
        JSONObject jSONObjectG2 = x.g(jSONObjectG, "recurrence");
        JSONArray jSONArrayA = x.a();
        JSONArray jSONArrayA2 = x.a();
        JSONArray jSONArrayA3 = x.a();
        String strI3 = x.i(jSONObjectG, InMobiNetworkValues.DESCRIPTION);
        x.i(jSONObjectG, "location");
        String strI4 = x.i(jSONObjectG, "start");
        String strI5 = x.i(jSONObjectG, TtmlNode.END);
        String strI6 = x.i(jSONObjectG, "summary");
        if (jSONObjectG2 == null || jSONObjectG2.length() <= 0) {
            jSONArrayB = jSONArrayA2;
            jSONArrayB2 = jSONArrayA3;
            upperCase = "";
            jSONArrayB3 = jSONArrayA;
            strI = upperCase;
        } else {
            strI = x.i(jSONObjectG2, "expires");
            upperCase = x.i(jSONObjectG2, "frequency").toUpperCase(Locale.getDefault());
            jSONArrayB3 = x.b(jSONObjectG2, "daysInWeek");
            jSONArrayB = x.b(jSONObjectG2, "daysInMonth");
            jSONArrayB2 = x.b(jSONObjectG2, "daysInYear");
        }
        if (strI6.equals("")) {
            strI6 = strI3;
        }
        Date dateG = s0.g(strI4);
        Date dateG2 = s0.g(strI5);
        Date dateG3 = s0.g(strI);
        if (dateG == null || dateG2 == null) {
            s0.a("Unable to create Calendar Event", 0);
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
        long time = dateG.getTime();
        long time2 = dateG2.getTime();
        long j3 = 0;
        long time3 = dateG3 != null ? (dateG3.getTime() - dateG.getTime()) / 1000 : 0L;
        if (upperCase.equals("DAILY")) {
            j2 = time3 / 86400;
        } else if (upperCase.equals("WEEKLY")) {
            j2 = time3 / 604800;
        } else {
            if (!upperCase.equals("MONTHLY")) {
                if (upperCase.equals("YEARLY")) {
                    j2 = time3 / 31557600;
                }
                long j4 = j3;
                if (jSONObjectG2 != null || jSONObjectG2.length() <= 0) {
                    intentPutExtra = new Intent("android.intent.action.EDIT").setType("vnd.android.cursor.item/event").putExtra("title", strI6).putExtra(InMobiNetworkValues.DESCRIPTION, strI3).putExtra("beginTime", time).putExtra("endTime", time2);
                } else {
                    String str = "FREQ=" + upperCase + ";COUNT=" + j4;
                    try {
                        if (jSONArrayB3.length() != 0) {
                            str = str + ";BYDAY=" + s0.a(jSONArrayB3);
                        }
                        if (jSONArrayB.length() != 0) {
                            str = str + ";BYMONTHDAY=" + s0.b(jSONArrayB);
                        }
                        if (jSONArrayB2.length() != 0) {
                            str = str + ";BYYEARDAY=" + s0.b(jSONArrayB2);
                        }
                    } catch (JSONException unused) {
                    }
                    intentPutExtra = new Intent("android.intent.action.EDIT").setType("vnd.android.cursor.item/event").putExtra("title", strI6).putExtra(InMobiNetworkValues.DESCRIPTION, strI3).putExtra("beginTime", time).putExtra("endTime", time2).putExtra("rrule", str);
                }
                if (s0.a(intentPutExtra)) {
                    s0.a("Unable to create Calendar Event.", 0);
                    x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
                    c0Var.a(jSONObjectB).d();
                    return false;
                }
                x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
                c0Var.a(jSONObjectB).d();
                c(strI2);
                a(strI2);
                b(strI2);
                return true;
            }
            j2 = time3 / 2629800;
        }
        j3 = j2 + 1;
        long j5 = j3;
        if (jSONObjectG2 != null) {
            intentPutExtra = new Intent("android.intent.action.EDIT").setType("vnd.android.cursor.item/event").putExtra("title", strI6).putExtra(InMobiNetworkValues.DESCRIPTION, strI3).putExtra("beginTime", time).putExtra("endTime", time2);
        } else {
            intentPutExtra = new Intent("android.intent.action.EDIT").setType("vnd.android.cursor.item/event").putExtra("title", strI6).putExtra(InMobiNetworkValues.DESCRIPTION, strI3).putExtra("beginTime", time).putExtra("endTime", time2);
        }
        if (s0.a(intentPutExtra)) {
            s0.a("Unable to create Calendar Event.", 0);
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
        c0Var.a(jSONObjectB).d();
        c(strI2);
        a(strI2);
        b(strI2);
        return true;
    }

    boolean c(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB != null && com.adcolony.sdk.a.e()) {
            String strI = x.i(jSONObjectB, "ad_session_id");
            com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
            AdColonyAdView adColonyAdView = iVarC.b().b().get(strI);
            if (adColonyAdView != null && ((adColonyAdView.getTrustedDemandSource() || adColonyAdView.getUserInteraction()) && iVarC.g() != adColonyAdView)) {
                adColonyAdView.setExpandMessage(c0Var);
                adColonyAdView.setExpandedWidth(x.e(jSONObjectB, "width"));
                adColonyAdView.setExpandedHeight(x.e(jSONObjectB, "height"));
                adColonyAdView.setOrientation(x.a(jSONObjectB, "orientation", -1));
                adColonyAdView.setNoCloseButton(x.c(jSONObjectB, "use_custom_close"));
                iVarC.a(adColonyAdView);
                iVarC.a(adColonyAdView.getContainer());
                Intent intent = new Intent(contextB, (Class<?>) AdColonyAdViewActivity.class);
                b(strI);
                a(strI);
                s0.a(intent);
                return true;
            }
        }
        return false;
    }

    boolean d(c0 c0Var) {
        JSONObject jSONObjectB = x.b();
        JSONObject jSONObjectB2 = c0Var.b();
        String strI = x.i(jSONObjectB2, "ad_session_id");
        if (x.c(jSONObjectB2, "deep_link")) {
            return h(c0Var);
        }
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return false;
        }
        if (!s0.a(contextB.getPackageManager().getLaunchIntentForPackage(x.i(jSONObjectB2, "handle")))) {
            s0.a("Failed to launch external application.", 0);
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
        c0Var.a(jSONObjectB).d();
        c(strI);
        a(strI);
        b(strI);
        return true;
    }

    boolean e(c0 c0Var) {
        JSONObject jSONObjectB = x.b();
        JSONObject jSONObjectB2 = c0Var.b();
        JSONArray jSONArrayB = x.b(jSONObjectB2, "recipients");
        boolean zC = x.c(jSONObjectB2, TJAdUnitConstants.String.HTML);
        String strI = x.i(jSONObjectB2, "subject");
        String strI2 = x.i(jSONObjectB2, TtmlNode.TAG_BODY);
        String strI3 = x.i(jSONObjectB2, "ad_session_id");
        String[] strArr = new String[jSONArrayB.length()];
        for (int i2 = 0; i2 < jSONArrayB.length(); i2++) {
            strArr[i2] = x.d(jSONArrayB, i2);
        }
        Intent intent = new Intent("android.intent.action.SEND");
        if (!zC) {
            intent.setType("plain/text");
        }
        intent.putExtra("android.intent.extra.SUBJECT", strI).putExtra("android.intent.extra.TEXT", strI2).putExtra("android.intent.extra.EMAIL", strArr);
        if (!s0.a(intent)) {
            s0.a("Failed to send email.", 0);
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
        c0Var.a(jSONObjectB).d();
        c(strI3);
        a(strI3);
        b(strI3);
        return true;
    }

    void c(String str) {
        com.adcolony.sdk.d dVarB = com.adcolony.sdk.a.c().b();
        AdColonyInterstitial adColonyInterstitial = dVarB.a().get(str);
        if (adColonyInterstitial != null && adColonyInterstitial.getListener() != null) {
            adColonyInterstitial.getListener().onLeftApplication(adColonyInterstitial);
            return;
        }
        AdColonyAdView adColonyAdView = dVarB.b().get(str);
        AdColonyAdViewListener listener = adColonyAdView != null ? adColonyAdView.getListener() : null;
        if (adColonyAdView == null || listener == null) {
            return;
        }
        listener.onLeftApplication(adColonyAdView);
    }

    private void d(String str) {
        try {
            s0.b.execute(new i(str));
        } catch (RejectedExecutionException e2) {
            new z.a().a("ADCSystem.sendOpenCustomMessage failed with error: " + e2.toString()).a(z.j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(c0 c0Var) {
        String strI = x.i(c0Var.b(), "ad_session_id");
        Activity activity = com.adcolony.sdk.a.b() instanceof Activity ? (Activity) com.adcolony.sdk.a.b() : null;
        boolean z = activity instanceof AdColonyAdViewActivity;
        if (!(activity instanceof com.adcolony.sdk.b)) {
            return false;
        }
        if (z) {
            ((AdColonyAdViewActivity) activity).b();
            return true;
        }
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "id", strI);
        new c0("AdSession.on_request_close", ((com.adcolony.sdk.b) activity).d, jSONObjectB).d();
        return true;
    }

    private boolean b(String str) {
        if (com.adcolony.sdk.a.c().b().b().get(str) == null) {
            return false;
        }
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "ad_session_id", str);
        new c0("MRAID.on_event", 1, jSONObjectB).d();
        return true;
    }

    void a(String str) {
        com.adcolony.sdk.d dVarB = com.adcolony.sdk.a.c().b();
        AdColonyInterstitial adColonyInterstitial = dVarB.a().get(str);
        if (adColonyInterstitial != null && adColonyInterstitial.getListener() != null) {
            adColonyInterstitial.getListener().onClicked(adColonyInterstitial);
            return;
        }
        AdColonyAdView adColonyAdView = dVarB.b().get(str);
        AdColonyAdViewListener listener = adColonyAdView != null ? adColonyAdView.getListener() : null;
        if (adColonyAdView == null || listener == null) {
            return;
        }
        listener.onClicked(adColonyAdView);
    }
}
