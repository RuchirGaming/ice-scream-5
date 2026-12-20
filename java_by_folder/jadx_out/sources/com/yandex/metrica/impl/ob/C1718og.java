package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TapjoyConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1718og extends AbstractC1744pg {
    public C1718og(Qe qe) {
        super(qe);
    }

    private void b() {
        a().z();
        a().m().a();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        String strN = w.n();
        if (TextUtils.isEmpty(strN)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strN);
            if (!TtmlNode.TEXT_EMPHASIS_MARK_OPEN.equals(jSONObject.optString("type")) || !a(jSONObject.optString("link"))) {
                return false;
            }
            b();
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter(TapjoyConstants.TJC_REFERRER);
                if (!TextUtils.isEmpty(queryParameter)) {
                    for (String str2 : queryParameter.split(Constants.RequestParameters.AMPERSAND)) {
                        int iIndexOf = str2.indexOf(Constants.RequestParameters.EQUAL);
                        if (iIndexOf >= 0 && "reattribution".equals(Uri.decode(str2.substring(0, iIndexOf))) && "1".equals(Uri.decode(str2.substring(iIndexOf + 1)))) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
