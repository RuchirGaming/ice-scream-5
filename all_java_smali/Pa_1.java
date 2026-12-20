package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.yandex.metrica.IParamsCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Pa implements Parcelable {
    public static final Parcelable.Creator<Pa> CREATOR = new Oa();
    private ResultReceiver a;
    private List<String> b;
    private Map<String, String> c;

    public Pa(List<String> list, Map<String, String> map, ResultReceiver resultReceiver) {
        this.b = list;
        this.a = resultReceiver;
        this.c = map == null ? new HashMap() : new HashMap(map);
    }

    public boolean a(C1411cu c1411cu, Ft ft) {
        boolean zIsEmpty;
        boolean zA;
        if (C1818sd.b(this.b)) {
            return true;
        }
        if (c1411cu == null) {
            return false;
        }
        boolean z = true;
        for (String str : this.b) {
            if ("yandex_mobile_metrica_device_id".equals(str)) {
                zIsEmpty = TextUtils.isEmpty(c1411cu.b);
            } else if ("yandex_mobile_metrica_uuid".equals(str)) {
                zIsEmpty = TextUtils.isEmpty(c1411cu.a);
            } else if ("appmetrica_device_id_hash".equals(str)) {
                zIsEmpty = TextUtils.isEmpty(c1411cu.d);
            } else if ("yandex_mobile_metrica_report_ad_url".equals(str)) {
                zIsEmpty = TextUtils.isEmpty(c1411cu.g);
            } else if ("yandex_mobile_metrica_get_ad_url".equals(str)) {
                zIsEmpty = TextUtils.isEmpty(c1411cu.f);
            } else if (IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS.equals(str)) {
                zA = ft.a(this.c, c1411cu, Ba.g().d());
                z &= zA;
            }
            zA = !zIsEmpty;
            z &= zA;
        }
        return z;
    }

    public List<String> b() {
        return this.b;
    }

    public ResultReceiver c() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.yandex.metrica.CounterConfiguration.receiver", this.a);
        List<String> list = this.b;
        if (list != null) {
            bundle.putStringArrayList("com.yandex.metrica.CounterConfiguration.identifiersList", new ArrayList<>(list));
        }
        Map<String, String> map = this.c;
        if (map != null) {
            bundle.putString("com.yandex.metrica.CounterConfiguration.clidsForVerification", C1388by.a(map));
        }
        parcel.writeBundle(bundle);
    }

    protected Pa(Parcel parcel) {
        Bundle bundle = parcel.readBundle(Y.class.getClassLoader());
        if (bundle != null) {
            this.a = (ResultReceiver) bundle.getParcelable("com.yandex.metrica.CounterConfiguration.receiver");
            this.b = bundle.getStringArrayList("com.yandex.metrica.CounterConfiguration.identifiersList");
            this.c = C1388by.a(bundle.getString("com.yandex.metrica.CounterConfiguration.clidsForVerification"));
            return;
        }
        this.c = new HashMap();
    }

    public Map<String, String> a() {
        return this.c;
    }
}
