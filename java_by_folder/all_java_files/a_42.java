package com.yandex.metrica.impl.interact;

import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TapjoyConstants;
import com.yandex.metrica.impl.ob.Jv;
import com.yandex.metrica.impl.ob.Kv;
import com.yandex.metrica.impl.ob.Vu;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class a implements Kv {
    final /* synthetic */ CellularNetworkInfo a;

    a(CellularNetworkInfo cellularNetworkInfo) {
        this.a = cellularNetworkInfo;
    }

    @Override // com.yandex.metrica.impl.ob.Kv
    public void a(Jv jv) {
        Vu vuB = jv.b();
        if (vuB != null) {
            String strM = vuB.m();
            String strN = vuB.n();
            Integer numL = vuB.l();
            Integer numK = vuB.k();
            Integer numB = vuB.b();
            Integer numE = vuB.e();
            Integer numP = vuB.p();
            HashMap map = new HashMap();
            map.put("network_type", strM);
            map.put("operator_name", strN);
            map.put(TapjoyConstants.TJC_DEVICE_COUNTRY_CODE, numK != null ? String.valueOf(numK) : null);
            map.put("operator_id", numL != null ? String.valueOf(numL) : null);
            map.put("cell_id", numB != null ? String.valueOf(numB) : null);
            map.put("lac", numE != null ? String.valueOf(numE) : null);
            map.put("signal_strength", numP != null ? String.valueOf(numP) : null);
            StringBuilder sb = new StringBuilder();
            String str = "";
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str2)) {
                    sb.append(str);
                    sb.append((String) entry.getKey());
                    sb.append(Constants.RequestParameters.EQUAL);
                    sb.append(str2);
                    str = Constants.RequestParameters.AMPERSAND;
                }
            }
            this.a.a = sb.toString();
        }
    }
}
