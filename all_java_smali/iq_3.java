package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUserDataModel;
import com.inmobi.unifiedId.InMobiUserDataTypes;
import java.util.HashMap;

/* JADX INFO: compiled from: HashedPII.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class iq {
    private static InMobiUserDataModel a;

    public static synchronized void a(InMobiUserDataModel inMobiUserDataModel) {
        a = inMobiUserDataModel;
    }

    public static InMobiUserDataTypes a() {
        InMobiUserDataModel inMobiUserDataModel = a;
        if (inMobiUserDataModel == null) {
            return null;
        }
        return a(inMobiUserDataModel.getPhoneNumber());
    }

    public static InMobiUserDataTypes b() {
        InMobiUserDataModel inMobiUserDataModel = a;
        if (inMobiUserDataModel == null) {
            return null;
        }
        return a(inMobiUserDataModel.getEmailId());
    }

    private static InMobiUserDataTypes a(InMobiUserDataTypes inMobiUserDataTypes) {
        if (inMobiUserDataTypes == null) {
            return null;
        }
        if (inMobiUserDataTypes.getMd5() == null && inMobiUserDataTypes.getSha1() == null && inMobiUserDataTypes.getSha256() == null) {
            return null;
        }
        return inMobiUserDataTypes;
    }

    public static HashMap<String, String> c() {
        InMobiUserDataModel inMobiUserDataModel = a;
        if (inMobiUserDataModel == null) {
            return null;
        }
        return inMobiUserDataModel.getExtras();
    }

    public static boolean b(InMobiUserDataModel inMobiUserDataModel) {
        InMobiUserDataModel inMobiUserDataModel2;
        if (inMobiUserDataModel == null && a == null) {
            return true;
        }
        if (inMobiUserDataModel == null || (inMobiUserDataModel2 = a) == null) {
            return false;
        }
        return inMobiUserDataModel.equals(inMobiUserDataModel2);
    }
}
