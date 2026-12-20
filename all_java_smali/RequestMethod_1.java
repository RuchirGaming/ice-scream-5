package com.yodo1.nohttp;

import android.text.TextUtils;
import com.ironsource.mediationsdk.config.VersionInfo;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public enum RequestMethod {
    GET("GET"),
    POST("POST"),
    PUT("PUT"),
    DELETE("DELETE"),
    HEAD(VersionInfo.GIT_BRANCH),
    PATCH("PATCH"),
    OPTIONS("OPTIONS"),
    TRACE("TRACE");

    private final String value;

    /* JADX INFO: renamed from: com.yodo1.nohttp.RequestMethod$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$yodo1$nohttp$RequestMethod;

        static {
            int[] iArr = new int[RequestMethod.values().length];
            $SwitchMap$com$yodo1$nohttp$RequestMethod = iArr;
            try {
                iArr[RequestMethod.POST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$yodo1$nohttp$RequestMethod[RequestMethod.PUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$yodo1$nohttp$RequestMethod[RequestMethod.PATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$yodo1$nohttp$RequestMethod[RequestMethod.DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    RequestMethod(String str) {
        this.value = str;
    }

    public static RequestMethod reverse(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "GET";
        }
        switch (str.toUpperCase(Locale.ENGLISH)) {
            case "GET":
                return GET;
            case "POST":
                return POST;
            case "PUT":
                return PUT;
            case "DELETE":
                return DELETE;
            case "HEAD":
                return HEAD;
            case "PATCH":
                return PATCH;
            case "OPTIONS":
                return OPTIONS;
            case "TRACE":
                return TRACE;
            default:
                return GET;
        }
    }

    public boolean allowRequestBody() {
        int i = AnonymousClass1.$SwitchMap$com$yodo1$nohttp$RequestMethod[ordinal()];
        return i == 1 || i == 2 || i == 3 || i == 4;
    }

    public String getValue() {
        return this.value;
    }
}
