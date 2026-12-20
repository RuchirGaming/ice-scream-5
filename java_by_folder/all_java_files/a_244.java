package com.fyber.inneractive.sdk.l;

import android.app.Application;
import android.app.NotificationManager;
import android.app.usage.StorageStatsManager;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.exifinterface.media.ExifInterface;
import com.applovin.sdk.AppLovinEventTypes;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.n;
import com.fyber.inneractive.sdk.config.s;
import com.fyber.inneractive.sdk.config.t;
import com.fyber.inneractive.sdk.config.v;
import com.fyber.inneractive.sdk.util.l;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.network.ConnectivityService;
import com.ironsource.sdk.analytics.omid.OMIDManager;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.util.Calendar;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class a {
    static String a() {
        try {
            Class.forName("com.unity3d.player.UnityPlayer");
            return "unity3d";
        } catch (Throwable unused) {
            return TapjoyConstants.TJC_PLUGIN_NATIVE;
        }
    }

    static Boolean b() {
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                return Boolean.valueOf(((PowerManager) l.p().getSystemService("power")).isPowerSaveMode());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    static Long c() {
        try {
            Application applicationP = l.p();
            return Long.valueOf((a(applicationP, true) + applicationP.getCacheDir().getFreeSpace()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Boolean d() {
        boolean zIsWiredHeadsetOn;
        try {
            AudioManager audioManager = (AudioManager) l.p().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (Build.VERSION.SDK_INT >= 23) {
                zIsWiredHeadsetOn = false;
                for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
                    if (audioDeviceInfo.getType() == 22 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 12 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                        zIsWiredHeadsetOn = true;
                    }
                }
            } else {
                zIsWiredHeadsetOn = audioManager.isWiredHeadsetOn();
            }
            return Boolean.valueOf(zIsWiredHeadsetOn);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Long e() {
        UUID uuidNameUUIDFromBytes;
        long jA = 0;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                StorageStatsManager storageStatsManager = (StorageStatsManager) l.p().getSystemService("storagestats");
                for (StorageVolume storageVolume : ((StorageManager) l.p().getSystemService("storage")).getStorageVolumes()) {
                    try {
                        if (storageVolume.getUuid() == null) {
                            uuidNameUUIDFromBytes = StorageManager.UUID_DEFAULT;
                        } else {
                            uuidNameUUIDFromBytes = UUID.nameUUIDFromBytes(storageVolume.getUuid().getBytes());
                        }
                        if (uuidNameUUIDFromBytes != null) {
                            jA += storageStatsManager.getTotalBytes(uuidNameUUIDFromBytes) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                        }
                    } catch (Throwable unused) {
                    }
                }
            } else {
                Application applicationP = l.p();
                jA = (a(applicationP, false) + applicationP.getCacheDir().getTotalSpace()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
        } catch (Throwable unused2) {
        }
        return Long.valueOf(jA);
    }

    static String f() {
        try {
            boolean z = false;
            int ringerMode = ((AudioManager) l.p().getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getRingerMode();
            if (ringerMode == 0 || ringerMode == 1) {
                z = true;
            }
            return z ? "1" : "0";
        } catch (Throwable unused) {
            return "";
        }
    }

    static Boolean g() {
        int intExtra;
        try {
            Intent intentRegisterReceiver = l.p().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            boolean z = false;
            if (intentRegisterReceiver != null && ((intExtra = intentRegisterReceiver.getIntExtra("plugged", -1)) == 1 || intExtra == 2 || intExtra == 4)) {
                z = true;
            }
            return Boolean.valueOf(z);
        } catch (Throwable unused) {
            return null;
        }
    }

    static String h() {
        try {
            Intent intentRegisterReceiver = l.p().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return "";
            }
            float intExtra = (intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) * 100) / intentRegisterReceiver.getIntExtra("scale", -1);
            if (intExtra < 5.0f) {
                return "1";
            }
            if (intExtra <= 9.0f) {
                return "2";
            }
            if (intExtra <= 24.0f) {
                return ExifInterface.GPS_MEASUREMENT_3D;
            }
            if (intExtra <= 39.0f) {
                return "4";
            }
            if (intExtra <= 54.0f) {
                return "5";
            }
            if (intExtra <= 69.0f) {
                return "6";
            }
            if (intExtra <= 84.0f) {
                return OMIDManager.OMID_PARTNER_VERSION;
            }
            return intExtra <= 100.0f ? "8" : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    static Boolean i() {
        if (l.c("android.permission.BLUETOOTH") && Build.VERSION.SDK_INT >= 18) {
            try {
                BluetoothManager bluetoothManager = (BluetoothManager) l.p().getSystemService(ConnectivityService.NETWORK_TYPE_BLUETOOTH);
                if (bluetoothManager.getAdapter().getProfileConnectionState(1) != 2 && bluetoothManager.getAdapter().getProfileConnectionState(2) != 2) {
                    return null;
                }
                return true;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    static Boolean j() {
        if (Build.VERSION.SDK_INT < 17) {
            return null;
        }
        try {
            return Boolean.valueOf(Settings.System.getInt(l.p().getContentResolver(), "airplane_mode_on", 0) != 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Boolean k() {
        try {
            NotificationManager notificationManager = (NotificationManager) l.p().getSystemService("notification");
            if (Build.VERSION.SDK_INT < 23) {
                return null;
            }
            int currentInterruptionFilter = notificationManager.getCurrentInterruptionFilter();
            return Boolean.valueOf(currentInterruptionFilter >= 2 && currentInterruptionFilter <= 4);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static UnitDisplayType a(String str) {
        t tVarA;
        UnitDisplayType unitDisplayType = UnitDisplayType.INTERSTITIAL;
        s sVarB = com.fyber.inneractive.sdk.config.a.b(str);
        if (sVarB == null || sVarB.b.size() <= 0 || (tVarA = sVarB.a()) == null) {
            return unitDisplayType;
        }
        v vVar = tVarA.f;
        n nVar = tVarA.c;
        if (vVar != null) {
            return vVar.j;
        }
        return nVar != null ? nVar.b : unitDisplayType;
    }

    public static Long l() {
        try {
            return Long.valueOf(TimeUnit.MINUTES.convert(Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()), TimeUnit.MILLISECONDS));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean a(Context context) {
        try {
            String strY = l.y();
            return Build.VERSION.SDK_INT >= 19 && context.getExternalFilesDirs(null).length >= 2 && ("mounted".equals(strY) || "mounted_ro".equals(strY));
        } catch (Throwable unused) {
        }
    }

    private static long a(Context context, boolean z) {
        long totalSpace = 0;
        try {
            if (a(context)) {
                if (z) {
                    totalSpace = b(context).getFreeSpace();
                } else {
                    totalSpace = b(context).getTotalSpace();
                }
            }
        } catch (Throwable unused) {
        }
        return totalSpace;
    }

    private static File b(Context context) {
        if (context == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        for (File file : context.getExternalCacheDirs()) {
            if (!Environment.isExternalStorageEmulated(file)) {
                return file;
            }
        }
        return null;
    }
}
