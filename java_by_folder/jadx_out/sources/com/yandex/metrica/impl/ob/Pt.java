package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Pt {
    public final long a;
    public final String b;
    public final List<Integer> c;
    public final long d;
    public final int e;

    public Pt(long j, String str, List<Integer> list, long j2, int i) {
        this.a = j;
        this.b = str;
        this.c = Collections.unmodifiableList(list);
        this.d = j2;
        this.e = i;
    }

    public static Pt a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new Pt(jSONObject.getLong("seconds_to_live"), jSONObject.getString(IronSourceConstants.IRONSOURCE_BIDDING_TOKEN_KEY), a(jSONObject.getJSONArray("ports")), jSONObject.getLong("first_delay_seconds"), jSONObject.getInt("launch_delay_seconds"));
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Pt.class != obj.getClass()) {
            return false;
        }
        Pt pt = (Pt) obj;
        if (this.a != pt.a || this.d != pt.d || this.e != pt.e) {
            return false;
        }
        String str = this.b;
        if (str == null ? pt.b != null : !str.equals(pt.b)) {
            return false;
        }
        List<Integer> list = this.c;
        List<Integer> list2 = pt.c;
        if (list != null) {
            return list.equals(list2);
        }
        return list2 == null;
    }

    public int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        List<Integer> list = this.c;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        long j2 = this.d;
        return ((iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.e;
    }

    public String toString() {
        return "SocketConfig{secondsToLive=" + this.a + ", token='" + this.b + "', ports=" + this.c + ", firstDelaySeconds=" + this.d + ", launchDelaySeconds=" + this.e + '}';
    }

    private static ArrayList<Integer> a(JSONArray jSONArray) throws JSONException {
        ArrayList<Integer> arrayList = new ArrayList<>(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(Integer.valueOf(jSONArray.getInt(i)));
        }
        return arrayList;
    }
}
