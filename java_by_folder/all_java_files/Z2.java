package com.facebook.ads.redexgen.X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class Z2 implements InterfaceC03766k {
    public static String[] A02 = {"2ZaMFzGKyd9hSHjcUno1udsEhbeu09ce", "vtEgA47YqlpfzAewuy7ISaRlDIFsO2a2", "0pnteHQI04JELPJiiEYAY3M", "2nICVeqwE", "Lm6L6ti1RgkYKkQwD0idrMIu4GdN9z0L", "56JOKRJet", "nEp6Q7dVZjXWwne9d2QyLy7miVXBQb0l", "dXPHGnc4ncUJghGdDaugHzl"};
    public final /* synthetic */ Z0 A00;
    public final /* synthetic */ List A01;

    public Z2(Z0 z0, List list) {
        this.A00 = z0;
        this.A01 = list;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        HashMap map = new HashMap();
        Iterator it = this.A01.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A02;
            if (strArr[2].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[2] = "3z5KEoLDxtAdyJAxPBbZMV2";
            strArr2[5] = "xCESy1UOQ";
            if (!zHasNext) {
                return this.A00.A02(map);
            }
            C03756j c03756j = (C03756j) it.next();
            if (c03756j.A02()) {
                String strA07 = Z0.A07((String) c03756j.A01());
                map.put(strA07, new Z1(Z0.A03(strA07)));
            }
        }
    }
}
