package com.bytedance.sdk.openadsdk.core.e;

import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.sdk.constants.Constants;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.warren.model.AdvertisementDBAdapter;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: TempPkgModel.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class l {
    private String a;
    private String b;
    private String c;
    private List<a> d;

    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public String b() {
        return this.b;
    }

    public void b(String str) {
        this.b = str;
    }

    public String c() {
        return this.c;
    }

    public void c(String str) {
        this.c = str;
    }

    public List<a> d() {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        return this.d;
    }

    public void a(List<a> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.d = list;
    }

    public boolean e() {
        return (c() == null || b() == null || a() == null) ? false : true;
    }

    public String f() {
        if (!e()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", a());
            jSONObject.putOpt(MediationMetaData.KEY_VERSION, b());
            jSONObject.putOpt(Constants.ParametersKeys.MAIN, c());
            JSONArray jSONArray = new JSONArray();
            if (d() != null) {
                for (a aVar : d()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", aVar.a());
                    jSONObject2.putOpt(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5, aVar.b());
                    jSONObject2.putOpt(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(aVar.c()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: compiled from: TempPkgModel.java */
    public static class a {
        private String a;
        private String b;
        private int c;

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                String str = this.a;
                return str != null && str.equals(((a) obj).a());
            }
            return super.equals(obj);
        }

        public int hashCode() {
            int iHashCode = this.c;
            String str = this.a;
            if (str != null) {
                iHashCode = (iHashCode * 31) + str.hashCode();
            }
            String str2 = this.b;
            return str2 != null ? (iHashCode * 31) + str2.hashCode() : iHashCode;
        }

        public String a() {
            return this.a;
        }

        public void a(String str) {
            this.a = str;
        }

        public String b() {
            return this.b;
        }

        public void b(String str) {
            this.b = str;
        }

        public int c() {
            return this.c;
        }

        public void a(int i) {
            this.c = i;
        }
    }

    public static l d(String str) {
        if (str == null) {
            return null;
        }
        try {
            return a(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static l a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            l lVar = new l();
            try {
                lVar.a(jSONObject.getString("name"));
                lVar.b(jSONObject.getString(MediationMetaData.KEY_VERSION));
                lVar.c(jSONObject.getString(Constants.ParametersKeys.MAIN));
                JSONArray jSONArray = jSONObject.getJSONArray("resources");
                ArrayList arrayList = new ArrayList();
                if (jSONArray != null && jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        a aVar = new a();
                        aVar.a(jSONObject2.getString("url"));
                        aVar.b(jSONObject2.getString(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5));
                        aVar.a(jSONObject2.getInt(AppLovinEventTypes.USER_COMPLETED_LEVEL));
                        arrayList.add(aVar);
                    }
                }
                lVar.a(arrayList);
                if (!lVar.e()) {
                    return null;
                }
            } catch (Throwable unused) {
            }
            return lVar;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
