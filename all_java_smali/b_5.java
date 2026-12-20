package com.pgl.sys.a;

import android.content.Context;
import android.util.Log;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.pgl.a.b.f;
import com.tapjoy.TJAdUnitConstants;
import java.util.Calendar;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class b implements Runnable {
    private com.pgl.sys.a.a.a a;
    private Context b;

    b(Context context, com.pgl.sys.a.a.a aVar) {
        this.a = aVar;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.pgl.sys.ces.b bVarA;
        StringBuilder sb;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        try {
            String str = com.pgl.a.a.a.b() + "/v1/getInfoPgl";
            long timeInMillis = com.pgl.sys.ces.b.a().a ? Calendar.getInstance().getTimeInMillis() : 0L;
            byte[] bArr = (byte[]) com.pgl.sys.ces.a.meta(301, this.b, null);
            long timeInMillis2 = com.pgl.sys.ces.b.a().a ? Calendar.getInstance().getTimeInMillis() : 0L;
            if (com.pgl.sys.ces.b.a().a) {
                Log.d("CZL_Efficient", "[Efficient] selas : " + (timeInMillis2 - timeInMillis));
            }
            if (bArr == null || bArr.length <= 0) {
                throw new NullPointerException("NullPointerException");
            }
            String str2 = str + "?os=android&app_key=" + a.c + "&did=" + com.pgl.sys.ces.b.c() + "&version=1.0.5&version_code=5&time=" + strValueOf;
            int i = 0;
            int i2 = 504;
            while (i < 3) {
                JSONObject jSONObject = new JSONObject(com.pgl.sys.a.b.a.a(str2, bArr));
                i2 = jSONObject.getInt("code");
                if (i2 == 200 || i2 == 202) {
                    if (i2 == 200) {
                        a.b = true;
                        a.d = jSONObject.getString("token_id");
                    }
                    if (i2 != 202) {
                        break;
                    }
                    a.b = true;
                    String string = jSONObject.getString("token_id");
                    a.d = string;
                    com.pgl.sys.ces.a.meta(IronSourceConstants.OFFERWALL_AVAILABLE, this.b, string);
                    break;
                }
                i++;
                f.a(i * 3 * 1000);
            }
            a.a = i2;
            bVarA = com.pgl.sys.ces.b.a();
            sb = new StringBuilder();
            sb.append("SS-");
            sb.append(a.a);
            bVarA.reportNow(sb.toString());
            com.pgl.sys.a.a.a aVar = this.a;
            if (aVar != null) {
                aVar.a(a.a());
            }
        } catch (Throwable unused) {
            try {
                a.a = TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL;
                bVarA = com.pgl.sys.ces.b.a();
                sb = new StringBuilder();
            } catch (Throwable th) {
                com.pgl.sys.ces.b.a().reportNow("SS-" + a.a);
                throw th;
            }
        }
    }
}
