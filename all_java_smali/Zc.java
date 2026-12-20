package com.yandex.metrica.impl.ob;

import com.yodo1.mas.mediation.yandex.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Zc {
    static final Map<String, Integer> a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("1.00", 1);
        a.put("1.10", 2);
        a.put("1.11", 3);
        a.put("1.20", 4);
        a.put("1.21", 5);
        a.put("1.22", 6);
        a.put("1.23", 7);
        a.put("1.24", 8);
        a.put("1.26", 9);
        a.put("1.27", 10);
        a.put("1.40", 11);
        a.put("1.41", 12);
        a.put("1.42", 13);
        a.put("1.50", 14);
        a.put("1.51", 15);
        a.put("1.60", 16);
        a.put("1.61", 17);
        a.put("1.62", 18);
        a.put("1.63", 19);
        a.put("1.64", 20);
        a.put("1.65", 21);
        a.put("1.66", 22);
        a.put("1.67", 23);
        a.put("1.68", 24);
        a.put("1.69", 25);
        a.put("1.70", 26);
        a.put("1.71", 27);
        a.put("1.72", 28);
        a.put("1.80", 29);
        a.put("1.81", 30);
        a.put("1.82", 31);
        a.put("2.00", 32);
        a.put("2.10", 33);
        a.put("2.11", 34);
        a.put("2.20", 35);
        a.put("2.21", 36);
        a.put("2.22", 37);
        a.put("2.23", 38);
        a.put("2.30", 39);
        a.put("2.31", 40);
        a.put("2.32", 41);
        a.put("2.33", 42);
        a.put("2.40", 43);
        a.put("2.41", 44);
        a.put("2.42", 45);
        a.put("2.43", 46);
        a.put("2.50", 47);
        a.put("2.51", 48);
        a.put("2.52", 49);
        a.put("2.60", 50);
        a.put("2.61", 51);
        a.put("2.62", 52);
        a.put("2.63", 53);
        a.put("2.64", 54);
        a.put("2.70", 55);
        a.put("2.71", 56);
        a.put("2.72", 57);
        a.put("2.73", 58);
        a.put("2.74", 59);
        a.put("2.75", 60);
        a.put("2.76", 61);
        a.put("2.77", 62);
        a.put("2.78", 63);
        a.put("2.80", 64);
        a.put("2.81-RC1", 65);
        a.put("3.0.0", 66);
        a.put("3.1.0", 67);
        a.put("3.2.0", 68);
        a.put("3.2.1", 69);
        a.put("3.2.2", 70);
        a.put(BuildConfig.SDK_VERSION_NAME, 71);
        a.put("3.4.0", 72);
        a.put("3.5.0", 73);
        a.put("3.5.1", 74);
        a.put("3.5.2", 75);
        a.put("3.5.3", 76);
        a.put("3.6.0", 77);
        a.put("3.6.1", 78);
        a.put("3.6.2", 79);
        a.put("3.6.3", 80);
        a.put("3.6.4", 81);
        a.put("3.7.0", 82);
        a.put("3.7.1", 83);
        a.put("3.7.2", 84);
        a.put("3.8.0", 85);
        a.put("3.8.1", 85);
        a.put("3.9.0", 86);
        a.put("3.9.1", 86);
        a.put("3.9.2", 86);
        a.put("3.10.0", 87);
        a.put("3.11.0-RC1", 87);
        a.put("3.11.0", 87);
        a.put("3.12.0-RC1", 87);
        a.put("3.12.0", 87);
        a.put("3.13.0", 87);
        a.put("3.13.1", 87);
        a.put("3.13.2", 87);
        a.put("3.13.3", 87);
        a.put("3.14.0", 91);
        a.put("3.14.1", 91);
        a.put("3.14.2", 91);
        a.put("3.14.3", 91);
        a.put("3.15.0", 91);
        a.put("3.15.1", 91);
        a.put("3.16.0", 92);
        a.put("3.16.1", 92);
        a.put("3.16.2", 92);
        a.put("3.16.3", 92);
        a.put("3.17.0", 94);
        a.put("3.18.0", 94);
    }

    static String a(int i) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Integer> entry : a.entrySet()) {
            if (entry.getValue().intValue() == i) {
                arrayList.add(entry.getKey());
            }
        }
        if (arrayList.size() == 1) {
            return (String) arrayList.get(0);
        }
        return arrayList.size() != 0 ? String.format("One of %s", arrayList) : "unknown";
    }
}
