package com.my.target;

import android.content.Context;
import android.content.SharedPreferences;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ij {
    private static volatile ij pP;
    private final SharedPreferences pQ;

    private ij(SharedPreferences sharedPreferences) {
        this.pQ = sharedPreferences;
    }

    public static ij ac(Context context) {
        ij ijVar = pP;
        if (ijVar == null) {
            synchronized (ij.class) {
                ijVar = pP;
                if (ijVar == null) {
                    ijVar = new ij(context.getSharedPreferences("mytarget_prefs", 0));
                    pP = ijVar;
                }
            }
        }
        return ijVar;
    }

    private int getInt(String str) {
        try {
            return this.pQ.getInt(str, -1);
        } catch (Throwable th) {
            ae.c("PrefsCache exception: " + th);
            return 0;
        }
    }

    private String getString(String str) {
        try {
            String string = this.pQ.getString(str, null);
            return string != null ? string : "";
        } catch (Throwable th) {
            ae.c("PrefsCache exception: " + th);
            return "";
        }
    }

    private void putInt(String str, int i) {
        try {
            SharedPreferences.Editor editorEdit = this.pQ.edit();
            editorEdit.putInt(str, i);
            editorEdit.commit();
        } catch (Throwable th) {
            ae.c("PrefsCache exception: " + th);
        }
    }

    private void putString(String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = this.pQ.edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
        } catch (Throwable th) {
            ae.c("PrefsCache exception: " + th);
        }
    }

    public void aj(String str) {
        putString("hoaid", str);
    }

    public void ak(String str) {
        putString("hlimit", str);
    }

    public void al(String str) {
        putString(Constants.CONVERT_INSTANCE_ID, str);
    }

    public String eW() {
        return getString("hoaid");
    }

    public String eX() {
        return getString("hlimit");
    }

    public String eY() {
        return getString(Constants.CONVERT_INSTANCE_ID);
    }

    public int getFlags() {
        return getInt("sdk_flags");
    }

    public void setFlags(int i) {
        putInt("sdk_flags", i);
    }
}
