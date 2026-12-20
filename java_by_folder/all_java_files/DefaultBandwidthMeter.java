package com.google.android.exoplayer2.upstream;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.SlidingPercentile;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.ironsource.environment.TokenConstants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TapjoyConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {
    private static final int BYTES_TRANSFERRED_FOR_ESTIMATE = 524288;
    private static final int COUNTRY_GROUP_INDEX_2G = 1;
    private static final int COUNTRY_GROUP_INDEX_3G = 2;
    private static final int COUNTRY_GROUP_INDEX_4G = 3;
    private static final int COUNTRY_GROUP_INDEX_5G_NSA = 4;
    private static final int COUNTRY_GROUP_INDEX_WIFI = 0;
    public static final long DEFAULT_INITIAL_BITRATE_ESTIMATE = 1000000;
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_4G;
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA;
    public static final int DEFAULT_SLIDING_WINDOW_MAX_WEIGHT = 2000;
    private static final int ELAPSED_MILLIS_FOR_ESTIMATE = 2000;
    private static DefaultBandwidthMeter singletonInstance;
    private long bitrateEstimate;
    private final Clock clock;
    private final Context context;
    private final BandwidthMeter.EventListener.EventDispatcher eventDispatcher;
    private final ImmutableMap<Integer, Long> initialBitrateEstimates;
    private long lastReportedBitrateEstimate;
    private int networkType;
    private int networkTypeOverride;
    private boolean networkTypeOverrideSet;
    private long sampleBytesTransferred;
    private long sampleStartTimeMs;
    private final SlidingPercentile slidingPercentile;
    private int streamCount;
    private long totalBytesTransferred;
    private long totalElapsedTimeMs;
    public static final ImmutableListMultimap<String, Integer> DEFAULT_INITIAL_BITRATE_COUNTRY_GROUPS = createInitialBitrateCountryGroupAssignment();
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = ImmutableList.of(6100000L, 3800000L, 2100000L, 1300000L, 590000L);
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = ImmutableList.of(218000L, 159000L, 145000L, 130000L, 112000L);
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = ImmutableList.of(2200000L, 1300000L, 930000L, 730000L, 530000L);

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public TransferListener getTransferListener() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferInitializing(DataSource dataSource, DataSpec dataSpec, boolean z) {
    }

    static {
        Long lValueOf = Long.valueOf(TapjoyConstants.SESSION_ID_INACTIVITY_TIME);
        DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = ImmutableList.of(4800000L, 2700000L, (long) lValueOf, 1200000L, 630000L);
        DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA = ImmutableList.of((Long) 12000000L, (Long) 8800000L, (Long) 5900000L, (Long) 3500000L, lValueOf);
    }

    public static final class Builder {
        private Clock clock;
        private final Context context;
        private Map<Integer, Long> initialBitrateEstimates;
        private boolean resetOnNetworkTypeChange;
        private int slidingWindowMaxWeight;

        public Builder(Context context) {
            this.context = context == null ? null : context.getApplicationContext();
            this.initialBitrateEstimates = getInitialBitrateEstimatesForCountry(Util.getCountryCode(context));
            this.slidingWindowMaxWeight = 2000;
            this.clock = Clock.DEFAULT;
            this.resetOnNetworkTypeChange = true;
        }

        public Builder setSlidingWindowMaxWeight(int i) {
            this.slidingWindowMaxWeight = i;
            return this;
        }

        public Builder setInitialBitrateEstimate(long j) {
            Iterator<Integer> it = this.initialBitrateEstimates.keySet().iterator();
            while (it.hasNext()) {
                setInitialBitrateEstimate(it.next().intValue(), j);
            }
            return this;
        }

        public Builder setInitialBitrateEstimate(int i, long j) {
            this.initialBitrateEstimates.put(Integer.valueOf(i), Long.valueOf(j));
            return this;
        }

        public Builder setInitialBitrateEstimate(String str) {
            this.initialBitrateEstimates = getInitialBitrateEstimatesForCountry(Util.toUpperInvariant(str));
            return this;
        }

        public Builder setClock(Clock clock) {
            this.clock = clock;
            return this;
        }

        public Builder setResetOnNetworkTypeChange(boolean z) {
            this.resetOnNetworkTypeChange = z;
            return this;
        }

        public DefaultBandwidthMeter build() {
            return new DefaultBandwidthMeter(this.context, this.initialBitrateEstimates, this.slidingWindowMaxWeight, this.clock, this.resetOnNetworkTypeChange);
        }

        private static Map<Integer, Long> getInitialBitrateEstimatesForCountry(String str) {
            ImmutableList<Integer> countryGroupIndices = getCountryGroupIndices(str);
            HashMap map = new HashMap(6);
            map.put(0, 1000000L);
            map.put(2, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI.get(countryGroupIndices.get(0).intValue()));
            map.put(3, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G.get(countryGroupIndices.get(1).intValue()));
            map.put(4, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G.get(countryGroupIndices.get(2).intValue()));
            map.put(5, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G.get(countryGroupIndices.get(3).intValue()));
            map.put(9, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA.get(countryGroupIndices.get(4).intValue()));
            map.put(7, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI.get(countryGroupIndices.get(0).intValue()));
            return map;
        }

        private static ImmutableList<Integer> getCountryGroupIndices(String str) {
            ImmutableList<Integer> immutableList = DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_COUNTRY_GROUPS.get(str);
            return immutableList.isEmpty() ? ImmutableList.of(2, 2, 2, 2, 2) : immutableList;
        }
    }

    public static synchronized DefaultBandwidthMeter getSingletonInstance(Context context) {
        if (singletonInstance == null) {
            singletonInstance = new Builder(context).build();
        }
        return singletonInstance;
    }

    @Deprecated
    public DefaultBandwidthMeter() {
        this(null, ImmutableMap.of(), 2000, Clock.DEFAULT, false);
    }

    private DefaultBandwidthMeter(Context context, Map<Integer, Long> map, int i, Clock clock, boolean z) {
        this.context = context == null ? null : context.getApplicationContext();
        this.initialBitrateEstimates = ImmutableMap.copyOf((Map) map);
        this.eventDispatcher = new BandwidthMeter.EventListener.EventDispatcher();
        this.slidingPercentile = new SlidingPercentile(i);
        this.clock = clock;
        int networkType = context == null ? 0 : Util.getNetworkType(context);
        this.networkType = networkType;
        this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(networkType);
        if (context == null || !z) {
            return;
        }
        ConnectivityActionReceiver.getInstance(context).register(this);
    }

    public synchronized void setNetworkTypeOverride(int i) {
        this.networkTypeOverride = i;
        this.networkTypeOverrideSet = true;
        onConnectivityAction();
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
        return this.bitrateEstimate;
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void addEventListener(Handler handler, BandwidthMeter.EventListener eventListener) {
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(eventListener);
        this.eventDispatcher.addListener(handler, eventListener);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void removeEventListener(BandwidthMeter.EventListener eventListener) {
        this.eventDispatcher.removeListener(eventListener);
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferStart(DataSource dataSource, DataSpec dataSpec, boolean z) {
        if (isTransferAtFullNetworkSpeed(dataSpec, z)) {
            if (this.streamCount == 0) {
                this.sampleStartTimeMs = this.clock.elapsedRealtime();
            }
            this.streamCount++;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onBytesTransferred(DataSource dataSource, DataSpec dataSpec, boolean z, int i) {
        if (isTransferAtFullNetworkSpeed(dataSpec, z)) {
            this.sampleBytesTransferred += (long) i;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferEnd(DataSource dataSource, DataSpec dataSpec, boolean z) {
        if (isTransferAtFullNetworkSpeed(dataSpec, z)) {
            Assertions.checkState(this.streamCount > 0);
            long jElapsedRealtime = this.clock.elapsedRealtime();
            int i = (int) (jElapsedRealtime - this.sampleStartTimeMs);
            this.totalElapsedTimeMs += (long) i;
            this.totalBytesTransferred += this.sampleBytesTransferred;
            if (i > 0) {
                this.slidingPercentile.addSample((int) Math.sqrt(this.sampleBytesTransferred), (this.sampleBytesTransferred * 8000.0f) / i);
                if (this.totalElapsedTimeMs >= 2000 || this.totalBytesTransferred >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    this.bitrateEstimate = (long) this.slidingPercentile.getPercentile(0.5f);
                }
                maybeNotifyBandwidthSample(i, this.sampleBytesTransferred, this.bitrateEstimate);
                this.sampleStartTimeMs = jElapsedRealtime;
                this.sampleBytesTransferred = 0L;
            }
            this.streamCount--;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onConnectivityAction() {
        int networkType;
        if (this.networkTypeOverrideSet) {
            networkType = this.networkTypeOverride;
        } else {
            networkType = this.context == null ? 0 : Util.getNetworkType(this.context);
        }
        if (this.networkType == networkType) {
            return;
        }
        this.networkType = networkType;
        if (networkType != 1 && networkType != 0 && networkType != 8) {
            this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(networkType);
            long jElapsedRealtime = this.clock.elapsedRealtime();
            maybeNotifyBandwidthSample(this.streamCount > 0 ? (int) (jElapsedRealtime - this.sampleStartTimeMs) : 0, this.sampleBytesTransferred, this.bitrateEstimate);
            this.sampleStartTimeMs = jElapsedRealtime;
            this.sampleBytesTransferred = 0L;
            this.totalBytesTransferred = 0L;
            this.totalElapsedTimeMs = 0L;
            this.slidingPercentile.reset();
        }
    }

    private void maybeNotifyBandwidthSample(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.lastReportedBitrateEstimate) {
            return;
        }
        this.lastReportedBitrateEstimate = j2;
        this.eventDispatcher.bandwidthSample(i, j, j2);
    }

    private long getInitialBitrateEstimateForNetworkType(int i) {
        Long l = this.initialBitrateEstimates.get(Integer.valueOf(i));
        if (l == null) {
            l = this.initialBitrateEstimates.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    private static boolean isTransferAtFullNetworkSpeed(DataSpec dataSpec, boolean z) {
        return z && !dataSpec.isFlagSet(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class ConnectivityActionReceiver extends BroadcastReceiver {
        private static ConnectivityActionReceiver staticInstance;
        private final Handler mainHandler = new Handler(Looper.getMainLooper());
        private final ArrayList<WeakReference<DefaultBandwidthMeter>> bandwidthMeters = new ArrayList<>();

        public static synchronized ConnectivityActionReceiver getInstance(Context context) {
            if (staticInstance == null) {
                staticInstance = new ConnectivityActionReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(staticInstance, intentFilter);
            }
            return staticInstance;
        }

        private ConnectivityActionReceiver() {
        }

        public synchronized void register(final DefaultBandwidthMeter defaultBandwidthMeter) {
            removeClearedReferences();
            this.bandwidthMeters.add(new WeakReference<>(defaultBandwidthMeter));
            this.mainHandler.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.-$$Lambda$DefaultBandwidthMeter$ConnectivityActionReceiver$5orKCfoWtCCTqIpHqEoV-8DMTWQ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$register$0$DefaultBandwidthMeter$ConnectivityActionReceiver(defaultBandwidthMeter);
                }
            });
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            removeClearedReferences();
            for (int i = 0; i < this.bandwidthMeters.size(); i++) {
                DefaultBandwidthMeter defaultBandwidthMeter = this.bandwidthMeters.get(i).get();
                if (defaultBandwidthMeter != null) {
                    lambda$register$0$DefaultBandwidthMeter$ConnectivityActionReceiver(defaultBandwidthMeter);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: updateBandwidthMeter, reason: merged with bridge method [inline-methods] */
        public void lambda$register$0$DefaultBandwidthMeter$ConnectivityActionReceiver(DefaultBandwidthMeter defaultBandwidthMeter) {
            defaultBandwidthMeter.onConnectivityAction();
        }

        private void removeClearedReferences() {
            for (int size = this.bandwidthMeters.size() - 1; size >= 0; size--) {
                if (this.bandwidthMeters.get(size).get() == null) {
                    this.bandwidthMeters.remove(size);
                }
            }
        }
    }

    private static ImmutableListMultimap<String, Integer> createInitialBitrateCountryGroupAssignment() {
        ImmutableListMultimap.Builder builder = ImmutableListMultimap.builder();
        builder.putAll("AD", (Object[]) new Integer[]{1, 2, 0, 0, 2});
        builder.putAll("AE", (Object[]) new Integer[]{1, 4, 4, 4, 1});
        builder.putAll("AF", (Object[]) new Integer[]{4, 4, 3, 4, 2});
        builder.putAll("AG", (Object[]) new Integer[]{2, 2, 1, 1, 2});
        builder.putAll("AI", (Object[]) new Integer[]{1, 2, 2, 2, 2});
        builder.putAll("AL", (Object[]) new Integer[]{1, 1, 0, 1, 2});
        builder.putAll("AM", (Object[]) new Integer[]{2, 2, 1, 2, 2});
        builder.putAll("AO", (Object[]) new Integer[]{3, 4, 4, 2, 2});
        builder.putAll("AR", (Object[]) new Integer[]{2, 4, 2, 2, 2});
        builder.putAll("AS", (Object[]) new Integer[]{2, 2, 4, 3, 2});
        builder.putAll("AT", (Object[]) new Integer[]{0, 3, 0, 0, 2});
        builder.putAll("AU", (Object[]) new Integer[]{0, 2, 0, 1, 1});
        builder.putAll("AW", (Object[]) new Integer[]{1, 2, 0, 4, 2});
        builder.putAll("AX", (Object[]) new Integer[]{0, 2, 2, 2, 2});
        builder.putAll("AZ", (Object[]) new Integer[]{3, 3, 3, 4, 2});
        builder.putAll("BA", (Object[]) new Integer[]{1, 1, 0, 1, 2});
        builder.putAll("BB", (Object[]) new Integer[]{0, 2, 0, 0, 2});
        builder.putAll("BD", (Object[]) new Integer[]{2, 0, 3, 3, 2});
        builder.putAll("BE", (Object[]) new Integer[]{0, 1, 2, 3, 2});
        builder.putAll("BF", (Object[]) new Integer[]{4, 4, 4, 2, 2});
        builder.putAll("BG", (Object[]) new Integer[]{0, 1, 0, 0, 2});
        builder.putAll("BH", (Object[]) new Integer[]{1, 0, 2, 4, 2});
        builder.putAll("BI", (Object[]) new Integer[]{4, 4, 4, 4, 2});
        builder.putAll("BJ", (Object[]) new Integer[]{4, 4, 3, 4, 2});
        builder.putAll("BL", (Object[]) new Integer[]{1, 2, 2, 2, 2});
        builder.putAll("BM", (Object[]) new Integer[]{1, 2, 0, 0, 2});
        builder.putAll("BN", (Object[]) new Integer[]{4, 0, 1, 1, 2});
        builder.putAll("BO", (Object[]) new Integer[]{2, 3, 3, 2, 2});
        builder.putAll("BQ", (Object[]) new Integer[]{1, 2, 1, 2, 2});
        builder.putAll("BR", (Object[]) new Integer[]{2, 4, 2, 1, 2});
        builder.putAll("BS", (Object[]) new Integer[]{3, 2, 2, 3, 2});
        builder.putAll("BT", (Object[]) new Integer[]{3, 0, 3, 2, 2});
        builder.putAll("BW", (Object[]) new Integer[]{3, 4, 2, 2, 2});
        builder.putAll("BY", (Object[]) new Integer[]{1, 0, 2, 1, 2});
        builder.putAll("BZ", (Object[]) new Integer[]{2, 2, 2, 1, 2});
        builder.putAll("CA", (Object[]) new Integer[]{0, 3, 1, 2, 3});
        builder.putAll("CD", (Object[]) new Integer[]{4, 3, 2, 2, 2});
        builder.putAll("CF", (Object[]) new Integer[]{4, 2, 2, 2, 2});
        builder.putAll("CG", (Object[]) new Integer[]{3, 4, 1, 1, 2});
        builder.putAll("CH", (Object[]) new Integer[]{0, 1, 0, 0, 0});
        builder.putAll("CI", (Object[]) new Integer[]{3, 3, 3, 3, 2});
        builder.putAll("CK", (Object[]) new Integer[]{3, 2, 1, 0, 2});
        builder.putAll("CL", (Object[]) new Integer[]{1, 1, 2, 3, 2});
        builder.putAll("CM", (Object[]) new Integer[]{3, 4, 3, 2, 2});
        builder.putAll("CN", (Object[]) new Integer[]{2, 2, 2, 1, 3});
        builder.putAll("CO", (Object[]) new Integer[]{2, 4, 3, 2, 2});
        builder.putAll("CR", (Object[]) new Integer[]{2, 3, 4, 4, 2});
        builder.putAll("CU", (Object[]) new Integer[]{4, 4, 2, 1, 2});
        builder.putAll("CV", (Object[]) new Integer[]{2, 3, 3, 3, 2});
        builder.putAll("CW", (Object[]) new Integer[]{1, 2, 0, 0, 2});
        builder.putAll("CY", (Object[]) new Integer[]{1, 2, 0, 0, 2});
        builder.putAll("CZ", (Object[]) new Integer[]{0, 1, 0, 0, 2});
        builder.putAll("DE", (Object[]) new Integer[]{0, 1, 1, 2, 0});
        builder.putAll("DJ", (Object[]) new Integer[]{4, 1, 4, 4, 2});
        builder.putAll("DK", (Object[]) new Integer[]{0, 0, 1, 0, 2});
        builder.putAll("DM", (Object[]) new Integer[]{1, 2, 2, 2, 2});
        builder.putAll("DO", (Object[]) new Integer[]{3, 4, 4, 4, 2});
        builder.putAll("DZ", (Object[]) new Integer[]{3, 2, 4, 4, 2});
        builder.putAll("EC", (Object[]) new Integer[]{2, 4, 3, 2, 2});
        builder.putAll("EE", (Object[]) new Integer[]{0, 0, 0, 0, 2});
        builder.putAll("EG", (Object[]) new Integer[]{3, 4, 2, 1, 2});
        builder.putAll("EH", (Object[]) new Integer[]{2, 2, 2, 2, 2});
        builder.putAll("ER", (Object[]) new Integer[]{4, 2, 2, 2, 2});
        builder.putAll("ES", (Object[]) new Integer[]{0, 1, 2, 1, 2});
        builder.putAll("ET", (Object[]) new Integer[]{4, 4, 4, 1, 2});
        builder.putAll("FI", (Object[]) new Integer[]{0, 0, 1, 0, 0});
        builder.putAll("FJ", (Object[]) new Integer[]{3, 0, 3, 3, 2});
        builder.putAll("FK", (Object[]) new Integer[]{2, 2, 2, 2, 2});
        builder.putAll("FM", (Object[]) new Integer[]{4, 2, 4, 3, 2});
        builder.putAll("FO", (Object[]) new Integer[]{0, 2, 0, 0, 2});
        builder.putAll("FR", (Object[]) new Integer[]{1, 0, 2, 1, 2});
        builder.putAll("GA", (Object[]) new Integer[]{3, 3, 1, 0, 2});
        builder.putAll("GB", (Object[]) new Integer[]{0, 0, 1, 2, 2});
        builder.putAll("GD", (Object[]) new Integer[]{1, 2, 2, 2, 2});
        builder.putAll("GE", (Object[]) new Integer[]{1, 0, 1, 3, 2});
        builder.putAll("GF", (Object[]) new Integer[]{2, 2, 2, 4, 2});
        builder.putAll("GG", (Object[]) new Integer[]{0, 2, 0, 0, 2});
        builder.putAll("GH", (Object[]) new Integer[]{3, 2, 3, 2, 2});
        builder.putAll("GI", (Object[]) new Integer[]{0, 2, 0, 0, 2});
        builder.putAll("GL", (Object[]) new Integer[]{1, 2, 2, 1, 2});
        builder.putAll("GM", (Object[]) new Integer[]{4, 3, 2, 4, 2});
        builder.putAll("GN", (Object[]) new Integer[]{4, 3, 4, 2, 2});
        builder.putAll("GP", (Object[]) new Integer[]{2, 2, 3, 4, 2});
        builder.putAll("GQ", (Object[]) new Integer[]{4, 2, 3, 4, 2});
        builder.putAll("GR", (Object[]) new Integer[]{1, 1, 0, 1, 2});
        builder.putAll("GT", (Object[]) new Integer[]{3, 2, 3, 2, 2});
        builder.putAll("GU", (Object[]) new Integer[]{1, 2, 4, 4, 2});
        builder.putAll("GW", (Object[]) new Integer[]{3, 4, 4, 3, 2});
        builder.putAll("GY", (Object[]) new Integer[]{3, 3, 1, 0, 2});
        builder.putAll("HK", (Object[]) new Integer[]{0, 2, 3, 4, 2});
        builder.putAll("HN", (Object[]) new Integer[]{3, 0, 3, 3, 2});
        builder.putAll("HR", (Object[]) new Integer[]{1, 1, 0, 1, 2});
        builder.putAll("HT", (Object[]) new Integer[]{4, 3, 4, 4, 2});
        builder.putAll("HU", (Object[]) new Integer[]{0, 1, 0, 0, 2});
        builder.putAll("ID", (Object[]) new Integer[]{3, 2, 2, 3, 2});
        builder.putAll("IE", (Object[]) new Integer[]{0, 0, 1, 1, 2});
        builder.putAll("IL", (Object[]) new Integer[]{1, 0, 2, 3, 2});
        builder.putAll("IM", (Object[]) new Integer[]{0, 2, 0, 1, 2});
        builder.putAll("IN", (Object[]) new Integer[]{2, 1, 3, 3, 2});
        builder.putAll("IO", (Object[]) new Integer[]{4, 2, 2, 4, 2});
        builder.putAll("IQ", (Object[]) new Integer[]{3, 2, 4, 3, 2});
        builder.putAll("IR", (Object[]) new Integer[]{4, 2, 3, 4, 2});
        builder.putAll(IronSourceConstants.INTERSTITIAL_EVENT_TYPE, (Object[]) new Integer[]{0, 2, 0, 0, 2});
        builder.putAll("IT", (Object[]) new Integer[]{0, 0, 1, 1, 2});
        builder.putAll("JE", (Object[]) new Integer[]{2, 2, 0, 2, 2});
        builder.putAll("JM", (Object[]) new Integer[]{3, 3, 4, 4, 2});
        builder.putAll("JO", (Object[]) new Integer[]{1, 2, 1, 1, 2});
        builder.putAll("JP", (Object[]) new Integer[]{0, 2, 0, 1, 3});
        builder.putAll("KE", (Object[]) new Integer[]{3, 4, 2, 2, 2});
        builder.putAll("KG", (Object[]) new Integer[]{1, 0, 2, 2, 2});
        builder.putAll("KH", (Object[]) new Integer[]{2, 0, 4, 3, 2});
        builder.putAll("KI", (Object[]) new Integer[]{4, 2, 3, 1, 2});
        builder.putAll("KM", (Object[]) new Integer[]{4, 2, 2, 3, 2});
        builder.putAll("KN", (Object[]) new Integer[]{1, 2, 2, 2, 2});
        builder.putAll("KP", (Object[]) new Integer[]{4, 2, 2, 2, 2});
        builder.putAll("KR", (Object[]) new Integer[]{0, 2, 1, 1, 1});
        builder.putAll("KW", (Object[]) new Integer[]{2, 3, 1, 1, 1});
        builder.putAll("KY", (Object[]) new Integer[]{1, 2, 0, 0, 2});
        builder.putAll("KZ", (Object[]) new Integer[]{1, 2, 2, 3, 2});
        builder.putAll("LA", (Object[]) new Integer[]{2, 2, 1, 1, 2});
        builder.putAll("LB", (Object[]) new Integer[]{3, 2, 0, 0, 2});
        builder.putAll("LC", (Object[]) new Integer[]{1, 1, 0, 0, 2});
        builder.putAll("LI", (Object[]) new Integer[]{0, 2, 2, 2, 2});
        builder.putAll("LK", (Object[]) new Integer[]{2, 0, 2, 3, 2});
        builder.putAll("LR", (Object[]) new Integer[]{3, 4, 3, 2, 2});
        builder.putAll("LS", (Object[]) new Integer[]{3, 3, 2, 3, 2});
        builder.putAll("LT", (Object[]) new Integer[]{0, 0, 0, 0, 2});
        builder.putAll("LU", (Object[]) new Integer[]{0, 0, 0, 0, 2});
        builder.putAll("LV", (Object[]) new Integer[]{0, 0, 0, 0, 2});
        builder.putAll("LY", (Object[]) new Integer[]{4, 2, 4, 3, 2});
        builder.putAll(RequestConfiguration.MAX_AD_CONTENT_RATING_MA, (Object[]) new Integer[]{2, 1, 2, 1, 2});
        builder.putAll("MC", (Object[]) new Integer[]{0, 2, 2, 2, 2});
        builder.putAll(TokenConstants.MINIMIZED_META_DATA, (Object[]) new Integer[]{1, 2, 0, 0, 2});
        builder.putAll("ME", (Object[]) new Integer[]{1, 2, 1, 2, 2});
        builder.putAll("MF", (Object[]) new Integer[]{1, 2, 1, 0, 2});
        builder.putAll("MG", (Object[]) new Integer[]{3, 4, 3, 3, 2});
        builder.putAll("MH", (Object[]) new Integer[]{4, 2, 2, 4, 2});
        builder.putAll("MK", (Object[]) new Integer[]{1, 0, 0, 0, 2});
        builder.putAll("ML", (Object[]) new Integer[]{4, 4, 1, 1, 2});
        builder.putAll("MM", (Object[]) new Integer[]{2, 3, 2, 2, 2});
        builder.putAll("MN", (Object[]) new Integer[]{2, 4, 1, 1, 2});
        builder.putAll("MO", (Object[]) new Integer[]{0, 2, 4, 4, 2});
        builder.putAll("MP", (Object[]) new Integer[]{0, 2, 2, 2, 2});
        builder.putAll("MQ", (Object[]) new Integer[]{2, 2, 2, 3, 2});
        builder.putAll("MR", (Object[]) new Integer[]{3, 0, 4, 2, 2});
        builder.putAll("MS", (Object[]) new Integer[]{1, 2, 2, 2, 2});
        builder.putAll("MT", (Object[]) new Integer[]{0, 2, 0, 1, 2});
        builder.putAll("MU", (Object[]) new Integer[]{3, 1, 2, 3, 2});
        builder.putAll("MV", (Object[]) new Integer[]{4, 3, 1, 4, 2});
        builder.putAll("MW", (Object[]) new Integer[]{4, 1, 1, 0, 2});
        builder.putAll("MX", (Object[]) new Integer[]{2, 4, 3, 3, 2});
        builder.putAll("MY", (Object[]) new Integer[]{2, 0, 3, 3, 2});
        builder.putAll("MZ", (Object[]) new Integer[]{3, 3, 2, 3, 2});
        builder.putAll("NA", (Object[]) new Integer[]{4, 3, 2, 2, 2});
        builder.putAll("NC", (Object[]) new Integer[]{2, 0, 4, 4, 2});
        builder.putAll("NE", (Object[]) new Integer[]{4, 4, 4, 4, 2});
        builder.putAll("NF", (Object[]) new Integer[]{2, 2, 2, 2, 2});
        builder.putAll("NG", (Object[]) new Integer[]{3, 3, 2, 2, 2});
        builder.putAll("NI", (Object[]) new Integer[]{3, 1, 4, 4, 2});
        builder.putAll("NL", (Object[]) new Integer[]{0, 2, 4, 2, 0});
        builder.putAll("NO", (Object[]) new Integer[]{0, 1, 1, 0, 2});
        builder.putAll("NP", (Object[]) new Integer[]{2, 0, 4, 3, 2});
        builder.putAll("NR", (Object[]) new Integer[]{4, 2, 3, 1, 2});
        builder.putAll("NU", (Object[]) new Integer[]{4, 2, 2, 2, 2});
        builder.putAll("NZ", (Object[]) new Integer[]{0, 2, 1, 2, 4});
        builder.putAll("OM", (Object[]) new Integer[]{2, 2, 0, 2, 2});
        builder.putAll("PA", (Object[]) new Integer[]{1, 3, 3, 4, 2});
        builder.putAll("PE", (Object[]) new Integer[]{2, 4, 4, 4, 2});
        builder.putAll("PF", (Object[]) new Integer[]{2, 2, 1, 1, 2});
        builder.putAll(RequestConfiguration.MAX_AD_CONTENT_RATING_PG, (Object[]) new Integer[]{4, 3, 3, 2, 2});
        builder.putAll("PH", (Object[]) new Integer[]{3, 0, 3, 4, 4});
        builder.putAll("PK", (Object[]) new Integer[]{3, 2, 3, 3, 2});
        builder.putAll("PL", (Object[]) new Integer[]{1, 0, 2, 2, 2});
        builder.putAll("PM", (Object[]) new Integer[]{0, 2, 2, 2, 2});
        builder.putAll("PR", (Object[]) new Integer[]{1, 2, 2, 3, 4});
        builder.putAll("PS", (Object[]) new Integer[]{3, 3, 2, 2, 2});
        builder.putAll("PT", (Object[]) new Integer[]{1, 1, 0, 0, 2});
        builder.putAll("PW", (Object[]) new Integer[]{1, 2, 3, 0, 2});
        builder.putAll("PY", (Object[]) new Integer[]{2, 0, 3, 3, 2});
        builder.putAll("QA", (Object[]) new Integer[]{2, 3, 1, 2, 2});
        builder.putAll("RE", (Object[]) new Integer[]{1, 0, 2, 1, 2});
        builder.putAll("RO", (Object[]) new Integer[]{1, 1, 1, 2, 2});
        builder.putAll("RS", (Object[]) new Integer[]{1, 2, 0, 0, 2});
        builder.putAll("RU", (Object[]) new Integer[]{0, 1, 0, 1, 2});
        builder.putAll("RW", (Object[]) new Integer[]{4, 3, 3, 4, 2});
        builder.putAll("SA", (Object[]) new Integer[]{2, 2, 2, 1, 2});
        builder.putAll("SB", (Object[]) new Integer[]{4, 2, 4, 2, 2});
        builder.putAll("SC", (Object[]) new Integer[]{4, 2, 0, 1, 2});
        builder.putAll("SD", (Object[]) new Integer[]{4, 4, 4, 3, 2});
        builder.putAll("SE", (Object[]) new Integer[]{0, 0, 0, 0, 2});
        builder.putAll("SG", (Object[]) new Integer[]{0, 0, 3, 3, 4});
        builder.putAll("SH", (Object[]) new Integer[]{4, 2, 2, 2, 2});
        builder.putAll("SI", (Object[]) new Integer[]{0, 1, 0, 0, 2});
        builder.putAll("SJ", (Object[]) new Integer[]{2, 2, 2, 2, 2});
        builder.putAll("SK", (Object[]) new Integer[]{0, 1, 0, 0, 2});
        builder.putAll("SL", (Object[]) new Integer[]{4, 3, 3, 1, 2});
        builder.putAll("SM", (Object[]) new Integer[]{0, 2, 2, 2, 2});
        builder.putAll("SN", (Object[]) new Integer[]{4, 4, 4, 3, 2});
        builder.putAll("SO", (Object[]) new Integer[]{3, 4, 4, 4, 2});
        builder.putAll("SR", (Object[]) new Integer[]{3, 2, 3, 1, 2});
        builder.putAll("SS", (Object[]) new Integer[]{4, 1, 4, 2, 2});
        builder.putAll("ST", (Object[]) new Integer[]{2, 2, 1, 2, 2});
        builder.putAll("SV", (Object[]) new Integer[]{2, 1, 4, 4, 2});
        builder.putAll("SX", (Object[]) new Integer[]{2, 2, 1, 0, 2});
        builder.putAll("SY", (Object[]) new Integer[]{4, 3, 2, 2, 2});
        builder.putAll("SZ", (Object[]) new Integer[]{3, 4, 3, 4, 2});
        builder.putAll("TC", (Object[]) new Integer[]{1, 2, 1, 0, 2});
        builder.putAll("TD", (Object[]) new Integer[]{4, 4, 4, 4, 2});
        builder.putAll("TG", (Object[]) new Integer[]{3, 2, 1, 0, 2});
        builder.putAll("TH", (Object[]) new Integer[]{1, 3, 4, 3, 0});
        builder.putAll("TJ", (Object[]) new Integer[]{4, 4, 4, 4, 2});
        builder.putAll("TL", (Object[]) new Integer[]{4, 1, 4, 4, 2});
        builder.putAll("TM", (Object[]) new Integer[]{4, 2, 1, 2, 2});
        builder.putAll("TN", (Object[]) new Integer[]{2, 1, 1, 1, 2});
        builder.putAll("TO", (Object[]) new Integer[]{3, 3, 4, 2, 2});
        builder.putAll("TR", (Object[]) new Integer[]{1, 2, 1, 1, 2});
        builder.putAll("TT", (Object[]) new Integer[]{1, 3, 1, 3, 2});
        builder.putAll("TV", (Object[]) new Integer[]{3, 2, 2, 4, 2});
        builder.putAll("TW", (Object[]) new Integer[]{0, 0, 0, 0, 1});
        builder.putAll("TZ", (Object[]) new Integer[]{3, 3, 3, 2, 2});
        builder.putAll(TokenConstants.MINIMIZED_USER_AGENT, (Object[]) new Integer[]{0, 3, 0, 0, 2});
        builder.putAll("UG", (Object[]) new Integer[]{3, 2, 2, 3, 2});
        builder.putAll("US", (Object[]) new Integer[]{0, 1, 3, 3, 3});
        builder.putAll("UY", (Object[]) new Integer[]{2, 1, 1, 1, 2});
        builder.putAll("UZ", (Object[]) new Integer[]{2, 0, 3, 2, 2});
        builder.putAll("VC", (Object[]) new Integer[]{2, 2, 2, 2, 2});
        builder.putAll("VE", (Object[]) new Integer[]{4, 4, 4, 4, 2});
        builder.putAll("VG", (Object[]) new Integer[]{2, 2, 1, 2, 2});
        builder.putAll("VI", (Object[]) new Integer[]{1, 2, 2, 4, 2});
        builder.putAll("VN", (Object[]) new Integer[]{0, 1, 4, 4, 2});
        builder.putAll("VU", (Object[]) new Integer[]{4, 1, 3, 1, 2});
        builder.putAll("WS", (Object[]) new Integer[]{3, 1, 4, 2, 2});
        builder.putAll("XK", (Object[]) new Integer[]{1, 1, 1, 0, 2});
        builder.putAll("YE", (Object[]) new Integer[]{4, 4, 4, 4, 2});
        builder.putAll("YT", (Object[]) new Integer[]{3, 2, 1, 3, 2});
        builder.putAll("ZA", (Object[]) new Integer[]{2, 3, 2, 2, 2});
        builder.putAll("ZM", (Object[]) new Integer[]{3, 2, 2, 3, 2});
        builder.putAll("ZW", (Object[]) new Integer[]{3, 3, 3, 3, 2});
        return builder.build();
    }
}
