package com.google.android.exoplayer2.extractor.mkv;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class MatroskaExtractor implements Extractor {
    private static final int BLOCK_ADDITIONAL_ID_VP9_ITU_T_35 = 4;
    private static final int BLOCK_ADD_ID_TYPE_DVCC = 1685480259;
    private static final int BLOCK_ADD_ID_TYPE_DVVC = 1685485123;
    private static final int BLOCK_STATE_DATA = 2;
    private static final int BLOCK_STATE_HEADER = 1;
    private static final int BLOCK_STATE_START = 0;
    private static final String CODEC_ID_AAC = "A_AAC";
    private static final String CODEC_ID_AC3 = "A_AC3";
    private static final String CODEC_ID_ACM = "A_MS/ACM";
    private static final String CODEC_ID_ASS = "S_TEXT/ASS";
    private static final String CODEC_ID_AV1 = "V_AV1";
    private static final String CODEC_ID_DTS = "A_DTS";
    private static final String CODEC_ID_DTS_EXPRESS = "A_DTS/EXPRESS";
    private static final String CODEC_ID_DTS_LOSSLESS = "A_DTS/LOSSLESS";
    private static final String CODEC_ID_DVBSUB = "S_DVBSUB";
    private static final String CODEC_ID_E_AC3 = "A_EAC3";
    private static final String CODEC_ID_FLAC = "A_FLAC";
    private static final String CODEC_ID_FOURCC = "V_MS/VFW/FOURCC";
    private static final String CODEC_ID_H264 = "V_MPEG4/ISO/AVC";
    private static final String CODEC_ID_H265 = "V_MPEGH/ISO/HEVC";
    private static final String CODEC_ID_MP2 = "A_MPEG/L2";
    private static final String CODEC_ID_MP3 = "A_MPEG/L3";
    private static final String CODEC_ID_MPEG2 = "V_MPEG2";
    private static final String CODEC_ID_MPEG4_AP = "V_MPEG4/ISO/AP";
    private static final String CODEC_ID_MPEG4_ASP = "V_MPEG4/ISO/ASP";
    private static final String CODEC_ID_MPEG4_SP = "V_MPEG4/ISO/SP";
    private static final String CODEC_ID_OPUS = "A_OPUS";
    private static final String CODEC_ID_PCM_FLOAT = "A_PCM/FLOAT/IEEE";
    private static final String CODEC_ID_PCM_INT_BIG = "A_PCM/INT/BIG";
    private static final String CODEC_ID_PCM_INT_LIT = "A_PCM/INT/LIT";
    private static final String CODEC_ID_PGS = "S_HDMV/PGS";
    private static final String CODEC_ID_SUBRIP = "S_TEXT/UTF8";
    private static final String CODEC_ID_THEORA = "V_THEORA";
    private static final String CODEC_ID_TRUEHD = "A_TRUEHD";
    private static final String CODEC_ID_VOBSUB = "S_VOBSUB";
    private static final String CODEC_ID_VORBIS = "A_VORBIS";
    private static final String CODEC_ID_VP8 = "V_VP8";
    private static final String CODEC_ID_VP9 = "V_VP9";
    private static final String DOC_TYPE_MATROSKA = "matroska";
    private static final String DOC_TYPE_WEBM = "webm";
    private static final int ENCRYPTION_IV_SIZE = 8;
    public static final int FLAG_DISABLE_SEEK_FOR_CUES = 1;
    private static final int FOURCC_COMPRESSION_DIVX = 1482049860;
    private static final int FOURCC_COMPRESSION_H263 = 859189832;
    private static final int FOURCC_COMPRESSION_VC1 = 826496599;
    private static final int ID_AUDIO = 225;
    private static final int ID_AUDIO_BIT_DEPTH = 25188;
    private static final int ID_BLOCK = 161;
    private static final int ID_BLOCK_ADDITIONAL = 165;
    private static final int ID_BLOCK_ADDITIONS = 30113;
    private static final int ID_BLOCK_ADDITION_MAPPING = 16868;
    private static final int ID_BLOCK_ADD_ID = 238;
    private static final int ID_BLOCK_ADD_ID_EXTRA_DATA = 16877;
    private static final int ID_BLOCK_ADD_ID_TYPE = 16871;
    private static final int ID_BLOCK_DURATION = 155;
    private static final int ID_BLOCK_GROUP = 160;
    private static final int ID_BLOCK_MORE = 166;
    private static final int ID_CHANNELS = 159;
    private static final int ID_CLUSTER = 524531317;
    private static final int ID_CODEC_DELAY = 22186;
    private static final int ID_CODEC_ID = 134;
    private static final int ID_CODEC_PRIVATE = 25506;
    private static final int ID_COLOUR = 21936;
    private static final int ID_COLOUR_PRIMARIES = 21947;
    private static final int ID_COLOUR_RANGE = 21945;
    private static final int ID_COLOUR_TRANSFER = 21946;
    private static final int ID_CONTENT_COMPRESSION = 20532;
    private static final int ID_CONTENT_COMPRESSION_ALGORITHM = 16980;
    private static final int ID_CONTENT_COMPRESSION_SETTINGS = 16981;
    private static final int ID_CONTENT_ENCODING = 25152;
    private static final int ID_CONTENT_ENCODINGS = 28032;
    private static final int ID_CONTENT_ENCODING_ORDER = 20529;
    private static final int ID_CONTENT_ENCODING_SCOPE = 20530;
    private static final int ID_CONTENT_ENCRYPTION = 20533;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS = 18407;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE = 18408;
    private static final int ID_CONTENT_ENCRYPTION_ALGORITHM = 18401;
    private static final int ID_CONTENT_ENCRYPTION_KEY_ID = 18402;
    private static final int ID_CUES = 475249515;
    private static final int ID_CUE_CLUSTER_POSITION = 241;
    private static final int ID_CUE_POINT = 187;
    private static final int ID_CUE_TIME = 179;
    private static final int ID_CUE_TRACK_POSITIONS = 183;
    private static final int ID_DEFAULT_DURATION = 2352003;
    private static final int ID_DISPLAY_HEIGHT = 21690;
    private static final int ID_DISPLAY_UNIT = 21682;
    private static final int ID_DISPLAY_WIDTH = 21680;
    private static final int ID_DOC_TYPE = 17026;
    private static final int ID_DOC_TYPE_READ_VERSION = 17029;
    private static final int ID_DURATION = 17545;
    private static final int ID_EBML = 440786851;
    private static final int ID_EBML_READ_VERSION = 17143;
    private static final int ID_FLAG_DEFAULT = 136;
    private static final int ID_FLAG_FORCED = 21930;
    private static final int ID_INFO = 357149030;
    private static final int ID_LANGUAGE = 2274716;
    private static final int ID_LUMNINANCE_MAX = 21977;
    private static final int ID_LUMNINANCE_MIN = 21978;
    private static final int ID_MASTERING_METADATA = 21968;
    private static final int ID_MAX_BLOCK_ADDITION_ID = 21998;
    private static final int ID_MAX_CLL = 21948;
    private static final int ID_MAX_FALL = 21949;
    private static final int ID_NAME = 21358;
    private static final int ID_PIXEL_HEIGHT = 186;
    private static final int ID_PIXEL_WIDTH = 176;
    private static final int ID_PRIMARY_B_CHROMATICITY_X = 21973;
    private static final int ID_PRIMARY_B_CHROMATICITY_Y = 21974;
    private static final int ID_PRIMARY_G_CHROMATICITY_X = 21971;
    private static final int ID_PRIMARY_G_CHROMATICITY_Y = 21972;
    private static final int ID_PRIMARY_R_CHROMATICITY_X = 21969;
    private static final int ID_PRIMARY_R_CHROMATICITY_Y = 21970;
    private static final int ID_PROJECTION = 30320;
    private static final int ID_PROJECTION_POSE_PITCH = 30324;
    private static final int ID_PROJECTION_POSE_ROLL = 30325;
    private static final int ID_PROJECTION_POSE_YAW = 30323;
    private static final int ID_PROJECTION_PRIVATE = 30322;
    private static final int ID_PROJECTION_TYPE = 30321;
    private static final int ID_REFERENCE_BLOCK = 251;
    private static final int ID_SAMPLING_FREQUENCY = 181;
    private static final int ID_SEEK = 19899;
    private static final int ID_SEEK_HEAD = 290298740;
    private static final int ID_SEEK_ID = 21419;
    private static final int ID_SEEK_POSITION = 21420;
    private static final int ID_SEEK_PRE_ROLL = 22203;
    private static final int ID_SEGMENT = 408125543;
    private static final int ID_SEGMENT_INFO = 357149030;
    private static final int ID_SIMPLE_BLOCK = 163;
    private static final int ID_STEREO_MODE = 21432;
    private static final int ID_TIMECODE_SCALE = 2807729;
    private static final int ID_TIME_CODE = 231;
    private static final int ID_TRACKS = 374648427;
    private static final int ID_TRACK_ENTRY = 174;
    private static final int ID_TRACK_NUMBER = 215;
    private static final int ID_TRACK_TYPE = 131;
    private static final int ID_VIDEO = 224;
    private static final int ID_WHITE_POINT_CHROMATICITY_X = 21975;
    private static final int ID_WHITE_POINT_CHROMATICITY_Y = 21976;
    private static final int LACING_EBML = 3;
    private static final int LACING_FIXED_SIZE = 2;
    private static final int LACING_NONE = 0;
    private static final int LACING_XIPH = 1;
    private static final int OPUS_MAX_INPUT_SIZE = 5760;
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
    private static final String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000;
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
    private static final String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final String TAG = "MatroskaExtractor";
    private static final Map<String, Integer> TRACK_NAME_TO_ROTATION_DEGREES;
    private static final int TRACK_TYPE_AUDIO = 2;
    private static final int UNSET_ENTRY_ID = -1;
    private static final int VORBIS_MAX_INPUT_SIZE = 8192;
    private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
    private static final int WAVE_FORMAT_PCM = 1;
    private static final int WAVE_FORMAT_SIZE = 18;
    private final ParsableByteArray blockAdditionalData;
    private int blockAdditionalId;
    private long blockDurationUs;
    private int blockFlags;
    private boolean blockHasReferenceBlock;
    private int blockSampleCount;
    private int blockSampleIndex;
    private int[] blockSampleSizes;
    private int blockState;
    private long blockTimeUs;
    private int blockTrackNumber;
    private int blockTrackNumberLength;
    private long clusterTimecodeUs;
    private LongArray cueClusterPositions;
    private LongArray cueTimesUs;
    private long cuesContentPosition;
    private Track currentTrack;
    private long durationTimecode;
    private long durationUs;
    private final ParsableByteArray encryptionInitializationVector;
    private final ParsableByteArray encryptionSubsampleData;
    private ByteBuffer encryptionSubsampleDataBuffer;
    private ExtractorOutput extractorOutput;
    private boolean haveOutputSample;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private final EbmlReader reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleInitializationVectorRead;
    private int samplePartitionCount;
    private boolean samplePartitionCountRead;
    private byte sampleSignalByte;
    private boolean sampleSignalByteRead;
    private final ParsableByteArray sampleStrippedBytes;
    private final ParsableByteArray scratch;
    private int seekEntryId;
    private final ParsableByteArray seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private final boolean seekForCuesEnabled;
    private long seekPositionAfterBuildingCues;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition;
    private long segmentContentSize;
    private boolean sentSeekMap;
    private final ParsableByteArray subtitleSample;
    private long timecodeScale;
    private final SparseArray<Track> tracks;
    private final VarintReader varintReader;
    private final ParsableByteArray vorbisNumPageSamples;
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mkv.-$$Lambda$MatroskaExtractor$jNXW0tyYIOPE6N2jicocV6rRvBs
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return MatroskaExtractor.lambda$static$0();
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public /* synthetic */ Extractor[] createExtractors(Uri uri, Map<String, List<String>> map) {
            return createExtractors();
        }
    };
    private static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] SSA_DIALOGUE_FORMAT = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] SSA_PREFIX = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final UUID WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    protected int getElementType(int i) {
        switch (i) {
            case ID_TRACK_TYPE /* 131 */:
            case ID_FLAG_DEFAULT /* 136 */:
            case ID_BLOCK_DURATION /* 155 */:
            case ID_CHANNELS /* 159 */:
            case ID_PIXEL_WIDTH /* 176 */:
            case ID_CUE_TIME /* 179 */:
            case ID_PIXEL_HEIGHT /* 186 */:
            case ID_TRACK_NUMBER /* 215 */:
            case ID_TIME_CODE /* 231 */:
            case ID_BLOCK_ADD_ID /* 238 */:
            case ID_CUE_CLUSTER_POSITION /* 241 */:
            case ID_REFERENCE_BLOCK /* 251 */:
            case ID_BLOCK_ADD_ID_TYPE /* 16871 */:
            case ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
            case ID_DOC_TYPE_READ_VERSION /* 17029 */:
            case ID_EBML_READ_VERSION /* 17143 */:
            case ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
            case ID_CONTENT_ENCODING_ORDER /* 20529 */:
            case ID_CONTENT_ENCODING_SCOPE /* 20530 */:
            case ID_SEEK_POSITION /* 21420 */:
            case ID_STEREO_MODE /* 21432 */:
            case ID_DISPLAY_WIDTH /* 21680 */:
            case ID_DISPLAY_UNIT /* 21682 */:
            case ID_DISPLAY_HEIGHT /* 21690 */:
            case ID_FLAG_FORCED /* 21930 */:
            case ID_COLOUR_RANGE /* 21945 */:
            case ID_COLOUR_TRANSFER /* 21946 */:
            case ID_COLOUR_PRIMARIES /* 21947 */:
            case ID_MAX_CLL /* 21948 */:
            case ID_MAX_FALL /* 21949 */:
            case ID_MAX_BLOCK_ADDITION_ID /* 21998 */:
            case ID_CODEC_DELAY /* 22186 */:
            case ID_SEEK_PRE_ROLL /* 22203 */:
            case ID_AUDIO_BIT_DEPTH /* 25188 */:
            case ID_PROJECTION_TYPE /* 30321 */:
            case ID_DEFAULT_DURATION /* 2352003 */:
            case ID_TIMECODE_SCALE /* 2807729 */:
                return 2;
            case 134:
            case ID_DOC_TYPE /* 17026 */:
            case ID_NAME /* 21358 */:
            case ID_LANGUAGE /* 2274716 */:
                return 3;
            case ID_BLOCK_GROUP /* 160 */:
            case ID_BLOCK_MORE /* 166 */:
            case ID_TRACK_ENTRY /* 174 */:
            case ID_CUE_TRACK_POSITIONS /* 183 */:
            case ID_CUE_POINT /* 187 */:
            case 224:
            case ID_AUDIO /* 225 */:
            case ID_BLOCK_ADDITION_MAPPING /* 16868 */:
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS /* 18407 */:
            case ID_SEEK /* 19899 */:
            case ID_CONTENT_COMPRESSION /* 20532 */:
            case ID_CONTENT_ENCRYPTION /* 20533 */:
            case ID_COLOUR /* 21936 */:
            case ID_MASTERING_METADATA /* 21968 */:
            case ID_CONTENT_ENCODING /* 25152 */:
            case ID_CONTENT_ENCODINGS /* 28032 */:
            case ID_BLOCK_ADDITIONS /* 30113 */:
            case ID_PROJECTION /* 30320 */:
            case ID_SEEK_HEAD /* 290298740 */:
            case 357149030:
            case ID_TRACKS /* 374648427 */:
            case ID_SEGMENT /* 408125543 */:
            case ID_EBML /* 440786851 */:
            case ID_CUES /* 475249515 */:
            case ID_CLUSTER /* 524531317 */:
                return 1;
            case ID_BLOCK /* 161 */:
            case ID_SIMPLE_BLOCK /* 163 */:
            case ID_BLOCK_ADDITIONAL /* 165 */:
            case ID_BLOCK_ADD_ID_EXTRA_DATA /* 16877 */:
            case ID_CONTENT_COMPRESSION_SETTINGS /* 16981 */:
            case ID_CONTENT_ENCRYPTION_KEY_ID /* 18402 */:
            case ID_SEEK_ID /* 21419 */:
            case ID_CODEC_PRIVATE /* 25506 */:
            case ID_PROJECTION_PRIVATE /* 30322 */:
                return 4;
            case ID_SAMPLING_FREQUENCY /* 181 */:
            case ID_DURATION /* 17545 */:
            case ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
            case ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
            case ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
            case ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
            case ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
            case ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
            case ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
            case ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
            case ID_LUMNINANCE_MAX /* 21977 */:
            case ID_LUMNINANCE_MIN /* 21978 */:
            case ID_PROJECTION_POSE_YAW /* 30323 */:
            case ID_PROJECTION_POSE_PITCH /* 30324 */:
            case ID_PROJECTION_POSE_ROLL /* 30325 */:
                return 5;
            default:
                return 0;
        }
    }

    protected boolean isLevel1Element(int i) {
        return i == 357149030 || i == ID_CLUSTER || i == ID_CUES || i == ID_TRACKS;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final void release() {
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        TRACK_NAME_TO_ROTATION_DEGREES = Collections.unmodifiableMap(map);
    }

    static /* synthetic */ Extractor[] lambda$static$0() {
        return new Extractor[]{new MatroskaExtractor()};
    }

    public MatroskaExtractor() {
        this(0);
    }

    public MatroskaExtractor(int i) {
        this(new DefaultEbmlReader(), i);
    }

    MatroskaExtractor(EbmlReader ebmlReader, int i) {
        this.segmentContentPosition = -1L;
        this.timecodeScale = C.TIME_UNSET;
        this.durationTimecode = C.TIME_UNSET;
        this.durationUs = C.TIME_UNSET;
        this.cuesContentPosition = -1L;
        this.seekPositionAfterBuildingCues = -1L;
        this.clusterTimecodeUs = C.TIME_UNSET;
        this.reader = ebmlReader;
        ebmlReader.init(new InnerEbmlProcessor());
        this.seekForCuesEnabled = (i & 1) == 0;
        this.varintReader = new VarintReader();
        this.tracks = new SparseArray<>();
        this.scratch = new ParsableByteArray(4);
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.seekEntryIdBytes = new ParsableByteArray(4);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleStrippedBytes = new ParsableByteArray();
        this.subtitleSample = new ParsableByteArray();
        this.encryptionInitializationVector = new ParsableByteArray(8);
        this.encryptionSubsampleData = new ParsableByteArray();
        this.blockAdditionalData = new ParsableByteArray();
        this.blockSampleSizes = new int[1];
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) throws IOException {
        return new Sniffer().sniff(extractorInput);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.clusterTimecodeUs = C.TIME_UNSET;
        this.blockState = 0;
        this.reader.reset();
        this.varintReader.reset();
        resetWriteSampleData();
        for (int i = 0; i < this.tracks.size(); i++) {
            this.tracks.valueAt(i).reset();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        this.haveOutputSample = false;
        boolean z = true;
        while (z && !this.haveOutputSample) {
            z = this.reader.read(extractorInput);
            if (z && maybeSeekForCues(positionHolder, extractorInput.getPosition())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.tracks.size(); i++) {
            Track trackValueAt = this.tracks.valueAt(i);
            trackValueAt.assertOutputInitialized();
            trackValueAt.outputPendingSampleMetadata();
        }
        return -1;
    }

    protected void startMasterElement(int i, long j, long j2) throws ParserException {
        assertInitialized();
        if (i == ID_BLOCK_GROUP) {
            this.blockHasReferenceBlock = false;
            return;
        }
        if (i == ID_TRACK_ENTRY) {
            this.currentTrack = new Track();
            return;
        }
        if (i == ID_CUE_POINT) {
            this.seenClusterPositionForCurrentCuePoint = false;
            return;
        }
        if (i == ID_SEEK) {
            this.seekEntryId = -1;
            this.seekEntryPosition = -1L;
            return;
        }
        if (i == ID_CONTENT_ENCRYPTION) {
            getCurrentTrack(i).hasContentEncryption = true;
            return;
        }
        if (i == ID_MASTERING_METADATA) {
            getCurrentTrack(i).hasColorInfo = true;
            return;
        }
        if (i == ID_SEGMENT) {
            long j3 = this.segmentContentPosition;
            if (j3 != -1 && j3 != j) {
                throw new ParserException("Multiple Segment elements not supported");
            }
            this.segmentContentPosition = j;
            this.segmentContentSize = j2;
            return;
        }
        if (i == ID_CUES) {
            this.cueTimesUs = new LongArray();
            this.cueClusterPositions = new LongArray();
        } else if (i == ID_CLUSTER && !this.sentSeekMap) {
            if (this.seekForCuesEnabled && this.cuesContentPosition != -1) {
                this.seekForCues = true;
            } else {
                this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs));
                this.sentSeekMap = true;
            }
        }
    }

    protected void endMasterElement(int i) throws ParserException {
        assertInitialized();
        if (i == ID_BLOCK_GROUP) {
            if (this.blockState != 2) {
                return;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.blockSampleCount; i3++) {
                i2 += this.blockSampleSizes[i3];
            }
            Track track = this.tracks.get(this.blockTrackNumber);
            track.assertOutputInitialized();
            for (int i4 = 0; i4 < this.blockSampleCount; i4++) {
                long j = ((long) ((track.defaultSampleDurationNs * i4) / 1000)) + this.blockTimeUs;
                int i5 = this.blockFlags;
                if (i4 == 0 && !this.blockHasReferenceBlock) {
                    i5 |= 1;
                }
                int i6 = this.blockSampleSizes[i4];
                i2 -= i6;
                commitSampleToOutput(track, j, i5, i6, i2);
            }
            this.blockState = 0;
            return;
        }
        if (i == ID_TRACK_ENTRY) {
            Track track2 = (Track) Assertions.checkStateNotNull(this.currentTrack);
            if (track2.codecId == null) {
                throw new ParserException("CodecId is missing in TrackEntry element");
            }
            if (isCodecSupported(track2.codecId)) {
                track2.initializeOutput(this.extractorOutput, track2.number);
                this.tracks.put(track2.number, track2);
            }
            this.currentTrack = null;
            return;
        }
        if (i == ID_SEEK) {
            int i7 = this.seekEntryId;
            if (i7 != -1) {
                long j2 = this.seekEntryPosition;
                if (j2 != -1) {
                    if (i7 == ID_CUES) {
                        this.cuesContentPosition = j2;
                        return;
                    }
                    return;
                }
            }
            throw new ParserException("Mandatory element SeekID or SeekPosition not found");
        }
        if (i == ID_CONTENT_ENCODING) {
            assertInTrackEntry(i);
            if (this.currentTrack.hasContentEncryption) {
                if (this.currentTrack.cryptoData == null) {
                    throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                }
                this.currentTrack.drmInitData = new DrmInitData(new DrmInitData.SchemeData(C.UUID_NIL, MimeTypes.VIDEO_WEBM, this.currentTrack.cryptoData.encryptionKey));
                return;
            }
            return;
        }
        if (i == ID_CONTENT_ENCODINGS) {
            assertInTrackEntry(i);
            if (this.currentTrack.hasContentEncryption && this.currentTrack.sampleStrippedBytes != null) {
                throw new ParserException("Combining encryption and compression is not supported");
            }
            return;
        }
        if (i == 357149030) {
            if (this.timecodeScale == C.TIME_UNSET) {
                this.timecodeScale = 1000000L;
            }
            long j3 = this.durationTimecode;
            if (j3 != C.TIME_UNSET) {
                this.durationUs = scaleTimecodeToUs(j3);
                return;
            }
            return;
        }
        if (i != ID_TRACKS) {
            if (i != ID_CUES) {
                return;
            }
            if (!this.sentSeekMap) {
                this.extractorOutput.seekMap(buildSeekMap(this.cueTimesUs, this.cueClusterPositions));
                this.sentSeekMap = true;
            }
            this.cueTimesUs = null;
            this.cueClusterPositions = null;
        } else {
            if (this.tracks.size() == 0) {
                throw new ParserException("No valid tracks were found");
            }
            this.extractorOutput.endTracks();
        }
    }

    protected void integerElement(int i, long j) throws ParserException {
        if (i == ID_CONTENT_ENCODING_ORDER) {
            if (j == 0) {
                return;
            }
            throw new ParserException("ContentEncodingOrder " + j + " not supported");
        }
        if (i == ID_CONTENT_ENCODING_SCOPE) {
            if (j == 1) {
                return;
            }
            throw new ParserException("ContentEncodingScope " + j + " not supported");
        }
        switch (i) {
            case ID_TRACK_TYPE /* 131 */:
                getCurrentTrack(i).type = (int) j;
                return;
            case ID_FLAG_DEFAULT /* 136 */:
                getCurrentTrack(i).flagDefault = j == 1;
                return;
            case ID_BLOCK_DURATION /* 155 */:
                this.blockDurationUs = scaleTimecodeToUs(j);
                return;
            case ID_CHANNELS /* 159 */:
                getCurrentTrack(i).channelCount = (int) j;
                return;
            case ID_PIXEL_WIDTH /* 176 */:
                getCurrentTrack(i).width = (int) j;
                return;
            case ID_CUE_TIME /* 179 */:
                assertInCues(i);
                this.cueTimesUs.add(scaleTimecodeToUs(j));
                return;
            case ID_PIXEL_HEIGHT /* 186 */:
                getCurrentTrack(i).height = (int) j;
                return;
            case ID_TRACK_NUMBER /* 215 */:
                getCurrentTrack(i).number = (int) j;
                return;
            case ID_TIME_CODE /* 231 */:
                this.clusterTimecodeUs = scaleTimecodeToUs(j);
                return;
            case ID_BLOCK_ADD_ID /* 238 */:
                this.blockAdditionalId = (int) j;
                return;
            case ID_CUE_CLUSTER_POSITION /* 241 */:
                if (this.seenClusterPositionForCurrentCuePoint) {
                    return;
                }
                assertInCues(i);
                this.cueClusterPositions.add(j);
                this.seenClusterPositionForCurrentCuePoint = true;
                return;
            case ID_REFERENCE_BLOCK /* 251 */:
                this.blockHasReferenceBlock = true;
                return;
            case ID_BLOCK_ADD_ID_TYPE /* 16871 */:
                getCurrentTrack(i).blockAddIdType = (int) j;
                return;
            case ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
                if (j == 3) {
                    return;
                }
                throw new ParserException("ContentCompAlgo " + j + " not supported");
            case ID_DOC_TYPE_READ_VERSION /* 17029 */:
                if (j < 1 || j > 2) {
                    throw new ParserException("DocTypeReadVersion " + j + " not supported");
                }
                return;
            case ID_EBML_READ_VERSION /* 17143 */:
                if (j == 1) {
                    return;
                }
                throw new ParserException("EBMLReadVersion " + j + " not supported");
            case ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
                if (j == 5) {
                    return;
                }
                throw new ParserException("ContentEncAlgo " + j + " not supported");
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
                if (j == 1) {
                    return;
                }
                throw new ParserException("AESSettingsCipherMode " + j + " not supported");
            case ID_SEEK_POSITION /* 21420 */:
                this.seekEntryPosition = j + this.segmentContentPosition;
                return;
            case ID_STEREO_MODE /* 21432 */:
                int i2 = (int) j;
                assertInTrackEntry(i);
                if (i2 == 0) {
                    this.currentTrack.stereoMode = 0;
                    return;
                }
                if (i2 == 1) {
                    this.currentTrack.stereoMode = 2;
                    return;
                } else if (i2 == 3) {
                    this.currentTrack.stereoMode = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    this.currentTrack.stereoMode = 3;
                    return;
                }
            case ID_DISPLAY_WIDTH /* 21680 */:
                getCurrentTrack(i).displayWidth = (int) j;
                return;
            case ID_DISPLAY_UNIT /* 21682 */:
                getCurrentTrack(i).displayUnit = (int) j;
                return;
            case ID_DISPLAY_HEIGHT /* 21690 */:
                getCurrentTrack(i).displayHeight = (int) j;
                return;
            case ID_FLAG_FORCED /* 21930 */:
                getCurrentTrack(i).flagForced = j == 1;
                return;
            case ID_MAX_BLOCK_ADDITION_ID /* 21998 */:
                getCurrentTrack(i).maxBlockAdditionId = (int) j;
                return;
            case ID_CODEC_DELAY /* 22186 */:
                getCurrentTrack(i).codecDelayNs = j;
                return;
            case ID_SEEK_PRE_ROLL /* 22203 */:
                getCurrentTrack(i).seekPreRollNs = j;
                return;
            case ID_AUDIO_BIT_DEPTH /* 25188 */:
                getCurrentTrack(i).audioBitDepth = (int) j;
                return;
            case ID_PROJECTION_TYPE /* 30321 */:
                assertInTrackEntry(i);
                int i3 = (int) j;
                if (i3 == 0) {
                    this.currentTrack.projectionType = 0;
                    return;
                }
                if (i3 == 1) {
                    this.currentTrack.projectionType = 1;
                    return;
                } else if (i3 == 2) {
                    this.currentTrack.projectionType = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.currentTrack.projectionType = 3;
                    return;
                }
            case ID_DEFAULT_DURATION /* 2352003 */:
                getCurrentTrack(i).defaultSampleDurationNs = (int) j;
                return;
            case ID_TIMECODE_SCALE /* 2807729 */:
                this.timecodeScale = j;
                return;
            default:
                switch (i) {
                    case ID_COLOUR_RANGE /* 21945 */:
                        assertInTrackEntry(i);
                        int i4 = (int) j;
                        if (i4 == 1) {
                            this.currentTrack.colorRange = 2;
                            return;
                        } else {
                            if (i4 != 2) {
                                return;
                            }
                            this.currentTrack.colorRange = 1;
                            return;
                        }
                    case ID_COLOUR_TRANSFER /* 21946 */:
                        assertInTrackEntry(i);
                        int i5 = (int) j;
                        if (i5 != 1) {
                            if (i5 == 16) {
                                this.currentTrack.colorTransfer = 6;
                                return;
                            } else if (i5 == 18) {
                                this.currentTrack.colorTransfer = 7;
                                return;
                            } else if (i5 != 6 && i5 != 7) {
                                return;
                            }
                        }
                        this.currentTrack.colorTransfer = 3;
                        return;
                    case ID_COLOUR_PRIMARIES /* 21947 */:
                        assertInTrackEntry(i);
                        this.currentTrack.hasColorInfo = true;
                        int i6 = (int) j;
                        if (i6 == 1) {
                            this.currentTrack.colorSpace = 1;
                            return;
                        }
                        if (i6 == 9) {
                            this.currentTrack.colorSpace = 6;
                            return;
                        } else {
                            if (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) {
                                this.currentTrack.colorSpace = 2;
                                return;
                            }
                            return;
                        }
                    case ID_MAX_CLL /* 21948 */:
                        getCurrentTrack(i).maxContentLuminance = (int) j;
                        return;
                    case ID_MAX_FALL /* 21949 */:
                        getCurrentTrack(i).maxFrameAverageLuminance = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    protected void floatElement(int i, double d) throws ParserException {
        if (i == ID_SAMPLING_FREQUENCY) {
            getCurrentTrack(i).sampleRate = (int) d;
        }
        if (i == ID_DURATION) {
            this.durationTimecode = (long) d;
            return;
        }
        switch (i) {
            case ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
                getCurrentTrack(i).primaryRChromaticityX = (float) d;
                break;
            case ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
                getCurrentTrack(i).primaryRChromaticityY = (float) d;
                break;
            case ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
                getCurrentTrack(i).primaryGChromaticityX = (float) d;
                break;
            case ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
                getCurrentTrack(i).primaryGChromaticityY = (float) d;
                break;
            case ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
                getCurrentTrack(i).primaryBChromaticityX = (float) d;
                break;
            case ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
                getCurrentTrack(i).primaryBChromaticityY = (float) d;
                break;
            case ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
                getCurrentTrack(i).whitePointChromaticityX = (float) d;
                break;
            case ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
                getCurrentTrack(i).whitePointChromaticityY = (float) d;
                break;
            case ID_LUMNINANCE_MAX /* 21977 */:
                getCurrentTrack(i).maxMasteringLuminance = (float) d;
                break;
            case ID_LUMNINANCE_MIN /* 21978 */:
                getCurrentTrack(i).minMasteringLuminance = (float) d;
                break;
            default:
                switch (i) {
                    case ID_PROJECTION_POSE_YAW /* 30323 */:
                        getCurrentTrack(i).projectionPoseYaw = (float) d;
                        break;
                    case ID_PROJECTION_POSE_PITCH /* 30324 */:
                        getCurrentTrack(i).projectionPosePitch = (float) d;
                        break;
                    case ID_PROJECTION_POSE_ROLL /* 30325 */:
                        getCurrentTrack(i).projectionPoseRoll = (float) d;
                        break;
                }
                break;
        }
    }

    protected void stringElement(int i, String str) throws ParserException {
        if (i == 134) {
            getCurrentTrack(i).codecId = str;
            return;
        }
        if (i != ID_DOC_TYPE) {
            if (i == ID_NAME) {
                getCurrentTrack(i).name = str;
                return;
            } else {
                if (i != ID_LANGUAGE) {
                    return;
                }
                getCurrentTrack(i).language = str;
                return;
            }
        }
        if (DOC_TYPE_WEBM.equals(str) || DOC_TYPE_MATROSKA.equals(str)) {
            return;
        }
        throw new ParserException("DocType " + str + " not supported");
    }

    protected void binaryElement(int i, int i2, ExtractorInput extractorInput) throws IOException {
        int i3;
        int i4;
        int[] iArr;
        int i5 = 4;
        int i6 = 0;
        int i7 = 1;
        if (i != ID_BLOCK && i != ID_SIMPLE_BLOCK) {
            if (i == ID_BLOCK_ADDITIONAL) {
                if (this.blockState != 2) {
                    return;
                }
                handleBlockAdditionalData(this.tracks.get(this.blockTrackNumber), this.blockAdditionalId, extractorInput, i2);
                return;
            }
            if (i == ID_BLOCK_ADD_ID_EXTRA_DATA) {
                handleBlockAddIDExtraData(getCurrentTrack(i), extractorInput, i2);
                return;
            }
            if (i == ID_CONTENT_COMPRESSION_SETTINGS) {
                assertInTrackEntry(i);
                this.currentTrack.sampleStrippedBytes = new byte[i2];
                extractorInput.readFully(this.currentTrack.sampleStrippedBytes, 0, i2);
                return;
            }
            if (i == ID_CONTENT_ENCRYPTION_KEY_ID) {
                byte[] bArr = new byte[i2];
                extractorInput.readFully(bArr, 0, i2);
                getCurrentTrack(i).cryptoData = new TrackOutput.CryptoData(1, bArr, 0, 0);
                return;
            }
            if (i == ID_SEEK_ID) {
                Arrays.fill(this.seekEntryIdBytes.getData(), (byte) 0);
                extractorInput.readFully(this.seekEntryIdBytes.getData(), 4 - i2, i2);
                this.seekEntryIdBytes.setPosition(0);
                this.seekEntryId = (int) this.seekEntryIdBytes.readUnsignedInt();
                return;
            }
            if (i == ID_CODEC_PRIVATE) {
                assertInTrackEntry(i);
                this.currentTrack.codecPrivate = new byte[i2];
                extractorInput.readFully(this.currentTrack.codecPrivate, 0, i2);
                return;
            } else if (i == ID_PROJECTION_PRIVATE) {
                assertInTrackEntry(i);
                this.currentTrack.projectionData = new byte[i2];
                extractorInput.readFully(this.currentTrack.projectionData, 0, i2);
                return;
            } else {
                throw new ParserException("Unexpected id: " + i);
            }
        }
        int i8 = 8;
        if (this.blockState == 0) {
            this.blockTrackNumber = (int) this.varintReader.readUnsignedVarint(extractorInput, false, true, 8);
            this.blockTrackNumberLength = this.varintReader.getLastLength();
            this.blockDurationUs = C.TIME_UNSET;
            this.blockState = 1;
            this.scratch.reset(0);
        }
        Track track = this.tracks.get(this.blockTrackNumber);
        if (track == null) {
            extractorInput.skipFully(i2 - this.blockTrackNumberLength);
            this.blockState = 0;
            return;
        }
        track.assertOutputInitialized();
        if (this.blockState == 1) {
            readScratch(extractorInput, 3);
            int i9 = (this.scratch.getData()[2] & 6) >> 1;
            if (i9 == 0) {
                this.blockSampleCount = 1;
                int[] iArrEnsureArrayCapacity = ensureArrayCapacity(this.blockSampleSizes, 1);
                this.blockSampleSizes = iArrEnsureArrayCapacity;
                iArrEnsureArrayCapacity[0] = (i2 - this.blockTrackNumberLength) - 3;
            } else {
                readScratch(extractorInput, 4);
                int i10 = (this.scratch.getData()[3] & 255) + 1;
                this.blockSampleCount = i10;
                int[] iArrEnsureArrayCapacity2 = ensureArrayCapacity(this.blockSampleSizes, i10);
                this.blockSampleSizes = iArrEnsureArrayCapacity2;
                if (i9 == 2) {
                    int i11 = (i2 - this.blockTrackNumberLength) - 4;
                    int i12 = this.blockSampleCount;
                    Arrays.fill(iArrEnsureArrayCapacity2, 0, i12, i11 / i12);
                } else if (i9 == 1) {
                    int i13 = 0;
                    int i14 = 0;
                    while (true) {
                        i3 = this.blockSampleCount;
                        if (i13 >= i3 - 1) {
                            break;
                        }
                        this.blockSampleSizes[i13] = 0;
                        do {
                            i5++;
                            readScratch(extractorInput, i5);
                            i4 = this.scratch.getData()[i5 - 1] & 255;
                            iArr = this.blockSampleSizes;
                            iArr[i13] = iArr[i13] + i4;
                        } while (i4 == 255);
                        i14 += iArr[i13];
                        i13++;
                    }
                    this.blockSampleSizes[i3 - 1] = ((i2 - this.blockTrackNumberLength) - i5) - i14;
                } else {
                    if (i9 != 3) {
                        throw new ParserException("Unexpected lacing value: " + i9);
                    }
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        int i17 = this.blockSampleCount;
                        if (i15 < i17 - 1) {
                            this.blockSampleSizes[i15] = i6;
                            i5++;
                            readScratch(extractorInput, i5);
                            int i18 = i5 - 1;
                            if (this.scratch.getData()[i18] == 0) {
                                throw new ParserException("No valid varint length mask found");
                            }
                            long j = 0;
                            int i19 = 0;
                            while (i19 < i8) {
                                int i20 = i7 << (7 - i19);
                                if ((this.scratch.getData()[i18] & i20) != 0) {
                                    i5 += i19;
                                    readScratch(extractorInput, i5);
                                    int i21 = i18 + 1;
                                    j = this.scratch.getData()[i18] & 255 & (i20 ^ (-1));
                                    while (i21 < i5) {
                                        long j2 = ((long) (this.scratch.getData()[i21] & 255)) | (j << i8);
                                        i21++;
                                        j = j2;
                                        i8 = 8;
                                    }
                                    if (i15 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i19 * 7) + 6)) - 1;
                                    break;
                                }
                                i19++;
                                i8 = 8;
                                i7 = 1;
                            }
                            long j3 = j;
                            if (j3 < -2147483648L || j3 > 2147483647L) {
                                throw new ParserException("EBML lacing sample size out of range.");
                            }
                            int i22 = (int) j3;
                            int[] iArr2 = this.blockSampleSizes;
                            if (i15 != 0) {
                                i22 += iArr2[i15 - 1];
                            }
                            iArr2[i15] = i22;
                            i16 += this.blockSampleSizes[i15];
                            i15++;
                            i8 = 8;
                            i6 = 0;
                            i7 = 1;
                        } else {
                            this.blockSampleSizes[i17 - 1] = ((i2 - this.blockTrackNumberLength) - i5) - i16;
                            break;
                        }
                    }
                }
            }
            this.blockTimeUs = this.clusterTimecodeUs + scaleTimecodeToUs((this.scratch.getData()[0] << 8) | (this.scratch.getData()[1] & 255));
            this.blockFlags = (track.type == 2 || (i == ID_SIMPLE_BLOCK && (this.scratch.getData()[2] & 128) == 128)) ? 1 : 0;
            this.blockState = 2;
            this.blockSampleIndex = 0;
        }
        if (i == ID_SIMPLE_BLOCK) {
            while (true) {
                int i23 = this.blockSampleIndex;
                if (i23 < this.blockSampleCount) {
                    commitSampleToOutput(track, ((long) ((this.blockSampleIndex * track.defaultSampleDurationNs) / 1000)) + this.blockTimeUs, this.blockFlags, writeSampleData(extractorInput, track, this.blockSampleSizes[i23]), 0);
                    this.blockSampleIndex++;
                } else {
                    this.blockState = 0;
                    return;
                }
            }
        } else {
            while (true) {
                int i24 = this.blockSampleIndex;
                if (i24 >= this.blockSampleCount) {
                    return;
                }
                int[] iArr3 = this.blockSampleSizes;
                iArr3[i24] = writeSampleData(extractorInput, track, iArr3[i24]);
                this.blockSampleIndex++;
            }
        }
    }

    protected void handleBlockAddIDExtraData(Track track, ExtractorInput extractorInput, int i) throws IOException {
        if (track.blockAddIdType == 1685485123 || track.blockAddIdType == 1685480259) {
            track.dolbyVisionConfigBytes = new byte[i];
            extractorInput.readFully(track.dolbyVisionConfigBytes, 0, i);
        } else {
            extractorInput.skipFully(i);
        }
    }

    protected void handleBlockAdditionalData(Track track, int i, ExtractorInput extractorInput, int i2) throws IOException {
        if (i == 4 && CODEC_ID_VP9.equals(track.codecId)) {
            this.blockAdditionalData.reset(i2);
            extractorInput.readFully(this.blockAdditionalData.getData(), 0, i2);
        } else {
            extractorInput.skipFully(i2);
        }
    }

    @EnsuresNonNull({"currentTrack"})
    private void assertInTrackEntry(int i) throws ParserException {
        if (this.currentTrack != null) {
            return;
        }
        throw new ParserException("Element " + i + " must be in a TrackEntry");
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    private void assertInCues(int i) throws ParserException {
        if (this.cueTimesUs == null || this.cueClusterPositions == null) {
            throw new ParserException("Element " + i + " must be in a Cues");
        }
    }

    private Track getCurrentTrack(int i) throws ParserException {
        assertInTrackEntry(i);
        return this.currentTrack;
    }

    @RequiresNonNull({"#1.output"})
    private void commitSampleToOutput(Track track, long j, int i, int i2, int i3) {
        if (track.trueHdSampleRechunker != null) {
            track.trueHdSampleRechunker.sampleMetadata(track, j, i, i2, i3);
        } else {
            if (CODEC_ID_SUBRIP.equals(track.codecId) || CODEC_ID_ASS.equals(track.codecId)) {
                if (this.blockSampleCount > 1) {
                    Log.w(TAG, "Skipping subtitle sample in laced block.");
                } else if (this.blockDurationUs == C.TIME_UNSET) {
                    Log.w(TAG, "Skipping subtitle sample with no duration.");
                } else {
                    setSubtitleEndTime(track.codecId, this.blockDurationUs, this.subtitleSample.getData());
                    for (int position = this.subtitleSample.getPosition(); position < this.subtitleSample.limit(); position++) {
                        if (this.subtitleSample.getData()[position] == 0) {
                            this.subtitleSample.setLimit(position);
                            break;
                        }
                    }
                    TrackOutput trackOutput = track.output;
                    ParsableByteArray parsableByteArray = this.subtitleSample;
                    trackOutput.sampleData(parsableByteArray, parsableByteArray.limit());
                    i2 += this.subtitleSample.limit();
                }
            }
            if ((268435456 & i) != 0) {
                if (this.blockSampleCount > 1) {
                    i &= -268435457;
                } else {
                    int iLimit = this.blockAdditionalData.limit();
                    track.output.sampleData(this.blockAdditionalData, iLimit, 2);
                    i2 += iLimit;
                }
            }
            track.output.sampleMetadata(j, i, i2, i3, track.cryptoData);
        }
        this.haveOutputSample = true;
    }

    private void readScratch(ExtractorInput extractorInput, int i) throws IOException {
        if (this.scratch.limit() >= i) {
            return;
        }
        if (this.scratch.capacity() < i) {
            ParsableByteArray parsableByteArray = this.scratch;
            parsableByteArray.ensureCapacity(Math.max(parsableByteArray.capacity() * 2, i));
        }
        extractorInput.readFully(this.scratch.getData(), this.scratch.limit(), i - this.scratch.limit());
        this.scratch.setLimit(i);
    }

    @RequiresNonNull({"#2.output"})
    private int writeSampleData(ExtractorInput extractorInput, Track track, int i) throws IOException {
        int i2;
        if (CODEC_ID_SUBRIP.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SUBRIP_PREFIX, i);
            return finishWriteSampleData();
        }
        if (CODEC_ID_ASS.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SSA_PREFIX, i);
            return finishWriteSampleData();
        }
        TrackOutput trackOutput = track.output;
        if (!this.sampleEncodingHandled) {
            if (track.hasContentEncryption) {
                this.blockFlags &= -1073741825;
                if (!this.sampleSignalByteRead) {
                    extractorInput.readFully(this.scratch.getData(), 0, 1);
                    this.sampleBytesRead++;
                    if ((this.scratch.getData()[0] & 128) == 128) {
                        throw new ParserException("Extension bit is set in signal byte");
                    }
                    this.sampleSignalByte = this.scratch.getData()[0];
                    this.sampleSignalByteRead = true;
                }
                if ((this.sampleSignalByte & 1) == 1) {
                    boolean z = (this.sampleSignalByte & 2) == 2;
                    this.blockFlags |= 1073741824;
                    if (!this.sampleInitializationVectorRead) {
                        extractorInput.readFully(this.encryptionInitializationVector.getData(), 0, 8);
                        this.sampleBytesRead += 8;
                        this.sampleInitializationVectorRead = true;
                        this.scratch.getData()[0] = (byte) ((z ? 128 : 0) | 8);
                        this.scratch.setPosition(0);
                        trackOutput.sampleData(this.scratch, 1, 1);
                        this.sampleBytesWritten++;
                        this.encryptionInitializationVector.setPosition(0);
                        trackOutput.sampleData(this.encryptionInitializationVector, 8, 1);
                        this.sampleBytesWritten += 8;
                    }
                    if (z) {
                        if (!this.samplePartitionCountRead) {
                            extractorInput.readFully(this.scratch.getData(), 0, 1);
                            this.sampleBytesRead++;
                            this.scratch.setPosition(0);
                            this.samplePartitionCount = this.scratch.readUnsignedByte();
                            this.samplePartitionCountRead = true;
                        }
                        int i3 = this.samplePartitionCount * 4;
                        this.scratch.reset(i3);
                        extractorInput.readFully(this.scratch.getData(), 0, i3);
                        this.sampleBytesRead += i3;
                        short s = (short) ((this.samplePartitionCount / 2) + 1);
                        int i4 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                        if (byteBuffer == null || byteBuffer.capacity() < i4) {
                            this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i4);
                        }
                        this.encryptionSubsampleDataBuffer.position(0);
                        this.encryptionSubsampleDataBuffer.putShort(s);
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            i2 = this.samplePartitionCount;
                            if (i5 >= i2) {
                                break;
                            }
                            int unsignedIntToInt = this.scratch.readUnsignedIntToInt();
                            if (i5 % 2 == 0) {
                                this.encryptionSubsampleDataBuffer.putShort((short) (unsignedIntToInt - i6));
                            } else {
                                this.encryptionSubsampleDataBuffer.putInt(unsignedIntToInt - i6);
                            }
                            i5++;
                            i6 = unsignedIntToInt;
                        }
                        int i7 = (i - this.sampleBytesRead) - i6;
                        if (i2 % 2 == 1) {
                            this.encryptionSubsampleDataBuffer.putInt(i7);
                        } else {
                            this.encryptionSubsampleDataBuffer.putShort((short) i7);
                            this.encryptionSubsampleDataBuffer.putInt(0);
                        }
                        this.encryptionSubsampleData.reset(this.encryptionSubsampleDataBuffer.array(), i4);
                        trackOutput.sampleData(this.encryptionSubsampleData, i4, 1);
                        this.sampleBytesWritten += i4;
                    }
                }
            } else if (track.sampleStrippedBytes != null) {
                this.sampleStrippedBytes.reset(track.sampleStrippedBytes, track.sampleStrippedBytes.length);
            }
            if (track.maxBlockAdditionId > 0) {
                this.blockFlags |= 268435456;
                this.blockAdditionalData.reset(0);
                this.scratch.reset(4);
                this.scratch.getData()[0] = (byte) ((i >> 24) & 255);
                this.scratch.getData()[1] = (byte) ((i >> 16) & 255);
                this.scratch.getData()[2] = (byte) ((i >> 8) & 255);
                this.scratch.getData()[3] = (byte) (i & 255);
                trackOutput.sampleData(this.scratch, 4, 2);
                this.sampleBytesWritten += 4;
            }
            this.sampleEncodingHandled = true;
        }
        int iLimit = i + this.sampleStrippedBytes.limit();
        if (CODEC_ID_H264.equals(track.codecId) || CODEC_ID_H265.equals(track.codecId)) {
            byte[] data = this.nalLength.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i8 = track.nalUnitLengthFieldLength;
            int i9 = 4 - track.nalUnitLengthFieldLength;
            while (this.sampleBytesRead < iLimit) {
                int i10 = this.sampleCurrentNalBytesRemaining;
                if (i10 == 0) {
                    writeToTarget(extractorInput, data, i9, i8);
                    this.sampleBytesRead += i8;
                    this.nalLength.setPosition(0);
                    this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                    this.nalStartCode.setPosition(0);
                    trackOutput.sampleData(this.nalStartCode, 4);
                    this.sampleBytesWritten += 4;
                } else {
                    int iWriteToOutput = writeToOutput(extractorInput, trackOutput, i10);
                    this.sampleBytesRead += iWriteToOutput;
                    this.sampleBytesWritten += iWriteToOutput;
                    this.sampleCurrentNalBytesRemaining -= iWriteToOutput;
                }
            }
        } else {
            if (track.trueHdSampleRechunker != null) {
                Assertions.checkState(this.sampleStrippedBytes.limit() == 0);
                track.trueHdSampleRechunker.startSample(extractorInput);
            }
            while (true) {
                int i11 = this.sampleBytesRead;
                if (i11 >= iLimit) {
                    break;
                }
                int iWriteToOutput2 = writeToOutput(extractorInput, trackOutput, iLimit - i11);
                this.sampleBytesRead += iWriteToOutput2;
                this.sampleBytesWritten += iWriteToOutput2;
            }
        }
        if (CODEC_ID_VORBIS.equals(track.codecId)) {
            this.vorbisNumPageSamples.setPosition(0);
            trackOutput.sampleData(this.vorbisNumPageSamples, 4);
            this.sampleBytesWritten += 4;
        }
        return finishWriteSampleData();
    }

    private int finishWriteSampleData() {
        int i = this.sampleBytesWritten;
        resetWriteSampleData();
        return i;
    }

    private void resetWriteSampleData() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = 0;
        this.sampleSignalByte = (byte) 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset(0);
    }

    private void writeSubtitleSampleData(ExtractorInput extractorInput, byte[] bArr, int i) throws IOException {
        int length = bArr.length + i;
        if (this.subtitleSample.capacity() < length) {
            this.subtitleSample.reset(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, this.subtitleSample.getData(), 0, bArr.length);
        }
        extractorInput.readFully(this.subtitleSample.getData(), bArr.length, i);
        this.subtitleSample.setPosition(0);
        this.subtitleSample.setLimit(length);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    private static void setSubtitleEndTime(String str, long j, byte[] bArr) {
        byte b;
        byte[] subtitleTimecode;
        int i;
        int iHashCode = str.hashCode();
        if (iHashCode != 738597099) {
            if (iHashCode == 1422270023 && str.equals(CODEC_ID_SUBRIP)) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str.equals(CODEC_ID_ASS)) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == 0) {
            subtitleTimecode = formatSubtitleTimecode(j, SUBRIP_TIMECODE_FORMAT, 1000L);
            i = 19;
        } else if (b == 1) {
            subtitleTimecode = formatSubtitleTimecode(j, SSA_TIMECODE_FORMAT, 10000L);
            i = 21;
        } else {
            throw new IllegalArgumentException();
        }
        System.arraycopy(subtitleTimecode, 0, bArr, i, subtitleTimecode.length);
    }

    private static byte[] formatSubtitleTimecode(long j, String str, long j2) {
        Assertions.checkArgument(j != C.TIME_UNSET);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) (i * 3600)) * 1000000);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) (i2 * 60)) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return Util.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2))));
    }

    private void writeToTarget(ExtractorInput extractorInput, byte[] bArr, int i, int i2) throws IOException {
        int iMin = Math.min(i2, this.sampleStrippedBytes.bytesLeft());
        extractorInput.readFully(bArr, i + iMin, i2 - iMin);
        if (iMin > 0) {
            this.sampleStrippedBytes.readBytes(bArr, i, iMin);
        }
    }

    private int writeToOutput(ExtractorInput extractorInput, TrackOutput trackOutput, int i) throws IOException {
        int iBytesLeft = this.sampleStrippedBytes.bytesLeft();
        if (iBytesLeft > 0) {
            int iMin = Math.min(i, iBytesLeft);
            trackOutput.sampleData(this.sampleStrippedBytes, iMin);
            return iMin;
        }
        return trackOutput.sampleData((DataReader) extractorInput, i, false);
    }

    private SeekMap buildSeekMap(LongArray longArray, LongArray longArray2) {
        int i;
        if (this.segmentContentPosition == -1 || this.durationUs == C.TIME_UNSET || longArray == null || longArray.size() == 0 || longArray2 == null || longArray2.size() != longArray.size()) {
            return new SeekMap.Unseekable(this.durationUs);
        }
        int size = longArray.size();
        int[] iArrCopyOf = new int[size];
        long[] jArrCopyOf = new long[size];
        long[] jArrCopyOf2 = new long[size];
        long[] jArrCopyOf3 = new long[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            jArrCopyOf3[i3] = longArray.get(i3);
            jArrCopyOf[i3] = this.segmentContentPosition + longArray2.get(i3);
        }
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            int i4 = i2 + 1;
            iArrCopyOf[i2] = (int) (jArrCopyOf[i4] - jArrCopyOf[i2]);
            jArrCopyOf2[i2] = jArrCopyOf3[i4] - jArrCopyOf3[i2];
            i2 = i4;
        }
        iArrCopyOf[i] = (int) ((this.segmentContentPosition + this.segmentContentSize) - jArrCopyOf[i]);
        jArrCopyOf2[i] = this.durationUs - jArrCopyOf3[i];
        long j = jArrCopyOf2[i];
        if (j <= 0) {
            Log.w(TAG, "Discarding last cue point with unexpected duration: " + j);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i);
        }
        return new ChunkIndex(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    private boolean maybeSeekForCues(PositionHolder positionHolder, long j) {
        if (this.seekForCues) {
            this.seekPositionAfterBuildingCues = j;
            positionHolder.position = this.cuesContentPosition;
            this.seekForCues = false;
            return true;
        }
        if (this.sentSeekMap) {
            long j2 = this.seekPositionAfterBuildingCues;
            if (j2 != -1) {
                positionHolder.position = j2;
                this.seekPositionAfterBuildingCues = -1L;
                return true;
            }
        }
        return false;
    }

    private long scaleTimecodeToUs(long j) throws ParserException {
        long j2 = this.timecodeScale;
        if (j2 == C.TIME_UNSET) {
            throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
        }
        return Util.scaleLargeTimestamp(j, j2, 1000L);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x017a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static boolean isCodecSupported(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2095576542:
                if (!str.equals(CODEC_ID_MPEG4_AP)) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case -2095575984:
                if (!str.equals(CODEC_ID_MPEG4_SP)) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case -1985379776:
                if (!str.equals(CODEC_ID_ACM)) {
                    b = -1;
                } else {
                    b = Ascii.ETB;
                }
                break;
            case -1784763192:
                if (!str.equals(CODEC_ID_TRUEHD)) {
                    b = -1;
                } else {
                    b = Ascii.DC2;
                }
                break;
            case -1730367663:
                if (!str.equals(CODEC_ID_VORBIS)) {
                    b = -1;
                } else {
                    b = Ascii.FF;
                }
                break;
            case -1482641358:
                if (!str.equals(CODEC_ID_MP2)) {
                    b = -1;
                } else {
                    b = Ascii.SO;
                }
                break;
            case -1482641357:
                if (!str.equals(CODEC_ID_MP3)) {
                    b = -1;
                } else {
                    b = Ascii.SI;
                }
                break;
            case -1373388978:
                if (!str.equals(CODEC_ID_FOURCC)) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case -933872740:
                if (!str.equals(CODEC_ID_DVBSUB)) {
                    b = -1;
                } else {
                    b = Ascii.US;
                }
                break;
            case -538363189:
                if (!str.equals(CODEC_ID_MPEG4_ASP)) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case -538363109:
                if (!str.equals(CODEC_ID_H264)) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case -425012669:
                if (!str.equals(CODEC_ID_VOBSUB)) {
                    b = -1;
                } else {
                    b = Ascii.GS;
                }
                break;
            case -356037306:
                if (!str.equals(CODEC_ID_DTS_LOSSLESS)) {
                    b = -1;
                } else {
                    b = Ascii.NAK;
                }
                break;
            case 62923557:
                if (!str.equals(CODEC_ID_AAC)) {
                    b = -1;
                } else {
                    b = Ascii.CR;
                }
                break;
            case 62923603:
                if (!str.equals(CODEC_ID_AC3)) {
                    b = -1;
                } else {
                    b = Ascii.DLE;
                }
                break;
            case 62927045:
                if (!str.equals(CODEC_ID_DTS)) {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case 82318131:
                if (!str.equals(CODEC_ID_AV1)) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 82338133:
                if (!str.equals(CODEC_ID_VP8)) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case 82338134:
                if (!str.equals(CODEC_ID_VP9)) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 99146302:
                if (!str.equals(CODEC_ID_PGS)) {
                    b = -1;
                } else {
                    b = Ascii.RS;
                }
                break;
            case 444813526:
                if (!str.equals(CODEC_ID_THEORA)) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case 542569478:
                if (!str.equals(CODEC_ID_DTS_EXPRESS)) {
                    b = -1;
                } else {
                    b = Ascii.DC4;
                }
                break;
            case 635596514:
                if (!str.equals(CODEC_ID_PCM_FLOAT)) {
                    b = -1;
                } else {
                    b = Ascii.SUB;
                }
                break;
            case 725948237:
                if (!str.equals(CODEC_ID_PCM_INT_BIG)) {
                    b = -1;
                } else {
                    b = Ascii.EM;
                }
                break;
            case 725957860:
                if (!str.equals(CODEC_ID_PCM_INT_LIT)) {
                    b = -1;
                } else {
                    b = Ascii.CAN;
                }
                break;
            case 738597099:
                if (!str.equals(CODEC_ID_ASS)) {
                    b = -1;
                } else {
                    b = Ascii.FS;
                }
                break;
            case 855502857:
                if (!str.equals(CODEC_ID_H265)) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case 1422270023:
                if (!str.equals(CODEC_ID_SUBRIP)) {
                    b = -1;
                } else {
                    b = Ascii.ESC;
                }
                break;
            case 1809237540:
                if (!str.equals(CODEC_ID_MPEG2)) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 1950749482:
                if (!str.equals(CODEC_ID_E_AC3)) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case 1950789798:
                if (!str.equals(CODEC_ID_FLAC)) {
                    b = -1;
                } else {
                    b = Ascii.SYN;
                }
                break;
            case 1951062397:
                if (!str.equals(CODEC_ID_OPUS)) {
                    b = -1;
                } else {
                    b = Ascii.VT;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
                return true;
            default:
                return false;
        }
    }

    private static int[] ensureArrayCapacity(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    @EnsuresNonNull({"extractorOutput"})
    private void assertInitialized() {
        Assertions.checkStateNotNull(this.extractorOutput);
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
    private final class InnerEbmlProcessor implements EbmlProcessor {
        private InnerEbmlProcessor() {
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public int getElementType(int i) {
            return MatroskaExtractor.this.getElementType(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public boolean isLevel1Element(int i) {
            return MatroskaExtractor.this.isLevel1Element(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void startMasterElement(int i, long j, long j2) throws ParserException {
            MatroskaExtractor.this.startMasterElement(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void endMasterElement(int i) throws ParserException {
            MatroskaExtractor.this.endMasterElement(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void integerElement(int i, long j) throws ParserException {
            MatroskaExtractor.this.integerElement(i, j);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void floatElement(int i, double d) throws ParserException {
            MatroskaExtractor.this.floatElement(i, d);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void stringElement(int i, String str) throws ParserException {
            MatroskaExtractor.this.stringElement(i, str);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void binaryElement(int i, int i2, ExtractorInput extractorInput) throws IOException {
            MatroskaExtractor.this.binaryElement(i, i2, extractorInput);
        }
    }

    private static final class TrueHdSampleRechunker {
        private int chunkFlags;
        private int chunkOffset;
        private int chunkSampleCount;
        private int chunkSize;
        private long chunkTimeUs;
        private boolean foundSyncframe;
        private final byte[] syncframePrefix = new byte[10];

        public void reset() {
            this.foundSyncframe = false;
            this.chunkSampleCount = 0;
        }

        public void startSample(ExtractorInput extractorInput) throws IOException {
            if (this.foundSyncframe) {
                return;
            }
            extractorInput.peekFully(this.syncframePrefix, 0, 10);
            extractorInput.resetPeekPosition();
            if (Ac3Util.parseTrueHdSyncframeAudioSampleCount(this.syncframePrefix) == 0) {
                return;
            }
            this.foundSyncframe = true;
        }

        @RequiresNonNull({"#1.output"})
        public void sampleMetadata(Track track, long j, int i, int i2, int i3) {
            if (this.foundSyncframe) {
                int i4 = this.chunkSampleCount;
                this.chunkSampleCount = i4 + 1;
                if (i4 == 0) {
                    this.chunkTimeUs = j;
                    this.chunkFlags = i;
                    this.chunkSize = 0;
                }
                this.chunkSize += i2;
                this.chunkOffset = i3;
                if (this.chunkSampleCount >= 16) {
                    outputPendingSampleMetadata(track);
                }
            }
        }

        @RequiresNonNull({"#1.output"})
        public void outputPendingSampleMetadata(Track track) {
            if (this.chunkSampleCount > 0) {
                track.output.sampleMetadata(this.chunkTimeUs, this.chunkFlags, this.chunkSize, this.chunkOffset, track.cryptoData);
                this.chunkSampleCount = 0;
            }
        }
    }

    private static final class Track {
        private static final int DEFAULT_MAX_CLL = 1000;
        private static final int DEFAULT_MAX_FALL = 200;
        private static final int DISPLAY_UNIT_PIXELS = 0;
        private static final int MAX_CHROMATICITY = 50000;
        public int audioBitDepth;
        private int blockAddIdType;
        public int channelCount;
        public long codecDelayNs;
        public String codecId;
        public byte[] codecPrivate;
        public int colorRange;
        public int colorSpace;
        public int colorTransfer;
        public TrackOutput.CryptoData cryptoData;
        public int defaultSampleDurationNs;
        public int displayHeight;
        public int displayUnit;
        public int displayWidth;
        public byte[] dolbyVisionConfigBytes;
        public DrmInitData drmInitData;
        public boolean flagDefault;
        public boolean flagForced;
        public boolean hasColorInfo;
        public boolean hasContentEncryption;
        public int height;
        private String language;
        public int maxBlockAdditionId;
        public int maxContentLuminance;
        public int maxFrameAverageLuminance;
        public float maxMasteringLuminance;
        public float minMasteringLuminance;
        public int nalUnitLengthFieldLength;
        public String name;
        public int number;
        public TrackOutput output;
        public float primaryBChromaticityX;
        public float primaryBChromaticityY;
        public float primaryGChromaticityX;
        public float primaryGChromaticityY;
        public float primaryRChromaticityX;
        public float primaryRChromaticityY;
        public byte[] projectionData;
        public float projectionPosePitch;
        public float projectionPoseRoll;
        public float projectionPoseYaw;
        public int projectionType;
        public int sampleRate;
        public byte[] sampleStrippedBytes;
        public long seekPreRollNs;
        public int stereoMode;
        public TrueHdSampleRechunker trueHdSampleRechunker;
        public int type;
        public float whitePointChromaticityX;
        public float whitePointChromaticityY;
        public int width;

        private Track() {
            this.width = -1;
            this.height = -1;
            this.displayWidth = -1;
            this.displayHeight = -1;
            this.displayUnit = 0;
            this.projectionType = -1;
            this.projectionPoseYaw = 0.0f;
            this.projectionPosePitch = 0.0f;
            this.projectionPoseRoll = 0.0f;
            this.projectionData = null;
            this.stereoMode = -1;
            this.hasColorInfo = false;
            this.colorSpace = -1;
            this.colorTransfer = -1;
            this.colorRange = -1;
            this.maxContentLuminance = 1000;
            this.maxFrameAverageLuminance = 200;
            this.primaryRChromaticityX = -1.0f;
            this.primaryRChromaticityY = -1.0f;
            this.primaryGChromaticityX = -1.0f;
            this.primaryGChromaticityY = -1.0f;
            this.primaryBChromaticityX = -1.0f;
            this.primaryBChromaticityY = -1.0f;
            this.whitePointChromaticityX = -1.0f;
            this.whitePointChromaticityY = -1.0f;
            this.maxMasteringLuminance = -1.0f;
            this.minMasteringLuminance = -1.0f;
            this.channelCount = 1;
            this.audioBitDepth = -1;
            this.sampleRate = 8000;
            this.codecDelayNs = 0L;
            this.seekPreRollNs = 0L;
            this.flagDefault = true;
            this.language = "eng";
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:101:0x0184  */
        /* JADX WARN: Code duplicated, block: B:124:0x0257 A[PHI: r6
          0x0257: PHI (r6v8 int) = (r6v4 int), (r6v5 int), (r6v6 int), (r6v0 int) binds: [B:128:0x0273, B:122:0x0238, B:119:0x0211, B:112:0x01e3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:165:0x03cf  */
        /* JADX WARN: Code duplicated, block: B:170:0x03e7  */
        /* JADX WARN: Code duplicated, block: B:171:0x03e9  */
        /* JADX WARN: Code duplicated, block: B:174:0x03f6  */
        /* JADX WARN: Code duplicated, block: B:175:0x0408  */
        /* JADX WARN: Code duplicated, block: B:177:0x040e  */
        /* JADX WARN: Code duplicated, block: B:179:0x0412  */
        /* JADX WARN: Code duplicated, block: B:181:0x0416  */
        /* JADX WARN: Code duplicated, block: B:184:0x041e  */
        /* JADX WARN: Code duplicated, block: B:188:0x0428  */
        /* JADX WARN: Code duplicated, block: B:193:0x043b  */
        /* JADX WARN: Code duplicated, block: B:194:0x044b  */
        /* JADX WARN: Code duplicated, block: B:197:0x0451  */
        /* JADX WARN: Code duplicated, block: B:202:0x0471  */
        /* JADX WARN: Code duplicated, block: B:221:0x04bd  */
        /* JADX WARN: Code duplicated, block: B:223:0x04e3  */
        /* JADX WARN: Code duplicated, block: B:225:0x04e9  */
        /* JADX WARN: Code duplicated, block: B:238:0x050e  */
        @EnsuresNonNull({"this.output"})
        @RequiresNonNull({"codecId"})
        public void initializeOutput(ExtractorOutput extractorOutput, int i) throws ParserException {
            byte b;
            List<byte[]> listSingletonList;
            List<byte[]> list;
            String str;
            int i2;
            String str2;
            byte[] bArr;
            String str3;
            int i3;
            Format.Builder builder;
            float f;
            int i4;
            ColorInfo colorInfo;
            int i5;
            int i6;
            int i7;
            DolbyVisionConfig dolbyVisionConfig;
            int pcmEncoding = 4;
            int i8 = 3;
            int i9 = 0;
            int iIntValue = -1;
            switch (this.codecId) {
                case "V_MPEG4/ISO/AP":
                    b = 6;
                    break;
                case "V_MPEG4/ISO/SP":
                    b = 4;
                    break;
                case "A_MS/ACM":
                    b = Ascii.ETB;
                    break;
                case "A_TRUEHD":
                    b = Ascii.DC2;
                    break;
                case "A_VORBIS":
                    b = Ascii.VT;
                    break;
                case "A_MPEG/L2":
                    b = Ascii.SO;
                    break;
                case "A_MPEG/L3":
                    b = Ascii.SI;
                    break;
                case "V_MS/VFW/FOURCC":
                    b = 9;
                    break;
                case "S_DVBSUB":
                    b = Ascii.US;
                    break;
                case "V_MPEG4/ISO/ASP":
                    b = 5;
                    break;
                case "V_MPEG4/ISO/AVC":
                    b = 7;
                    break;
                case "S_VOBSUB":
                    b = Ascii.GS;
                    break;
                case "A_DTS/LOSSLESS":
                    b = Ascii.NAK;
                    break;
                case "A_AAC":
                    b = Ascii.CR;
                    break;
                case "A_AC3":
                    b = Ascii.DLE;
                    break;
                case "A_DTS":
                    b = 19;
                    break;
                case "V_AV1":
                    b = 2;
                    break;
                case "V_VP8":
                    b = 0;
                    break;
                case "V_VP9":
                    b = 1;
                    break;
                case "S_HDMV/PGS":
                    b = Ascii.RS;
                    break;
                case "V_THEORA":
                    b = 10;
                    break;
                case "A_DTS/EXPRESS":
                    b = Ascii.DC4;
                    break;
                case "A_PCM/FLOAT/IEEE":
                    b = Ascii.SUB;
                    break;
                case "A_PCM/INT/BIG":
                    b = Ascii.EM;
                    break;
                case "A_PCM/INT/LIT":
                    b = Ascii.CAN;
                    break;
                case "S_TEXT/ASS":
                    b = Ascii.FS;
                    break;
                case "V_MPEGH/ISO/HEVC":
                    b = 8;
                    break;
                case "S_TEXT/UTF8":
                    b = Ascii.ESC;
                    break;
                case "V_MPEG2":
                    b = 3;
                    break;
                case "A_EAC3":
                    b = 17;
                    break;
                case "A_FLAC":
                    b = Ascii.SYN;
                    break;
                case "A_OPUS":
                    b = Ascii.FF;
                    break;
                default:
                    b = -1;
                    break;
            }
            String str4 = MimeTypes.AUDIO_RAW;
            switch (b) {
                case 0:
                    str4 = MimeTypes.VIDEO_VP8;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null && (dolbyVisionConfig = DolbyVisionConfig.parse(new ParsableByteArray(bArr))) != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i10 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i11 = i10 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1 && (i5 = this.displayHeight) != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null && MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.containsKey(this.name)) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0 || Float.compare(this.projectionPoseYaw, 0.0f) != 0 || Float.compare(this.projectionPosePitch, 0.0f) != 0) {
                            i9 = iIntValue;
                        } else if (Float.compare(this.projectionPoseRoll, 0.0f) != 0) {
                            if (Float.compare(this.projectionPosePitch, 90.0f) == 0) {
                                i9 = 90;
                            } else if (Float.compare(this.projectionPosePitch, -180.0f) == 0 || Float.compare(this.projectionPosePitch, 180.0f) == 0) {
                                i9 = 180;
                            } else if (Float.compare(this.projectionPosePitch, -90.0f) == 0) {
                                i9 = 270;
                            } else {
                                i9 = iIntValue;
                            }
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3) && !MimeTypes.TEXT_SSA.equals(str3) && !MimeTypes.APPLICATION_VOBSUB.equals(str3) && !MimeTypes.APPLICATION_PGS.equals(str3) && !MimeTypes.APPLICATION_DVBSUBS.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null && !MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.containsKey(this.name)) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i11).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack;
                    trackOutputTrack.format(formatBuild);
                    return;
                case 1:
                    str4 = MimeTypes.VIDEO_VP9;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i12 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i13 = i12 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild2 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i13).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack2 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack2;
                    trackOutputTrack2.format(formatBuild2);
                    return;
                case 2:
                    str4 = MimeTypes.VIDEO_AV1;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i14 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i15 = i14 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild3 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i15).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack3 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack3;
                    trackOutputTrack3.format(formatBuild3);
                    return;
                case 3:
                    str4 = MimeTypes.VIDEO_MPEG2;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i16 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i17 = i16 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild4 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i17).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack4 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack4;
                    trackOutputTrack4.format(formatBuild4);
                    return;
                case 4:
                case 5:
                case 6:
                    byte[] bArr2 = this.codecPrivate;
                    listSingletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                    str4 = MimeTypes.VIDEO_MP4V;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i18 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i19 = i18 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild5 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i19).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack5 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack5;
                    trackOutputTrack5.format(formatBuild5);
                    return;
                case 7:
                    AvcConfig avcConfig = AvcConfig.parse(new ParsableByteArray(getCodecPrivate(this.codecId)));
                    list = avcConfig.initializationData;
                    this.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                    str = avcConfig.codecs;
                    str4 = MimeTypes.VIDEO_H264;
                    pcmEncoding = -1;
                    i2 = -1;
                    List<byte[]> list2 = list;
                    str2 = str;
                    listSingletonList = list2;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i110 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i111 = i110 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild6 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i111).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack6 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack6;
                    trackOutputTrack6.format(formatBuild6);
                    return;
                case 8:
                    HevcConfig hevcConfig = HevcConfig.parse(new ParsableByteArray(getCodecPrivate(this.codecId)));
                    list = hevcConfig.initializationData;
                    this.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                    str = hevcConfig.codecs;
                    str4 = MimeTypes.VIDEO_H265;
                    pcmEncoding = -1;
                    i2 = -1;
                    List<byte[]> list3 = list;
                    str2 = str;
                    listSingletonList = list3;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i112 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i113 = i112 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild7 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i113).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack7 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack7;
                    trackOutputTrack7.format(formatBuild7);
                    return;
                case 9:
                    Pair<String, List<byte[]>> fourCcPrivate = parseFourCcPrivate(new ParsableByteArray(getCodecPrivate(this.codecId)));
                    str4 = (String) fourCcPrivate.first;
                    listSingletonList = (List) fourCcPrivate.second;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i114 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i115 = i114 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild8 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i115).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack8 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack8;
                    trackOutputTrack8.format(formatBuild8);
                    return;
                case 10:
                    str4 = MimeTypes.VIDEO_UNKNOWN;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i116 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i117 = i116 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild9 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i117).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack9 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack9;
                    trackOutputTrack9.format(formatBuild9);
                    return;
                case 11:
                    i2 = 8192;
                    listSingletonList = parseVorbisCodecPrivate(getCodecPrivate(this.codecId));
                    str4 = MimeTypes.AUDIO_VORBIS;
                    str2 = null;
                    pcmEncoding = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i118 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i119 = i118 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild10 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i119).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack10 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack10;
                    trackOutputTrack10.format(formatBuild10);
                    return;
                case 12:
                    i2 = MatroskaExtractor.OPUS_MAX_INPUT_SIZE;
                    listSingletonList = new ArrayList<>(3);
                    listSingletonList.add(getCodecPrivate(this.codecId));
                    listSingletonList.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.codecDelayNs).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.seekPreRollNs).array());
                    str4 = MimeTypes.AUDIO_OPUS;
                    str2 = null;
                    pcmEncoding = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i1110 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i1111 = i1110 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild11 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i1111).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack11 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack11;
                    trackOutputTrack11.format(formatBuild11);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(getCodecPrivate(this.codecId));
                    AacUtil.Config audioSpecificConfig = AacUtil.parseAudioSpecificConfig(this.codecPrivate);
                    this.sampleRate = audioSpecificConfig.sampleRateHz;
                    this.channelCount = audioSpecificConfig.channelCount;
                    str2 = audioSpecificConfig.codecs;
                    str4 = MimeTypes.AUDIO_AAC;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i1112 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i1113 = i1112 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild12 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i1113).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack12 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack12;
                    trackOutputTrack12.format(formatBuild12);
                    return;
                case 14:
                    str4 = MimeTypes.AUDIO_MPEG_L2;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = 4096;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i1114 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i1115 = i1114 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild13 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i1115).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack13 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack13;
                    trackOutputTrack13.format(formatBuild13);
                    return;
                case 15:
                    str4 = MimeTypes.AUDIO_MPEG;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = 4096;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i1116 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i1117 = i1116 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild14 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i1117).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack14 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack14;
                    trackOutputTrack14.format(formatBuild14);
                    return;
                case 16:
                    str4 = MimeTypes.AUDIO_AC3;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i1118 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i1119 = i1118 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild15 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i1119).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack15 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack15;
                    trackOutputTrack15.format(formatBuild15);
                    return;
                case 17:
                    str4 = MimeTypes.AUDIO_E_AC3;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i11110 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i11111 = i11110 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild16 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i11111).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack16 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack16;
                    trackOutputTrack16.format(formatBuild16);
                    return;
                case 18:
                    this.trueHdSampleRechunker = new TrueHdSampleRechunker();
                    str4 = MimeTypes.AUDIO_TRUEHD;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i11112 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i11113 = i11112 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild17 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i11113).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack17 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack17;
                    trackOutputTrack17.format(formatBuild17);
                    return;
                case 19:
                case 20:
                    str4 = MimeTypes.AUDIO_DTS;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i11114 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i11115 = i11114 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild18 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i11115).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack18 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack18;
                    trackOutputTrack18.format(formatBuild18);
                    return;
                case 21:
                    str4 = MimeTypes.AUDIO_DTS_HD;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i11116 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i11117 = i11116 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild19 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i11117).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack19 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack19;
                    trackOutputTrack19.format(formatBuild19);
                    return;
                case 22:
                    listSingletonList = Collections.singletonList(getCodecPrivate(this.codecId));
                    str4 = MimeTypes.AUDIO_FLAC;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i11118 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i11119 = i11118 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild110 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i11119).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack110 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack110;
                    trackOutputTrack110.format(formatBuild110);
                    return;
                case 23:
                    if (parseMsAcmCodecPrivate(new ParsableByteArray(getCodecPrivate(this.codecId)))) {
                        pcmEncoding = Util.getPcmEncoding(this.audioBitDepth);
                        if (pcmEncoding == 0) {
                            Log.w(MatroskaExtractor.TAG, "Unsupported PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        } else {
                            listSingletonList = null;
                            str2 = null;
                        }
                        i2 = -1;
                        bArr = this.dolbyVisionConfigBytes;
                        if (bArr != null) {
                            str2 = dolbyVisionConfig.codecs;
                            str4 = MimeTypes.VIDEO_DOLBY_VISION;
                        }
                        str3 = str4;
                        int i111110 = (this.flagDefault ? 1 : 0) | 0;
                        if (this.flagForced) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i111111 = i111110 | i3;
                        builder = new Format.Builder();
                        if (MimeTypes.isAudio(str3)) {
                            builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                            i8 = 1;
                        } else if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i6 = this.displayWidth;
                                if (i6 == -1) {
                                    i6 = this.width;
                                }
                                this.displayWidth = i6;
                                i7 = this.displayHeight;
                                if (i7 == -1) {
                                    i7 = this.height;
                                }
                                this.displayHeight = i7;
                            }
                            f = -1.0f;
                            i4 = this.displayWidth;
                            if (i4 != -1) {
                                f = (this.height * i4) / (this.width * i5);
                            }
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i9 = iIntValue;
                            } else {
                                i9 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                            i8 = 2;
                        } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            throw new ParserException("Unexpected MIME type.");
                        }
                        if (this.name != null) {
                            builder.setLabel(this.name);
                        }
                        Format formatBuild111 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i111111).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                        TrackOutput trackOutputTrack111 = extractorOutput.track(this.number, i8);
                        this.output = trackOutputTrack111;
                        trackOutputTrack111.format(formatBuild111);
                        return;
                    }
                    Log.w(MatroskaExtractor.TAG, "Non-PCM MS/ACM is unsupported. Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                    str4 = MimeTypes.AUDIO_UNKNOWN;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i111112 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i111113 = i111112 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild112 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i111113).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack112 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack112;
                    trackOutputTrack112.format(formatBuild112);
                    return;
                case 24:
                    pcmEncoding = Util.getPcmEncoding(this.audioBitDepth);
                    if (pcmEncoding == 0) {
                        Log.w(MatroskaExtractor.TAG, "Unsupported little endian PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str4 = MimeTypes.AUDIO_UNKNOWN;
                        listSingletonList = null;
                        str2 = null;
                        pcmEncoding = -1;
                    } else {
                        listSingletonList = null;
                        str2 = null;
                    }
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i111114 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i111115 = i111114 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild113 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i111115).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack113 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack113;
                    trackOutputTrack113.format(formatBuild113);
                    return;
                case 25:
                    int i20 = this.audioBitDepth;
                    if (i20 == 8) {
                        listSingletonList = null;
                        str2 = null;
                        pcmEncoding = 3;
                    } else if (i20 == 16) {
                        pcmEncoding = 268435456;
                        listSingletonList = null;
                        str2 = null;
                    } else {
                        Log.w(MatroskaExtractor.TAG, "Unsupported big endian PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str4 = MimeTypes.AUDIO_UNKNOWN;
                        listSingletonList = null;
                        str2 = null;
                        pcmEncoding = -1;
                    }
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i111116 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i111117 = i111116 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild114 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i111117).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack114 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack114;
                    trackOutputTrack114.format(formatBuild114);
                    return;
                case 26:
                    if (this.audioBitDepth == 32) {
                        listSingletonList = null;
                        str2 = null;
                    } else {
                        Log.w(MatroskaExtractor.TAG, "Unsupported floating point PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str4 = MimeTypes.AUDIO_UNKNOWN;
                        listSingletonList = null;
                        str2 = null;
                        pcmEncoding = -1;
                    }
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i111118 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i111119 = i111118 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild115 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i111119).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack115 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack115;
                    trackOutputTrack115.format(formatBuild115);
                    return;
                case 27:
                    str4 = MimeTypes.APPLICATION_SUBRIP;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i1111110 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i1111111 = i1111110 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild116 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i1111111).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack116 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack116;
                    trackOutputTrack116.format(formatBuild116);
                    return;
                case 28:
                    listSingletonList = ImmutableList.of(MatroskaExtractor.SSA_DIALOGUE_FORMAT, getCodecPrivate(this.codecId));
                    str4 = MimeTypes.TEXT_SSA;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i1111112 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i1111113 = i1111112 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild117 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i1111113).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack117 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack117;
                    trackOutputTrack117.format(formatBuild117);
                    return;
                case 29:
                    listSingletonList = ImmutableList.of(getCodecPrivate(this.codecId));
                    str4 = MimeTypes.APPLICATION_VOBSUB;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i1111114 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i1111115 = i1111114 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild118 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i1111115).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack118 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack118;
                    trackOutputTrack118.format(formatBuild118);
                    return;
                case 30:
                    str4 = MimeTypes.APPLICATION_PGS;
                    listSingletonList = null;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i1111116 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i1111117 = i1111116 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild119 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i1111117).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack119 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack119;
                    trackOutputTrack119.format(formatBuild119);
                    return;
                case 31:
                    byte[] bArr3 = new byte[4];
                    System.arraycopy(getCodecPrivate(this.codecId), 0, bArr3, 0, 4);
                    listSingletonList = ImmutableList.of(bArr3);
                    str4 = MimeTypes.APPLICATION_DVBSUBS;
                    str2 = null;
                    pcmEncoding = -1;
                    i2 = -1;
                    bArr = this.dolbyVisionConfigBytes;
                    if (bArr != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str4 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str4;
                    int i1111118 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    int i1111119 = i1111118 | i3;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(pcmEncoding);
                        i8 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i6 = this.displayWidth;
                            if (i6 == -1) {
                                i6 = this.width;
                            }
                            this.displayWidth = i6;
                            i7 = this.displayHeight;
                            if (i7 == -1) {
                                i7 = this.height;
                            }
                            this.displayHeight = i7;
                        }
                        f = -1.0f;
                        i4 = this.displayWidth;
                        if (i4 != -1) {
                            f = (this.height * i4) / (this.width * i5);
                        }
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if (this.name != null) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0) {
                            i9 = iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i9).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfo);
                        i8 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild1110 = builder.setId(i).setSampleMimeType(str3).setMaxInputSize(i2).setLanguage(this.language).setSelectionFlags(i1111119).setInitializationData(listSingletonList).setCodecs(str2).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack1110 = extractorOutput.track(this.number, i8);
                    this.output = trackOutputTrack1110;
                    trackOutputTrack1110.format(formatBuild1110);
                    return;
                default:
                    throw new ParserException("Unrecognized codec identifier.");
            }
        }

        @RequiresNonNull({"output"})
        public void outputPendingSampleMetadata() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.outputPendingSampleMetadata(this);
            }
        }

        public void reset() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.reset();
            }
        }

        private byte[] getHdrStaticInfo() {
            if (this.primaryRChromaticityX == -1.0f || this.primaryRChromaticityY == -1.0f || this.primaryGChromaticityX == -1.0f || this.primaryGChromaticityY == -1.0f || this.primaryBChromaticityX == -1.0f || this.primaryBChromaticityY == -1.0f || this.whitePointChromaticityX == -1.0f || this.whitePointChromaticityY == -1.0f || this.maxMasteringLuminance == -1.0f || this.minMasteringLuminance == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.primaryRChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryRChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryGChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryGChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryBChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryBChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.whitePointChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.whitePointChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.maxMasteringLuminance + 0.5f));
            byteBufferOrder.putShort((short) (this.minMasteringLuminance + 0.5f));
            byteBufferOrder.putShort((short) this.maxContentLuminance);
            byteBufferOrder.putShort((short) this.maxFrameAverageLuminance);
            return bArr;
        }

        private static Pair<String, List<byte[]>> parseFourCcPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                parsableByteArray.skipBytes(16);
                long littleEndianUnsignedInt = parsableByteArray.readLittleEndianUnsignedInt();
                if (littleEndianUnsignedInt == 1482049860) {
                    return new Pair<>(MimeTypes.VIDEO_DIVX, null);
                }
                if (littleEndianUnsignedInt == 859189832) {
                    return new Pair<>(MimeTypes.VIDEO_H263, null);
                }
                if (littleEndianUnsignedInt == 826496599) {
                    byte[] data = parsableByteArray.getData();
                    for (int position = parsableByteArray.getPosition() + 20; position < data.length - 4; position++) {
                        if (data[position] == 0 && data[position + 1] == 0 && data[position + 2] == 1 && data[position + 3] == 15) {
                            return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(data, position, data.length)));
                        }
                    }
                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                }
                Log.w(MatroskaExtractor.TAG, "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        private static List<byte[]> parseVorbisCodecPrivate(byte[] bArr) throws ParserException {
            try {
                if (bArr[0] != 2) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                int i = 1;
                int i2 = 0;
                while ((bArr[i] & 255) == 255) {
                    i2 += 255;
                    i++;
                }
                int i3 = i + 1;
                int i4 = i2 + (bArr[i] & 255);
                int i5 = 0;
                while ((bArr[i3] & 255) == 255) {
                    i5 += 255;
                    i3++;
                }
                int i6 = i3 + 1;
                int i7 = i5 + (bArr[i3] & 255);
                if (bArr[i6] != 1) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[i4];
                System.arraycopy(bArr, i6, bArr2, 0, i4);
                int i8 = i6 + i4;
                if (bArr[i8] != 3) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                int i9 = i8 + i7;
                if (bArr[i9] != 5) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                byte[] bArr3 = new byte[bArr.length - i9];
                System.arraycopy(bArr, i9, bArr3, 0, bArr.length - i9);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing vorbis codec private");
            }
        }

        private static boolean parseMsAcmCodecPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                int littleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
                if (littleEndianUnsignedShort == 1) {
                    return true;
                }
                if (littleEndianUnsignedShort != 65534) {
                    return false;
                }
                parsableByteArray.setPosition(24);
                return parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getMostSignificantBits() && parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getLeastSignificantBits();
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @EnsuresNonNull({"output"})
        public void assertOutputInitialized() {
            Assertions.checkNotNull(this.output);
        }

        @EnsuresNonNull({"codecPrivate"})
        private byte[] getCodecPrivate(String str) throws ParserException {
            byte[] bArr = this.codecPrivate;
            if (bArr != null) {
                return bArr;
            }
            throw new ParserException("Missing CodecPrivate for codec " + str);
        }
    }
}
