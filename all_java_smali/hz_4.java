package com.inmobi.media;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FileManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hz {
    private static final String a = hz.class.getSimpleName();

    public static boolean a(Context context) {
        Iterator it = Arrays.asList("carbpreference", "IMAdMLtvpRuleCache", "inmobiAppAnalyticsSession", "aeskeygenerate", "impref", "IMAdTrackerStatusUpload", "IMAdMMediationCache", "inmobiAppAnalyticsAppId", "inmobiAppAnalyticsSession", "inmobisdkaid", "IMAdTrackerStatusUpload", "testAppPref").iterator();
        while (it.hasNext()) {
            File file = new File("/data/data/" + context.getPackageName() + "/shared_prefs/" + ((String) it.next()) + ".xml");
            if (file.exists()) {
                file.delete();
            }
        }
        List listAsList = Arrays.asList(gp.a("carb_store"), gp.a("aes_key_store"), gp.a("mraid_js_store"), gp.a("omid_js_store"), gp.a("user_info_store"), gp.a("coppa_store"), gp.a("gesture_info_store"), gp.a("unified_id_info_store"), gp.a("app_bundle_store"));
        if (Build.VERSION.SDK_INT >= 24) {
            Iterator it2 = listAsList.iterator();
            while (it2.hasNext()) {
                context.deleteSharedPreferences((String) it2.next());
            }
        } else {
            Iterator it3 = listAsList.iterator();
            while (it3.hasNext()) {
                File file2 = new File("/data/data/" + context.getPackageName() + "/shared_prefs/" + ((String) it3.next()) + ".xml");
                if (file2.exists()) {
                    file2.delete();
                }
            }
        }
        for (String str : Arrays.asList("inmobi.cache", "inmobi.cache.data", "inmobi.cache.data.events.number", "inmobi.cache.data.events.timestamp")) {
            if (context.getCacheDir() != null) {
                File file3 = new File(context.getCacheDir(), str);
                if (file3.exists()) {
                    file3.delete();
                }
            }
        }
        for (String str2 : Arrays.asList("eventlog", "imai_click_events")) {
            if (context.getDir("data", 0) != null) {
                File file4 = new File(context.getDir("data", 0), str2);
                if (file4.exists()) {
                    file4.delete();
                }
            }
        }
        return b(context).size() != 0;
    }

    private static boolean a(Context context, String str) {
        File databasePath = context.getDatabasePath(str);
        return databasePath == null || !databasePath.exists() || context.deleteDatabase(str);
    }

    public static List<String> b(Context context) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        hashSet.add("adcache.db");
        hashSet.add("appengage.db");
        hashSet.add("im.db");
        hashSet.add("ltvp.db");
        hashSet.add("analytics.db");
        hashSet.add("com.im.db");
        hashSet.add("IMInitialization.db");
        String[] strArrDatabaseList = context.databaseList();
        if (strArrDatabaseList != null && strArrDatabaseList.length > 0) {
            for (String str : strArrDatabaseList) {
                if (hashSet.contains(str) && !a(context, str)) {
                    arrayList.add(str);
                } else if (str.matches("com\\.im_([0-9]+\\.){3}db") && !str.equals(gn.a) && !a(context, str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public static void a(File file) {
        try {
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            a(file2);
                        } else {
                            file2.delete();
                        }
                    }
                }
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    public static long a(String str) {
        try {
            File file = new File(Uri.parse(str).getPath());
            if (file.exists()) {
                return file.length();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }
}
