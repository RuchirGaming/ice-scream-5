package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import com.applovin.impl.sdk.r;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c {
    private static c a;
    private static final Object b = new Object();
    private final Bundle c;
    private final int d;

    private c(Context context) {
        Bundle bundle = null;
        try {
            try {
                bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            } catch (Throwable th) {
                this.c = bundle;
                throw th;
            }
        } catch (PackageManager.NameNotFoundException e) {
            r.c("AndroidManifest", "Failed to get meta data.", e);
        }
        this.c = bundle;
        int i = 0;
        try {
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.getAssets().openXmlResourceParser("AndroidManifest.xml");
            int eventType = xmlResourceParserOpenXmlResourceParser.getEventType();
            int iIntValue = 0;
            do {
                if (2 == eventType) {
                    try {
                        if (xmlResourceParserOpenXmlResourceParser.getName().equals("application")) {
                            for (int i2 = 0; i2 < xmlResourceParserOpenXmlResourceParser.getAttributeCount(); i2++) {
                                String attributeName = xmlResourceParserOpenXmlResourceParser.getAttributeName(i2);
                                String attributeValue = xmlResourceParserOpenXmlResourceParser.getAttributeValue(i2);
                                if (attributeName.equals("networkSecurityConfig")) {
                                    iIntValue = Integer.valueOf(attributeValue.substring(1)).intValue();
                                    break;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i = iIntValue;
                        try {
                            r.c("AndroidManifest", "Failed to parse AndroidManifest.xml.", th);
                            return;
                        } finally {
                            this.d = i;
                        }
                    }
                }
                eventType = xmlResourceParserOpenXmlResourceParser.next();
            } while (eventType != 1);
            this.d = iIntValue;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static c a(Context context) {
        c cVar;
        synchronized (b) {
            if (a == null) {
                a = new c(context);
            }
            cVar = a;
        }
        return cVar;
    }

    public String a(String str, String str2) {
        Bundle bundle = this.c;
        return bundle != null ? bundle.getString(str, str2) : str2;
    }

    public boolean a() {
        return this.d != 0;
    }

    public boolean a(String str) {
        Bundle bundle = this.c;
        if (bundle != null) {
            return bundle.containsKey(str);
        }
        return false;
    }

    public boolean a(String str, boolean z) {
        Bundle bundle = this.c;
        return bundle != null ? bundle.getBoolean(str, z) : z;
    }
}
