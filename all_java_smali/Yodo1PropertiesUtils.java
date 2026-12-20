package com.yodo1.sdk.kit;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class Yodo1PropertiesUtils {
    private static Yodo1PropertiesUtils c;
    private Properties a;
    private Properties b;

    private Yodo1PropertiesUtils() {
    }

    public static Yodo1PropertiesUtils getInstance() {
        if (c == null) {
            c = new Yodo1PropertiesUtils();
        }
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0020 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r0 r1
      0x0020: PHI (r0v2 java.io.InputStream) = (r0v1 java.io.InputStream), (r0v3 java.io.InputStream) binds: [B:19:0x003d, B:10:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0020: PHI (r1v2 java.util.Properties) = (r1v1 java.util.Properties), (r1v6 java.util.Properties) binds: [B:19:0x003d, B:10:0x001e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static Properties getPropertiesFromAssets(Context context, String str) {
        Properties properties;
        InputStream inputStreamOpen = null;
        try {
            try {
                if (TextUtils.isEmpty(str)) {
                    YLog.d("[Yodo1PropertiesUtils] filePath is null : ");
                    properties = null;
                } else {
                    properties = new Properties();
                    try {
                        inputStreamOpen = context.getAssets().open(str);
                        properties.load(inputStreamOpen);
                    } catch (Exception unused) {
                        YLog.d("[Yodo1PropertiesUtils] getProperties failed : " + str);
                    }
                }
            } finally {
                if (0 != 0) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception unused2) {
            properties = null;
        }
        return properties;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0039 A[EXC_TOP_SPLITTER, PHI: r0 r1
      0x0039: PHI (r0v5 java.io.InputStream) = (r0v3 java.io.InputStream), (r0v4 java.io.InputStream), (r0v6 java.io.InputStream) binds: [B:20:0x0037, B:28:0x0049, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r1v4 ??) = (r1v2 ??), (r1v3 ??), (r1v8 ??) binds: [B:20:0x0037, B:28:0x0049, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.Properties] */
    public static Properties getPropertiesFromRaw(Context context, int i) {
        ?? properties;
        InputStream inputStreamOpenRawResource = null;
        try {
            try {
                if (i > 0) {
                    properties = new Properties();
                    try {
                        inputStreamOpenRawResource = context.getResources().openRawResource(i);
                        properties.load(inputStreamOpenRawResource);
                        properties = properties;
                    } catch (IOException e) {
                        e = e;
                        e.printStackTrace();
                        YLog.d("[Yodo1PropertiesUtils] getPropertiesFromRaw failed");
                        if (inputStreamOpenRawResource != null) {
                            try {
                                inputStreamOpenRawResource.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        e.printStackTrace();
                        if (inputStreamOpenRawResource != null) {
                            inputStreamOpenRawResource.close();
                        }
                    }
                } else {
                    YLog.d("[Yodo1PropertiesUtils] res not found : " + i);
                    properties = 0;
                }
                if (inputStreamOpenRawResource != null) {
                    inputStreamOpenRawResource.close();
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            properties = inputStreamOpenRawResource;
        } catch (Exception e6) {
            e = e6;
            properties = inputStreamOpenRawResource;
        }
        return properties;
    }

    public String getBasicConfigValue(String str) {
        Properties properties = this.a;
        if (properties == null) {
            YLog.d("[Yodo1PropertiesUtils] get error, yodo1properties is not init ...");
            return null;
        }
        String property = properties.getProperty(str);
        if (TextUtils.isEmpty(property)) {
            YLog.d("[Yodo1PropertiesUtils] property not found : " + str);
        }
        return property;
    }

    public String getBasicConfigValueFromAssets(Context context, String str, String str2) {
        if (this.b == null) {
            this.b = getPropertiesFromAssets(context, str);
        }
        String property = this.b.getProperty(str2);
        if (TextUtils.isEmpty(property)) {
            YLog.d("[Yodo1PropertiesUtils] property not found : " + str2);
        }
        return property;
    }

    public void initProperties(Context context) {
        if (this.a == null) {
            int iRaw = RR.raw(context, "yodo1_games_config");
            if (iRaw > 0) {
                this.a = getPropertiesFromRaw(context, iRaw);
            } else {
                YLog.d("[Yodo1PropertiesUtils] file is not find, filename : yodo1_games_config");
            }
        }
    }

    public boolean putBasicConfigValue(String str, String str2) {
        Properties properties = this.a;
        if (properties == null) {
            YLog.d("[Yodo1PropertiesUtils] put error, is not init ...");
            return false;
        }
        properties.put(str, str2);
        return true;
    }
}
