package com.iab.omid.library.inmobi.c;

import android.view.View;
import com.iab.omid.library.inmobi.d.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class c implements a {
    private final a a;

    public c(a aVar) {
        this.a = aVar;
    }

    ArrayList<View> a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        com.iab.omid.library.inmobi.b.a aVarA = com.iab.omid.library.inmobi.b.a.a();
        if (aVarA != null) {
            Collection<com.iab.omid.library.inmobi.adsession.a> collectionC = aVarA.c();
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionC.size() * 2) + 3);
            Iterator<com.iab.omid.library.inmobi.adsession.a> it = collectionC.iterator();
            while (it.hasNext()) {
                View viewC = it.next().c();
                if (viewC != null && f.c(viewC) && (rootView = viewC.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fA = f.a(rootView);
                    int size = arrayList.size();
                    while (size > 0 && f.a(arrayList.get(size - 1)) > fA) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.inmobi.c.a
    public JSONObject a(View view) {
        return com.iab.omid.library.inmobi.d.b.a(0, 0, 0, 0);
    }

    @Override // com.iab.omid.library.inmobi.c.a
    public void a(View view, JSONObject jSONObject, a.InterfaceC0143a interfaceC0143a, boolean z) {
        Iterator<View> it = a().iterator();
        while (it.hasNext()) {
            interfaceC0143a.a(it.next(), this.a, jSONObject);
        }
    }
}
