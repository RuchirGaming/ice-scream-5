package com.my.target;

import android.content.Context;
import com.my.target.common.CustomParams;
import com.my.target.common.MyTargetPrivacy;
import com.my.target.common.MyTargetVersion;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class e {

    public static class a extends e {
        private static String h = "https://ad.mail.ru/mobile/";

        protected a() {
        }

        private String d(com.my.target.a aVar, Context context) {
            return h + aVar.getSlotId() + "/?" + in.a(c(aVar, context));
        }

        @Override // com.my.target.e
        public bp a(com.my.target.a aVar, Context context) {
            int cachePolicy = aVar.getCachePolicy();
            il.Q(cachePolicy == 0 || cachePolicy == 1);
            il.R(cachePolicy == 0 || cachePolicy == 2);
            return bp.p(d(aVar, context));
        }

        protected int b(com.my.target.a aVar, Context context) {
            return il.bp();
        }

        protected Map<String, String> c(com.my.target.a aVar, Context context) {
            String str;
            HashMap map = new HashMap();
            map.put("formats", aVar.getFormat());
            map.put("adman_ver", "5.11.12");
            map.put("sdk_ver_int", MyTargetVersion.VERSION_INT);
            MyTargetPrivacy myTargetPrivacyCurrentPrivacy = MyTargetPrivacy.currentPrivacy();
            if (myTargetPrivacyCurrentPrivacy.userConsent != null) {
                map.put("user_consent", myTargetPrivacyCurrentPrivacy.userConsent.booleanValue() ? "1" : "0");
            }
            if (myTargetPrivacyCurrentPrivacy.ccpaUserConsent != null) {
                map.put("ccpa_user_consent", myTargetPrivacyCurrentPrivacy.ccpaUserConsent.booleanValue() ? "1" : "0");
            }
            if (myTargetPrivacyCurrentPrivacy.iabUserConsent != null) {
                map.put("iab_user_consent", myTargetPrivacyCurrentPrivacy.iabUserConsent.booleanValue() ? "1" : "0");
            }
            if (myTargetPrivacyCurrentPrivacy.userAgeRestricted) {
                map.put("user_age_restricted", "1");
            }
            if (aVar.getCachePolicy() == 0 || aVar.getCachePolicy() == 2) {
                map.put("preloadvideo", "1");
            }
            int bannersCount = aVar.getBannersCount();
            if (bannersCount > 0) {
                map.put("count", Integer.toString(bannersCount));
            }
            String bidId = aVar.getBidId();
            if (bidId != null) {
                map.put("bid_id", bidId);
            }
            CustomParams customParams = aVar.getCustomParams();
            if (myTargetPrivacyCurrentPrivacy.isConsent()) {
                customParams.putDataTo(map);
            }
            fc fcVarDQ = fc.dQ();
            fcVarDQ.C(myTargetPrivacyCurrentPrivacy.isConsent());
            try {
                fa faVarDR = fcVarDQ.dR();
                faVarDR.A(aVar.isTrackingEnvironmentEnabled());
                faVarDR.B(aVar.isTrackingLocationEnabled());
                fcVarDQ.collectData(context);
            } catch (Throwable th) {
                ae.a("Error collecting data: " + th);
            }
            fcVarDQ.putDataTo(map);
            String lang = customParams.getLang();
            if (lang != null) {
                map.put("lang", lang);
            }
            int iB = b(aVar, context);
            if (iB >= 0) {
                map.put("sdk_flags", String.valueOf(iB));
            }
            String[] testDevices = aVar.getTestDevices();
            String str2 = map.get("instance_id");
            if (str2 == null) {
                return map;
            }
            if (testDevices == null || !hw.a(testDevices, str2)) {
                str = "Device instanceId is " + str2 + ". Use this value in adInstance.withTestDevices() to enable test mode on this device.";
            } else {
                map.put("test_mode", "1");
                str = "Test mode is enabled on current device";
            }
            ae.a(str);
            return map;
        }
    }

    public static e e() {
        return new a();
    }

    public abstract bp a(com.my.target.a aVar, Context context);
}
