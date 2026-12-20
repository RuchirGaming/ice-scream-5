package com.applovin.impl.mediation;

import android.text.TextUtils;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class f {
    private final k a;
    private final r b;
    private final Object c = new Object();
    private final Map<String, Class<? extends MaxAdapter>> d = new HashMap();
    private final Set<String> e = new HashSet();
    private final Object f = new Object();
    private final Set<a> g = new HashSet();

    private static class a {
        private final String a;
        private final String b;
        private final MaxAdFormat c;
        private final JSONObject d;

        a(String str, String str2, com.applovin.impl.mediation.a.a aVar, k kVar) {
            this.a = str;
            this.b = str2;
            JSONObject jSONObject = new JSONObject();
            this.d = jSONObject;
            JsonUtils.putString(jSONObject, "class", str);
            JsonUtils.putString(this.d, "operation", str2);
            if (aVar == null) {
                this.c = null;
                return;
            }
            this.c = aVar.getFormat();
            if (aVar.getFormat() != null) {
                JsonUtils.putString(this.d, "format", aVar.getFormat().getLabel());
            }
        }

        JSONObject a() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.a.equals(aVar.a) || !this.b.equals(aVar.b)) {
                return false;
            }
            MaxAdFormat maxAdFormat = this.c;
            MaxAdFormat maxAdFormat2 = aVar.c;
            return maxAdFormat == null ? maxAdFormat2 == null : maxAdFormat.equals(maxAdFormat2);
        }

        public int hashCode() {
            int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
            MaxAdFormat maxAdFormat = this.c;
            return iHashCode + (maxAdFormat != null ? maxAdFormat.hashCode() : 0);
        }

        public String toString() {
            return "DisabledAdapterInfo{className='" + this.a + "', operationTag='" + this.b + "', format=" + this.c + '}';
        }
    }

    public f(k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.a = kVar;
        this.b = kVar.z();
    }

    private g a(com.applovin.impl.mediation.a.e eVar, Class<? extends MaxAdapter> cls) {
        try {
            return new g(eVar, (MediationAdapterBase) cls.getConstructor(AppLovinSdk.class).newInstance(this.a.W()), this.a);
        } catch (Throwable th) {
            r.c("MediationAdapterManager", "Failed to load adapter: " + eVar, th);
            return null;
        }
    }

    private Class<? extends MaxAdapter> a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (MaxAdapter.class.isAssignableFrom(cls)) {
                return cls.asSubclass(MaxAdapter.class);
            }
            r.i("MediationAdapterManager", str + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    g a(com.applovin.impl.mediation.a.e eVar) {
        Class<? extends MaxAdapter> clsA;
        r rVar;
        String str;
        if (eVar == null) {
            throw new IllegalArgumentException("No adapter spec specified");
        }
        String strK = eVar.K();
        String strJ = eVar.J();
        if (TextUtils.isEmpty(strK)) {
            rVar = this.b;
            str = "No adapter name provided for " + strJ + ", not loading the adapter ";
        } else {
            if (!TextUtils.isEmpty(strJ)) {
                synchronized (this.c) {
                    if (this.e.contains(strJ)) {
                        this.b.b("MediationAdapterManager", "Not attempting to load " + strK + " due to prior errors");
                        return null;
                    }
                    if (this.d.containsKey(strJ)) {
                        clsA = this.d.get(strJ);
                    } else {
                        clsA = a(strJ);
                        if (clsA == null) {
                            this.e.add(strJ);
                            return null;
                        }
                    }
                    g gVarA = a(eVar, clsA);
                    if (gVarA != null) {
                        this.b.b("MediationAdapterManager", "Loaded " + strK);
                        this.d.put(strJ, clsA);
                        return gVarA;
                    }
                    this.b.e("MediationAdapterManager", "Failed to load " + strK);
                    this.e.add(strJ);
                    return null;
                }
            }
            rVar = this.b;
            str = "Unable to find default className for '" + strK + "'";
        }
        rVar.e("MediationAdapterManager", str);
        return null;
    }

    public Collection<String> a() {
        Set setUnmodifiableSet;
        synchronized (this.c) {
            HashSet hashSet = new HashSet(this.d.size());
            Iterator<Class<? extends MaxAdapter>> it = this.d.values().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getName());
            }
            setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        }
        return setUnmodifiableSet;
    }

    public void a(String str, String str2, com.applovin.impl.mediation.a.a aVar) {
        synchronized (this.f) {
            this.a.z().e("MediationAdapterManager", "Adding " + str + " to list of disabled adapters.");
            this.g.add(new a(str, str2, aVar, this.a));
        }
    }

    public Collection<String> b() {
        Set setUnmodifiableSet;
        synchronized (this.c) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.e);
        }
        return setUnmodifiableSet;
    }

    public Collection<JSONObject> c() {
        ArrayList arrayList;
        synchronized (this.f) {
            arrayList = new ArrayList(this.g.size());
            Iterator<a> it = this.g.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a());
            }
        }
        return arrayList;
    }
}
