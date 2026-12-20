package com.yandex.metrica.impl.ob;

import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1686na {
    private final Context a;
    private final b b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.na$a */
    public static class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.na$b */
    static class b {
        b() {
        }

        StatFs a() {
            return new StatFs(Environment.getDataDirectory().getAbsolutePath());
        }
    }

    public C1686na(Context context) {
        this(context, new b());
    }

    private a b() {
        try {
            StatFs statFsA = this.b.a();
            long blockSizeLong = statFsA.getBlockSizeLong();
            return new a((statFsA.getBlockCountLong() * blockSizeLong) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID, (statFsA.getAvailableBlocksLong() * blockSizeLong) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
        } catch (Throwable unused) {
            return new a(0L, 0L);
        }
    }

    private a c() {
        long freeBytes;
        StorageStatsManager storageStatsManager = (StorageStatsManager) this.a.getSystemService("storagestats");
        StorageManager storageManager = (StorageManager) this.a.getSystemService("storage");
        long totalBytes = 0;
        if (storageManager == null || storageStatsManager == null) {
            freeBytes = 0;
        } else {
            Iterator<StorageVolume> it = storageManager.getStorageVolumes().iterator();
            freeBytes = 0;
            while (it.hasNext()) {
                try {
                    String uuid = it.next().getUuid();
                    UUID uuidFromString = uuid == null ? StorageManager.UUID_DEFAULT : UUID.fromString(uuid);
                    totalBytes += storageStatsManager.getTotalBytes(uuidFromString);
                    freeBytes += storageStatsManager.getFreeBytes(uuidFromString);
                } catch (Throwable unused) {
                }
            }
        }
        return new a(totalBytes / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID, freeBytes / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
    }

    private a d() {
        try {
            StatFs statFsA = this.b.a();
            long blockSize = statFsA.getBlockSize();
            return new a((((long) statFsA.getBlockCount()) * blockSize) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID, (((long) statFsA.getAvailableBlocks()) * blockSize) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
        } catch (Throwable unused) {
            return new a(0L, 0L);
        }
    }

    public a a() {
        if (C1818sd.a(26)) {
            return c();
        }
        return C1818sd.a(18) ? b() : d();
    }

    C1686na(Context context, b bVar) {
        this.a = context;
        this.b = bVar;
    }
}
