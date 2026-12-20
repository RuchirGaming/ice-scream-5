package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.util.SparseArray;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TapjoyConstants;
import com.yandex.metrica.YandexMetrica;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class _i {
    public static final Boolean a = false;
    public static final int b = YandexMetrica.getLibraryApiLevel();
    private static final Ji c = new Ji();
    private static final Li d;
    private static final Ii e;
    public static final SparseArray<AbstractC1346aj> f;
    public static final SparseArray<AbstractC1346aj> g;

    public interface a {
        public static final List<String> a = C1818sd.a("incremental_id", "timestamp", "data");

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob._i$a$a, reason: collision with other inner class name */
        public interface InterfaceC0186a {
            public static final String a = String.format(Locale.US, "CREATE TABLE IF NOT EXISTS %s (incremental_id INTEGER NOT NULL,timestamp INTEGER, data TEXT)", "lbs_dat");
            public static final String b = String.format(Locale.US, "DROP TABLE IF EXISTS %s", "lbs_dat");
        }

        public interface b {
            public static final String a = String.format(Locale.US, "CREATE TABLE IF NOT EXISTS %s (incremental_id INTEGER NOT NULL,timestamp INTEGER, data TEXT)", "l_dat");
            public static final String b = String.format(Locale.US, "DROP TABLE IF EXISTS %s", "l_dat");
        }
    }

    public static final class b {
        public static final List<String> a = C1818sd.a("data_key", "value");
    }

    public interface c {
        public static final List<String> a = C1818sd.a(Constants.ParametersKeys.KEY, "value", "type");
    }

    public static final class d {
        public static ContentValues a() {
            ContentValues contentValues = new ContentValues();
            contentValues.put("API_LEVEL", Integer.valueOf(YandexMetrica.getLibraryApiLevel()));
            return contentValues;
        }
    }

    public static final class e {
        public static final List<String> a = C1818sd.a("id", "number", "global_number", "number_of_type", "name", "value", "type", "time", TapjoyConstants.TJC_SESSION_ID, "wifi_network_info", "cell_info", "location_info", "error_environment", "user_info", "session_type", "app_environment", "app_environment_revision", "truncated", TapjoyConstants.TJC_CONNECTION_TYPE, "cellular_connection_type", "custom_type", "wifi_access_point", "encrypting_mode", "profile_id", "first_occurrence_status", "battery_charge_type", "collection_mode", "has_omitted_data", "call_state");
        public static final String b = "CREATE TABLE IF NOT EXISTS reports (id INTEGER PRIMARY KEY,name TEXT,value TEXT,number INTEGER,global_number INTEGER,number_of_type INTEGER,type INTEGER,time INTEGER,session_id TEXT,wifi_network_info TEXT DEFAULT '',cell_info TEXT DEFAULT '',location_info TEXT DEFAULT '',error_environment TEXT,user_info TEXT,session_type INTEGER DEFAULT " + EnumC1952xh.FOREGROUND.a() + ",app_environment TEXT DEFAULT '" + JsonUtils.EMPTY_JSON + "',app_environment_revision INTEGER DEFAULT 0,truncated INTEGER DEFAULT 0," + TapjoyConstants.TJC_CONNECTION_TYPE + " INTEGER DEFAULT 2,cellular_connection_type TEXT,custom_type INTEGER DEFAULT 0, wifi_access_point TEXT, encrypting_mode INTEGER DEFAULT " + EnumC1995yy.NONE.a() + ", profile_id TEXT, first_occurrence_status INTEGER DEFAULT " + EnumC1919wa.UNKNOWN.e + ", battery_charge_type INTEGER DEFAULT " + C1996z.a.getId() + ", collection_mode TEXT, has_omitted_data INTEGER DEFAULT -1, call_state INTEGER DEFAULT 0 )";
    }

    public static final class f {
        public static final List<String> a = C1818sd.a("id", "start_time", "network_info", "report_request_parameters", "server_time_offset", "type", "obtained_before_first_sync");
        public static final String b = "CREATE TABLE IF NOT EXISTS sessions (id INTEGER,start_time INTEGER,network_info TEXT,report_request_parameters TEXT,server_time_offset INTEGER,type INTEGER DEFAULT " + EnumC1952xh.FOREGROUND.a() + ",obtained_before_first_sync INTEGER DEFAULT 0 )";
        public static final String c = String.format(Locale.US, "SELECT DISTINCT %s  FROM %s WHERE %s >=0 AND (SELECT count() FROM %5$s WHERE %5$s.%6$s = %2$s.%3$s AND %5$s.%7$s = %2$s.%4$s) > 0 ORDER BY %3$s LIMIT 1", "report_request_parameters", "sessions", "id", "type", "reports", TapjoyConstants.TJC_SESSION_ID, "session_type");
        public static final String d = String.format(Locale.US, "(select count(%s.%s) from %s where %s.%s = %s.%s) = 0 and cast(%s as integer) < ?", "reports", "id", "reports", "reports", TapjoyConstants.TJC_SESSION_ID, "sessions", "id", "id");
    }

    static {
        Li li = new Li();
        d = li;
        e = new Ii(c, li);
        f = c.h();
        g = c.g();
    }

    public static Ii a() {
        return e;
    }
}
