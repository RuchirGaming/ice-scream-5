package com.bytedance.sdk.adnet.d;

import com.google.android.exoplayer2.C;
import com.ironsource.sdk.constants.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: UrlBuilder.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class h {
    private final Map<String, List<String>> a;
    private String b;

    public h(String str) {
        this.a = new LinkedHashMap();
        this.b = str;
    }

    public h() {
        this.a = new LinkedHashMap();
        this.b = null;
    }

    public void a(String str, int i) {
        List<String> linkedList = this.a.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
        }
        linkedList.add(String.valueOf(i));
        this.a.put(str, linkedList);
    }

    public void a(String str, double d) {
        List<String> linkedList = this.a.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
        }
        linkedList.add(String.valueOf(d));
        this.a.put(str, linkedList);
    }

    public void a(String str, String str2) {
        List<String> linkedList = this.a.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
        }
        linkedList.add(String.valueOf(str2));
        this.a.put(str, linkedList);
    }

    public String a() {
        StringBuilder sb;
        String str;
        if (this.a.isEmpty()) {
            return this.b;
        }
        String strA = a(this.a, C.UTF8_NAME);
        String str2 = this.b;
        if (str2 == null || str2.length() == 0) {
            return strA;
        }
        if (this.b.indexOf(63) >= 0) {
            sb = new StringBuilder();
            sb.append(this.b);
            str = Constants.RequestParameters.AMPERSAND;
        } else {
            sb = new StringBuilder();
            sb.append(this.b);
            str = "?";
        }
        sb.append(str);
        sb.append(strA);
        return sb.toString();
    }

    public String a(Map<String, List<String>> map, String str) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String strB = b(entry.getKey(), str);
            List<String> value = entry.getValue();
            if (value != null && value.size() > 0) {
                Iterator<String> it = value.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    String strB2 = next != null ? b(next, str) : "";
                    if (sb.length() > 0) {
                        sb.append(Constants.RequestParameters.AMPERSAND);
                    }
                    sb.append(strB);
                    if (!strB2.isEmpty()) {
                        sb.append(Constants.RequestParameters.EQUAL);
                        sb.append(strB2);
                    }
                }
            }
        }
        return sb.toString();
    }

    private String b(String str, String str2) {
        if (str2 == null) {
            str2 = C.ISO88591_NAME;
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public String toString() {
        return a();
    }
}
