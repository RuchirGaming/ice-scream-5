package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_clcp = 1668047728;
    private static final int TYPE_mdta = 1835299937;
    private static final int TYPE_meta = 1835365473;
    private static final int TYPE_sbtl = 1935832172;
    private static final int TYPE_soun = 1936684398;
    private static final int TYPE_subt = 1937072756;
    private static final int TYPE_text = 1952807028;
    private static final int TYPE_vide = 1986618469;
    private static final byte[] opusMagic = Util.getUtf8Bytes("OpusHead");

    private interface SampleSizeBox {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    private static int getTrackTypeForHdlr(int i) {
        if (i == TYPE_soun) {
            return 1;
        }
        if (i == TYPE_vide) {
            return 2;
        }
        if (i == TYPE_text || i == TYPE_sbtl || i == TYPE_subt || i == TYPE_clcp) {
            return 3;
        }
        return i == 1835365473 ? 5 : -1;
    }

    public static List<TrackSampleTable> parseTraks(Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder, long j, DrmInitData drmInitData, boolean z, boolean z2, Function<Track, Track> function) throws ParserException {
        Track trackApply;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < containerAtom.containerChildren.size(); i++) {
            Atom.ContainerAtom containerAtom2 = containerAtom.containerChildren.get(i);
            if (containerAtom2.type == 1953653099 && (trackApply = function.apply(parseTrak(containerAtom2, (Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_mvhd)), j, drmInitData, z, z2))) != null) {
                arrayList.add(parseStbl(trackApply, (Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(containerAtom2.getContainerAtomOfType(Atom.TYPE_mdia))).getContainerAtomOfType(Atom.TYPE_minf))).getContainerAtomOfType(Atom.TYPE_stbl)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }

    public static Pair<Metadata, Metadata> parseUdta(Atom.LeafAtom leafAtom) {
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        Metadata udtaMeta = null;
        Metadata smta = null;
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i = parsableByteArray.readInt();
            int i2 = parsableByteArray.readInt();
            if (i2 == 1835365473) {
                parsableByteArray.setPosition(position);
                udtaMeta = parseUdtaMeta(parsableByteArray, position + i);
            } else if (i2 == 1936553057) {
                parsableByteArray.setPosition(position);
                smta = parseSmta(parsableByteArray, position + i);
            }
            parsableByteArray.setPosition(position + i);
        }
        return Pair.create(udtaMeta, smta);
    }

    public static Metadata parseMdtaFromMeta(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_hdlr);
        Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_keys);
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_ilst);
        if (leafAtomOfType == null || leafAtomOfType2 == null || leafAtomOfType3 == null || parseHdlr(leafAtomOfType.data) != TYPE_mdta) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType2.data;
        parsableByteArray.setPosition(12);
        int i = parsableByteArray.readInt();
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            strArr[i2] = parsableByteArray.readString(i3 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafAtomOfType3.data;
        parsableByteArray2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.bytesLeft() > 8) {
            int position = parsableByteArray2.getPosition();
            int i4 = parsableByteArray2.readInt();
            int i5 = parsableByteArray2.readInt() - 1;
            if (i5 >= 0 && i5 < i) {
                MdtaMetadataEntry mdtaMetadataEntryFromIlst = MetadataUtil.parseMdtaMetadataEntryFromIlst(parsableByteArray2, position + i4, strArr[i5]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            } else {
                Log.w(TAG, "Skipped metadata with unknown key index: " + i5);
            }
            parsableByteArray2.setPosition(position + i4);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static void maybeSkipRemainingMetaAtomHeaderBytes(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        parsableByteArray.skipBytes(4);
        if (parsableByteArray.readInt() != 1751411826) {
            position += 4;
        }
        parsableByteArray.setPosition(position);
    }

    private static Track parseTrak(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomOfType;
        Pair<long[], long[]> edts;
        Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) Assertions.checkNotNull(containerAtom.getContainerAtomOfType(Atom.TYPE_mdia));
        int trackTypeForHdlr = getTrackTypeForHdlr(parseHdlr(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom2.getLeafAtomOfType(Atom.TYPE_hdlr))).data));
        if (trackTypeForHdlr == -1) {
            return null;
        }
        TkhdData tkhd = parseTkhd(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_tkhd))).data);
        long jScaleLargeTimestamp = C.TIME_UNSET;
        long j2 = j == C.TIME_UNSET ? tkhd.duration : j;
        long mvhd = parseMvhd(leafAtom.data);
        if (j2 != C.TIME_UNSET) {
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j2, 1000000L, mvhd);
        }
        long j3 = jScaleLargeTimestamp;
        Atom.ContainerAtom containerAtom3 = (Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(containerAtom2.getContainerAtomOfType(Atom.TYPE_minf))).getContainerAtomOfType(Atom.TYPE_stbl));
        Pair<Long, String> mdhd = parseMdhd(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom2.getLeafAtomOfType(Atom.TYPE_mdhd))).data);
        StsdData stsd = parseStsd(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom3.getLeafAtomOfType(Atom.TYPE_stsd))).data, tkhd.id, tkhd.rotationDegrees, (String) mdhd.second, drmInitData, z2);
        if (z || (containerAtomOfType = containerAtom.getContainerAtomOfType(Atom.TYPE_edts)) == null || (edts = parseEdts(containerAtomOfType)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.format == null) {
            return null;
        }
        return new Track(tkhd.id, trackTypeForHdlr, ((Long) mdhd.first).longValue(), mvhd, j3, stsd.format, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x024d  */
    /* JADX WARN: Code duplicated, block: B:110:0x028e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0291  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:136:0x0361  */
    /* JADX WARN: Code duplicated, block: B:149:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:150:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:156:0x03db  */
    /* JADX WARN: Code duplicated, block: B:164:0x041f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0421  */
    /* JADX WARN: Code duplicated, block: B:167:0x0427  */
    /* JADX WARN: Code duplicated, block: B:172:0x0447  */
    /* JADX WARN: Code duplicated, block: B:175:0x044c  */
    /* JADX WARN: Code duplicated, block: B:176:0x044f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0452  */
    /* JADX WARN: Code duplicated, block: B:179:0x0455  */
    /* JADX WARN: Code duplicated, block: B:181:0x0459  */
    /* JADX WARN: Code duplicated, block: B:183:0x045d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0460  */
    /* JADX WARN: Code duplicated, block: B:188:0x046b  */
    /* JADX WARN: Code duplicated, block: B:190:0x0477  */
    /* JADX WARN: Code duplicated, block: B:191:0x0489  */
    /* JADX WARN: Code duplicated, block: B:194:0x0493  */
    /* JADX WARN: Code duplicated, block: B:218:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x021d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x017d A[EDGE_INSN: B:223:0x017d->B:63:0x017d BREAK  A[LOOP:7: B:59:0x0160->B:62:0x0168], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x0112 A[LOOP:0: B:51:0x010c->B:53:0x0112, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x013a  */
    /* JADX WARN: Code duplicated, block: B:58:0x015a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0162  */
    /* JADX WARN: Code duplicated, block: B:62:0x0168 A[LOOP:7: B:59:0x0160->B:62:0x0168, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01a3 A[ADDED_TO_REGION, LOOP:8: B:67:0x01a3->B:69:0x01a7, LOOP_START, PHI: r16 r21 r23
      0x01a3: PHI (r16v7 int) = (r16v3 int), (r16v8 int) binds: [B:66:0x01a1, B:69:0x01a7] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r21v5 int) = (r21v1 int), (r21v6 int) binds: [B:66:0x01a1, B:69:0x01a7] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r23v3 int) = (r23v1 int), (r23v5 int) binds: [B:66:0x01a1, B:69:0x01a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x022a A[DONT_INVERT, LOOP:9: B:92:0x022a->B:96:0x0234, LOOP_START, PHI: r16
      0x022a: PHI (r16v4 int) = (r16v3 int), (r16v5 int) binds: [B:91:0x0228, B:96:0x0234] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x022c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0234 A[LOOP:9: B:92:0x022a->B:96:0x0234, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x023a A[EDGE_INSN: B:97:0x023a->B:98:0x023b BREAK  A[LOOP:9: B:92:0x022a->B:96:0x0234]] */
    private static TrackSampleTable parseStbl(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        int unsignedIntToInt3;
        int fixedSampleSize;
        boolean z2;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int unsignedIntToInt4;
        int i;
        int i2;
        int i3;
        int i4;
        int unsignedIntToInt5;
        long j;
        long j2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long j3;
        boolean z3;
        int i10;
        Track track2;
        String str;
        int i11;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        int i12;
        long j4;
        int i13;
        boolean zMoveNext;
        int i14;
        int i15;
        int i16;
        int unsignedIntToInt6;
        int i17;
        int i18;
        long jScaleLargeTimestamp;
        int i19;
        boolean z4;
        int[] iArr3;
        int[] iArr4;
        long[] jArr3;
        int i20;
        boolean z5;
        int i21;
        int i22;
        int[] iArr5;
        int i23;
        int i24;
        boolean z6;
        long[] jArr4;
        int[] iArr6;
        int[] iArr7;
        long[] jArr5;
        int i25;
        long j5;
        long j6;
        int i26;
        int i27;
        int[] iArr8;
        long j7;
        int i28;
        int i29;
        boolean z7;
        long[] jArr6;
        int[] iArr9;
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_stsz);
        if (leafAtomOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomOfType, track.format);
        } else {
            Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stz2);
            if (leafAtomOfType2 == null) {
                throw new ParserException("Track has no sample table size information");
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stco);
        if (leafAtomOfType3 == null) {
            leafAtomOfType3 = (Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_co64));
            z = true;
        } else {
            z = false;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType3.data;
        ParsableByteArray parsableByteArray2 = ((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_stsc))).data;
        ParsableByteArray parsableByteArray3 = ((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_stts))).data;
        Atom.LeafAtom leafAtomOfType4 = containerAtom.getLeafAtomOfType(Atom.TYPE_stss);
        ParsableByteArray parsableByteArray4 = leafAtomOfType4 != null ? leafAtomOfType4.data : null;
        Atom.LeafAtom leafAtomOfType5 = containerAtom.getLeafAtomOfType(Atom.TYPE_ctts);
        ParsableByteArray parsableByteArray5 = leafAtomOfType5 != null ? leafAtomOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z);
        parsableByteArray3.setPosition(12);
        int unsignedIntToInt7 = parsableByteArray3.readUnsignedIntToInt() - 1;
        int unsignedIntToInt8 = parsableByteArray3.readUnsignedIntToInt();
        int unsignedIntToInt9 = parsableByteArray3.readUnsignedIntToInt();
        if (parsableByteArray5 != null) {
            parsableByteArray5.setPosition(12);
            unsignedIntToInt = parsableByteArray5.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        if (parsableByteArray4 != null) {
            parsableByteArray4.setPosition(12);
            unsignedIntToInt2 = parsableByteArray4.readUnsignedIntToInt();
            if (unsignedIntToInt2 > 0) {
                unsignedIntToInt3 = parsableByteArray4.readUnsignedIntToInt() - 1;
            } else {
                parsableByteArray4 = null;
            }
            fixedSampleSize = stz2SampleSizeBox.getFixedSampleSize();
            String str2 = track.format.sampleMimeType;
            if (fixedSampleSize == -1 && ((MimeTypes.AUDIO_RAW.equals(str2) || MimeTypes.AUDIO_MLAW.equals(str2) || MimeTypes.AUDIO_ALAW.equals(str2)) && unsignedIntToInt7 == 0 && unsignedIntToInt == 0 && unsignedIntToInt2 == 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                jArr6 = new long[chunkIterator.length];
                iArr9 = new int[chunkIterator.length];
                while (chunkIterator.moveNext()) {
                    jArr6[chunkIterator.index] = chunkIterator.offset;
                    iArr9[chunkIterator.index] = chunkIterator.numSamples;
                }
                FixedSampleSizeRechunker.Results resultsRechunk = FixedSampleSizeRechunker.rechunk(fixedSampleSize, jArr6, iArr9, unsignedIntToInt9);
                long[] jArr7 = resultsRechunk.offsets;
                int[] iArr10 = resultsRechunk.sizes;
                int i30 = resultsRechunk.maximumSize;
                long[] jArr8 = resultsRechunk.timestamps;
                int[] iArr11 = resultsRechunk.flags;
                long j8 = resultsRechunk.duration;
                i11 = sampleCount;
                jArr = jArr7;
                iArr = iArr10;
                i12 = i30;
                jArr2 = jArr8;
                iArr2 = iArr11;
                j3 = j8;
                track2 = track;
            } else {
                jArrCopyOf = new long[sampleCount];
                iArrCopyOf = new int[sampleCount];
                jArrCopyOf2 = new long[sampleCount];
                iArrCopyOf2 = new int[sampleCount];
                unsignedIntToInt4 = unsignedIntToInt3;
                i = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                unsignedIntToInt5 = 0;
                j = 0;
                j2 = 0;
                i5 = unsignedIntToInt;
                i6 = unsignedIntToInt9;
                i7 = unsignedIntToInt8;
                while (true) {
                    if (i < sampleCount) {
                        i8 = i7;
                        i9 = i4;
                        break;
                    }
                    j4 = j2;
                    i13 = i4;
                    zMoveNext = true;
                    while (i13 == 0) {
                        zMoveNext = chunkIterator.moveNext();
                        if (zMoveNext) {
                            break;
                        }
                        int i31 = i7;
                        long j9 = chunkIterator.offset;
                        i13 = chunkIterator.numSamples;
                        j4 = j9;
                        i7 = i31;
                        i6 = i6;
                        sampleCount = sampleCount;
                    }
                    i14 = sampleCount;
                    i8 = i7;
                    i15 = i6;
                    if (!zMoveNext) {
                        Log.w(TAG, "Unexpected end of chunk data");
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i);
                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i);
                        sampleCount = i;
                        i9 = i13;
                        break;
                    }
                    if (parsableByteArray5 != null) {
                        while (unsignedIntToInt5 == 0 && i5 > 0) {
                            unsignedIntToInt5 = parsableByteArray5.readUnsignedIntToInt();
                            i3 = parsableByteArray5.readInt();
                            i5--;
                        }
                        unsignedIntToInt5--;
                    }
                    int i32 = i3;
                    jArrCopyOf[i] = j4;
                    iArrCopyOf[i] = stz2SampleSizeBox.readNextSampleSize();
                    if (iArrCopyOf[i] > i2) {
                        i2 = iArrCopyOf[i];
                    }
                    jArrCopyOf2[i] = j + ((long) i32);
                    if (parsableByteArray4 == null) {
                        i16 = 1;
                    } else {
                        i16 = 0;
                    }
                    iArrCopyOf2[i] = i16;
                    if (i == unsignedIntToInt4) {
                        iArrCopyOf2[i] = 1;
                        unsignedIntToInt2--;
                        if (unsignedIntToInt2 > 0) {
                            unsignedIntToInt4 = ((ParsableByteArray) Assertions.checkNotNull(parsableByteArray4)).readUnsignedIntToInt() - 1;
                        }
                    }
                    int i33 = unsignedIntToInt4;
                    j += (long) i15;
                    unsignedIntToInt6 = i8 - 1;
                    if (unsignedIntToInt6 == 0 || unsignedIntToInt7 <= 0) {
                        i17 = i15;
                        i18 = unsignedIntToInt7;
                    } else {
                        unsignedIntToInt6 = parsableByteArray3.readUnsignedIntToInt();
                        i17 = parsableByteArray3.readInt();
                        i18 = unsignedIntToInt7 - 1;
                    }
                    int i34 = unsignedIntToInt6;
                    long j10 = j4 + ((long) iArrCopyOf[i]);
                    i4 = i13 - 1;
                    i++;
                    j2 = j10;
                    unsignedIntToInt4 = i33;
                    i6 = i17;
                    sampleCount = i14;
                    i3 = i32;
                    int i35 = i18;
                    i7 = i34;
                    unsignedIntToInt7 = i35;
                }
                j3 = j + ((long) i3);
                if (parsableByteArray5 != null) {
                    z3 = true;
                    break;
                }
                while (true) {
                    if (i5 > 0) {
                        z3 = true;
                        break;
                    }
                    if (parsableByteArray5.readUnsignedIntToInt() != 0) {
                        z3 = false;
                        break;
                    }
                    parsableByteArray5.readInt();
                    i5--;
                }
                if (unsignedIntToInt2 != 0 && i8 == 0 && i9 == 0 && unsignedIntToInt7 == 0) {
                    i10 = unsignedIntToInt5;
                    if (i10 == 0 && z3) {
                        track2 = track;
                    }
                    i11 = sampleCount;
                    jArr = jArrCopyOf;
                    iArr = iArrCopyOf;
                    jArr2 = jArrCopyOf2;
                    iArr2 = iArrCopyOf2;
                    i12 = i2;
                } else {
                    i10 = unsignedIntToInt5;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Inconsistent stbl box for track ");
                track2 = track;
                sb.append(track2.id);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(unsignedIntToInt2);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i8);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i9);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(unsignedIntToInt7);
                sb.append(", remainingSamplesAtTimestampOffset ");
                sb.append(i10);
                if (z3) {
                    str = "";
                } else {
                    str = ", ctts invalid";
                }
                sb.append(str);
                Log.w(TAG, sb.toString());
                i11 = sampleCount;
                jArr = jArrCopyOf;
                iArr = iArrCopyOf;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
                i12 = i2;
            }
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j3, 1000000L, track2.timescale);
            if (track2.editListDurations == null) {
                Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
                return new TrackSampleTable(track, jArr, iArr, i12, jArr2, iArr2, jScaleLargeTimestamp);
            }
            if (track2.editListDurations.length == 1 || track2.type != 1 || jArr2.length < 2) {
                i19 = i11;
            } else {
                long j11 = ((long[]) Assertions.checkNotNull(track2.editListMediaTimes))[0];
                long jScaleLargeTimestamp2 = Util.scaleLargeTimestamp(track2.editListDurations[0], track2.timescale, track2.movieTimescale) + j11;
                if (canApplyEditWithGaplessInfo(jArr2, j3, j11, jScaleLargeTimestamp2)) {
                    long j12 = j3 - jScaleLargeTimestamp2;
                    long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j11 - jArr2[0], track2.format.sampleRate, track2.timescale);
                    i19 = i11;
                    long jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j12, track2.format.sampleRate, track2.timescale);
                    if ((jScaleLargeTimestamp3 != 0 || jScaleLargeTimestamp4 != 0) && jScaleLargeTimestamp3 <= 2147483647L && jScaleLargeTimestamp4 <= 2147483647L) {
                        gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                        gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                        Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
                        return new TrackSampleTable(track, jArr, iArr, i12, jArr2, iArr2, Util.scaleLargeTimestamp(track2.editListDurations[0], 1000000L, track2.movieTimescale));
                    }
                } else {
                    i19 = i11;
                }
            }
            if (track2.editListDurations.length != 1 && track2.editListDurations[0] == 0) {
                long j13 = ((long[]) Assertions.checkNotNull(track2.editListMediaTimes))[0];
                for (int i36 = 0; i36 < jArr2.length; i36++) {
                    jArr2[i36] = Util.scaleLargeTimestamp(jArr2[i36] - j13, 1000000L, track2.timescale);
                }
                return new TrackSampleTable(track, jArr, iArr, i12, jArr2, iArr2, Util.scaleLargeTimestamp(j3 - j13, 1000000L, track2.timescale));
            }
            if (track2.type == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            iArr3 = new int[track2.editListDurations.length];
            iArr4 = new int[track2.editListDurations.length];
            jArr3 = (long[]) Assertions.checkNotNull(track2.editListMediaTimes);
            i20 = 0;
            z5 = false;
            i21 = 0;
            i22 = 0;
            while (i20 < track2.editListDurations.length) {
                int[] iArr12 = iArr;
                int i37 = i12;
                j7 = jArr3[i20];
                long[] jArr9 = jArr3;
                if (j7 != -1) {
                    i29 = i22;
                    int i38 = i21;
                    long jScaleLargeTimestamp5 = Util.scaleLargeTimestamp(track2.editListDurations[i20], track2.timescale, track2.movieTimescale);
                    iArr3[i20] = Util.binarySearchFloor(jArr2, j7, true, true);
                    iArr4[i20] = Util.binarySearchCeil(jArr2, j7 + jScaleLargeTimestamp5, z4, false);
                    while (iArr3[i20] < iArr4[i20] && (iArr2[iArr3[i20]] & 1) == 0) {
                        iArr3[i20] = iArr3[i20] + 1;
                    }
                    i21 = i38 + (iArr4[i20] - iArr3[i20]);
                    if (i29 != iArr3[i20]) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    i28 = iArr4[i20];
                    z5 = z7 | z5;
                } else {
                    i28 = i22;
                }
                i20++;
                iArr = iArr12;
                jArr3 = jArr9;
                i22 = i28;
                i12 = i37;
                i19 = i19;
            }
            iArr5 = iArr;
            i23 = i12;
            int i39 = i19;
            i24 = 0;
            z6 = z5 | (i21 != i39);
            if (z6) {
                jArr4 = new long[i21];
            } else {
                jArr4 = jArr;
            }
            if (z6) {
                iArr6 = new int[i21];
            } else {
                iArr6 = iArr5;
            }
            if (z6) {
                i23 = 0;
            }
            if (z6) {
                iArr7 = new int[i21];
            } else {
                iArr7 = iArr2;
            }
            jArr5 = new long[i21];
            i25 = 0;
            j5 = 0;
            while (i24 < track2.editListDurations.length) {
                j6 = track2.editListMediaTimes[i24];
                i26 = iArr3[i24];
                int[] iArr13 = iArr3;
                i27 = iArr4[i24];
                if (z6) {
                    int i40 = i27 - i26;
                    System.arraycopy(jArr, i26, jArr4, i25, i40);
                    iArr8 = iArr5;
                    System.arraycopy(iArr8, i26, iArr6, i25, i40);
                    System.arraycopy(iArr2, i26, iArr7, i25, i40);
                } else {
                    iArr8 = iArr5;
                }
                int i41 = i23;
                while (i26 < i27) {
                    int i42 = i27;
                    int[] iArr14 = iArr8;
                    long[] jArr10 = jArr2;
                    int[] iArr15 = iArr2;
                    long j14 = j5;
                    jArr5[i25] = Util.scaleLargeTimestamp(j5, 1000000L, track2.movieTimescale) + Util.scaleLargeTimestamp(Math.max(0L, jArr2[i26] - j6), 1000000L, track2.timescale);
                    if (!z6 && iArr6[i25] > i41) {
                        i41 = iArr14[i26];
                    }
                    i25++;
                    i26++;
                    i27 = i42;
                    j5 = j14;
                    jArr2 = jArr10;
                    iArr2 = iArr15;
                    iArr8 = iArr14;
                }
                int[] iArr16 = iArr8;
                long j15 = j5 + track2.editListDurations[i24];
                i24++;
                j5 = j15;
                i23 = i41;
                jArr2 = jArr2;
                iArr2 = iArr2;
                iArr3 = iArr13;
                iArr4 = iArr4;
                jArr = jArr;
                iArr5 = iArr16;
            }
            return new TrackSampleTable(track, jArr4, iArr6, i23, jArr5, iArr7, Util.scaleLargeTimestamp(j5, 1000000L, track2.movieTimescale));
        }
        unsignedIntToInt2 = 0;
        unsignedIntToInt3 = -1;
        fixedSampleSize = stz2SampleSizeBox.getFixedSampleSize();
        String str3 = track.format.sampleMimeType;
        if (fixedSampleSize == -1) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (z2) {
            jArr6 = new long[chunkIterator.length];
            iArr9 = new int[chunkIterator.length];
            while (chunkIterator.moveNext()) {
                jArr6[chunkIterator.index] = chunkIterator.offset;
                iArr9[chunkIterator.index] = chunkIterator.numSamples;
            }
            FixedSampleSizeRechunker.Results resultsRechunk2 = FixedSampleSizeRechunker.rechunk(fixedSampleSize, jArr6, iArr9, unsignedIntToInt9);
            long[] jArr11 = resultsRechunk2.offsets;
            int[] iArr17 = resultsRechunk2.sizes;
            int i310 = resultsRechunk2.maximumSize;
            long[] jArr12 = resultsRechunk2.timestamps;
            int[] iArr18 = resultsRechunk2.flags;
            long j16 = resultsRechunk2.duration;
            i11 = sampleCount;
            jArr = jArr11;
            iArr = iArr17;
            i12 = i310;
            jArr2 = jArr12;
            iArr2 = iArr18;
            j3 = j16;
            track2 = track;
        } else {
            jArrCopyOf = new long[sampleCount];
            iArrCopyOf = new int[sampleCount];
            jArrCopyOf2 = new long[sampleCount];
            iArrCopyOf2 = new int[sampleCount];
            unsignedIntToInt4 = unsignedIntToInt3;
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            unsignedIntToInt5 = 0;
            j = 0;
            j2 = 0;
            i5 = unsignedIntToInt;
            i6 = unsignedIntToInt9;
            i7 = unsignedIntToInt8;
            while (true) {
                if (i < sampleCount) {
                    i8 = i7;
                    i9 = i4;
                    break;
                }
                j4 = j2;
                i13 = i4;
                zMoveNext = true;
                while (i13 == 0) {
                    zMoveNext = chunkIterator.moveNext();
                    if (zMoveNext) {
                        break;
                        break;
                    }
                    int i311 = i7;
                    long j17 = chunkIterator.offset;
                    i13 = chunkIterator.numSamples;
                    j4 = j17;
                    i7 = i311;
                    i6 = i6;
                    sampleCount = sampleCount;
                }
                i14 = sampleCount;
                i8 = i7;
                i15 = i6;
                if (!zMoveNext) {
                    Log.w(TAG, "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i);
                    sampleCount = i;
                    i9 = i13;
                    break;
                }
                if (parsableByteArray5 != null) {
                    while (unsignedIntToInt5 == 0) {
                        unsignedIntToInt5 = parsableByteArray5.readUnsignedIntToInt();
                        i3 = parsableByteArray5.readInt();
                        i5--;
                    }
                    unsignedIntToInt5--;
                }
                int i312 = i3;
                jArrCopyOf[i] = j4;
                iArrCopyOf[i] = stz2SampleSizeBox.readNextSampleSize();
                if (iArrCopyOf[i] > i2) {
                    i2 = iArrCopyOf[i];
                }
                jArrCopyOf2[i] = j + ((long) i312);
                if (parsableByteArray4 == null) {
                    i16 = 1;
                } else {
                    i16 = 0;
                }
                iArrCopyOf2[i] = i16;
                if (i == unsignedIntToInt4) {
                    iArrCopyOf2[i] = 1;
                    unsignedIntToInt2--;
                    if (unsignedIntToInt2 > 0) {
                        unsignedIntToInt4 = ((ParsableByteArray) Assertions.checkNotNull(parsableByteArray4)).readUnsignedIntToInt() - 1;
                    }
                }
                int i313 = unsignedIntToInt4;
                j += (long) i15;
                unsignedIntToInt6 = i8 - 1;
                if (unsignedIntToInt6 == 0) {
                    i17 = i15;
                    i18 = unsignedIntToInt7;
                } else {
                    i17 = i15;
                    i18 = unsignedIntToInt7;
                }
                int i314 = unsignedIntToInt6;
                long j18 = j4 + ((long) iArrCopyOf[i]);
                i4 = i13 - 1;
                i++;
                j2 = j18;
                unsignedIntToInt4 = i313;
                i6 = i17;
                sampleCount = i14;
                i3 = i312;
                int i315 = i18;
                i7 = i314;
                unsignedIntToInt7 = i315;
            }
            j3 = j + ((long) i3);
            if (parsableByteArray5 != null) {
                z3 = true;
                break;
            }
            while (true) {
                if (i5 > 0) {
                    z3 = true;
                    break;
                }
                if (parsableByteArray5.readUnsignedIntToInt() != 0) {
                    z3 = false;
                    break;
                }
                parsableByteArray5.readInt();
                i5--;
            }
            if (unsignedIntToInt2 != 0) {
                i10 = unsignedIntToInt5;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Inconsistent stbl box for track ");
                track2 = track;
                sb2.append(track2.id);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(unsignedIntToInt2);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i8);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i9);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(unsignedIntToInt7);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(i10);
                if (z3) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                sb2.append(str);
                Log.w(TAG, sb2.toString());
            } else {
                i10 = unsignedIntToInt5;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Inconsistent stbl box for track ");
                track2 = track;
                sb3.append(track2.id);
                sb3.append(": remainingSynchronizationSamples ");
                sb3.append(unsignedIntToInt2);
                sb3.append(", remainingSamplesAtTimestampDelta ");
                sb3.append(i8);
                sb3.append(", remainingSamplesInChunk ");
                sb3.append(i9);
                sb3.append(", remainingTimestampDeltaChanges ");
                sb3.append(unsignedIntToInt7);
                sb3.append(", remainingSamplesAtTimestampOffset ");
                sb3.append(i10);
                if (z3) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                sb3.append(str);
                Log.w(TAG, sb3.toString());
            }
            i11 = sampleCount;
            jArr = jArrCopyOf;
            iArr = iArrCopyOf;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
            i12 = i2;
        }
        jScaleLargeTimestamp = Util.scaleLargeTimestamp(j3, 1000000L, track2.timescale);
        if (track2.editListDurations == null) {
            Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
            return new TrackSampleTable(track, jArr, iArr, i12, jArr2, iArr2, jScaleLargeTimestamp);
        }
        if (track2.editListDurations.length == 1) {
            i19 = i11;
        } else {
            i19 = i11;
        }
        if (track2.editListDurations.length != 1) {
        }
        if (track2.type == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        iArr3 = new int[track2.editListDurations.length];
        iArr4 = new int[track2.editListDurations.length];
        jArr3 = (long[]) Assertions.checkNotNull(track2.editListMediaTimes);
        i20 = 0;
        z5 = false;
        i21 = 0;
        i22 = 0;
        while (i20 < track2.editListDurations.length) {
            int[] iArr19 = iArr;
            int i316 = i12;
            j7 = jArr3[i20];
            long[] jArr13 = jArr3;
            if (j7 != -1) {
                i29 = i22;
                int i317 = i21;
                long jScaleLargeTimestamp6 = Util.scaleLargeTimestamp(track2.editListDurations[i20], track2.timescale, track2.movieTimescale);
                iArr3[i20] = Util.binarySearchFloor(jArr2, j7, true, true);
                iArr4[i20] = Util.binarySearchCeil(jArr2, j7 + jScaleLargeTimestamp6, z4, false);
                while (iArr3[i20] < iArr4[i20]) {
                    iArr3[i20] = iArr3[i20] + 1;
                }
                i21 = i317 + (iArr4[i20] - iArr3[i20]);
                if (i29 != iArr3[i20]) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                i28 = iArr4[i20];
                z5 = z7 | z5;
            } else {
                i28 = i22;
            }
            i20++;
            iArr = iArr19;
            jArr3 = jArr13;
            i22 = i28;
            i12 = i316;
            i19 = i19;
        }
        iArr5 = iArr;
        i23 = i12;
        int i318 = i19;
        i24 = 0;
        z6 = z5 | (i21 != i318);
        if (z6) {
            jArr4 = new long[i21];
        } else {
            jArr4 = jArr;
        }
        if (z6) {
            iArr6 = new int[i21];
        } else {
            iArr6 = iArr5;
        }
        if (z6) {
            i23 = 0;
        }
        if (z6) {
            iArr7 = new int[i21];
        } else {
            iArr7 = iArr2;
        }
        jArr5 = new long[i21];
        i25 = 0;
        j5 = 0;
        while (i24 < track2.editListDurations.length) {
            j6 = track2.editListMediaTimes[i24];
            i26 = iArr3[i24];
            int[] iArr110 = iArr3;
            i27 = iArr4[i24];
            if (z6) {
                int i43 = i27 - i26;
                System.arraycopy(jArr, i26, jArr4, i25, i43);
                iArr8 = iArr5;
                System.arraycopy(iArr8, i26, iArr6, i25, i43);
                System.arraycopy(iArr2, i26, iArr7, i25, i43);
            } else {
                iArr8 = iArr5;
            }
            int i44 = i23;
            while (i26 < i27) {
                int i45 = i27;
                int[] iArr111 = iArr8;
                long[] jArr14 = jArr2;
                int[] iArr112 = iArr2;
                long j19 = j5;
                jArr5[i25] = Util.scaleLargeTimestamp(j5, 1000000L, track2.movieTimescale) + Util.scaleLargeTimestamp(Math.max(0L, jArr2[i26] - j6), 1000000L, track2.timescale);
                if (!z6) {
                }
                i25++;
                i26++;
                i27 = i45;
                j5 = j19;
                jArr2 = jArr14;
                iArr2 = iArr112;
                iArr8 = iArr111;
            }
            int[] iArr113 = iArr8;
            long j110 = j5 + track2.editListDurations[i24];
            i24++;
            j5 = j110;
            i23 = i44;
            jArr2 = jArr2;
            iArr2 = iArr2;
            iArr3 = iArr110;
            iArr4 = iArr4;
            jArr = jArr;
            iArr5 = iArr113;
        }
        return new TrackSampleTable(track, jArr4, iArr6, i23, jArr5, iArr7, Util.scaleLargeTimestamp(j5, 1000000L, track2.movieTimescale));
    }

    private static Metadata parseUdtaMeta(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(8);
        maybeSkipRemainingMetaAtomHeaderBytes(parsableByteArray);
        while (parsableByteArray.getPosition() < i) {
            int position = parsableByteArray.getPosition();
            int i2 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1768715124) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i2);
            }
            parsableByteArray.setPosition(position + i2);
        }
        return null;
    }

    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(parsableByteArray);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Metadata parseSmta(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < i) {
            int position = parsableByteArray.getPosition();
            int i2 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1935766900) {
                if (i2 < 14) {
                    return null;
                }
                parsableByteArray.skipBytes(5);
                int unsignedByte = parsableByteArray.readUnsignedByte();
                if (unsignedByte != 12 && unsignedByte != 13) {
                    return null;
                }
                float f = unsignedByte == 12 ? 240.0f : 120.0f;
                parsableByteArray.skipBytes(1);
                return new Metadata(new SmtaMetadataEntry(f, parsableByteArray.readUnsignedByte()));
            }
            parsableByteArray.setPosition(position + i2);
        }
        return null;
    }

    private static long parseMvhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(Atom.parseFullAtomVersion(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readUnsignedInt();
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        boolean z;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i2 = fullAtomVersion == 0 ? 4 : 8;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= i2) {
                z = true;
                break;
            }
            if (parsableByteArray.getData()[position + i4] != -1) {
                z = false;
                break;
            }
            i4++;
        }
        long j = C.TIME_UNSET;
        if (z) {
            parsableByteArray.skipBytes(i2);
        } else {
            long unsignedInt = fullAtomVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
            if (unsignedInt != 0) {
                j = unsignedInt;
            }
        }
        parsableByteArray.skipBytes(16);
        int i5 = parsableByteArray.readInt();
        int i6 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i7 = parsableByteArray.readInt();
        int i8 = parsableByteArray.readInt();
        if (i5 == 0 && i6 == 65536 && i7 == -65536 && i8 == 0) {
            i3 = 90;
        } else if (i5 == 0 && i6 == -65536 && i7 == 65536 && i8 == 0) {
            i3 = 270;
        } else if (i5 == -65536 && i6 == 0 && i7 == 0 && i8 == -65536) {
            i3 = 180;
        }
        return new TkhdData(i, j, i3);
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        return parsableByteArray.readInt();
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        int i3;
        parsableByteArray.setPosition(12);
        int i4 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            int position = parsableByteArray.getPosition();
            int i6 = parsableByteArray.readInt();
            Assertions.checkState(i6 > 0, "childAtomSize should be positive");
            int i7 = parsableByteArray.readInt();
            if (i7 == 1635148593 || i7 == 1635148595 || i7 == 1701733238 || i7 == 1831958048 || i7 == 1836070006 || i7 == 1752589105 || i7 == 1751479857 || i7 == 1932670515 || i7 == 1987063864 || i7 == 1987063865 || i7 == 1635135537 || i7 == 1685479798 || i7 == 1685479729 || i7 == 1685481573 || i7 == 1685481521) {
                i3 = position;
                parseVideoSampleEntry(parsableByteArray, i7, i3, i6, i, i2, drmInitData, stsdData, i5);
            } else if (i7 == 1836069985 || i7 == 1701733217 || i7 == 1633889587 || i7 == 1700998451 || i7 == 1633889588 || i7 == 1685353315 || i7 == 1685353317 || i7 == 1685353320 || i7 == 1685353324 || i7 == 1935764850 || i7 == 1935767394 || i7 == 1819304813 || i7 == 1936684916 || i7 == 1953984371 || i7 == 778924082 || i7 == 778924083 || i7 == 1634492771 || i7 == 1634492791 || i7 == 1970037111 || i7 == 1332770163 || i7 == 1716281667) {
                i3 = position;
                parseAudioSampleEntry(parsableByteArray, i7, position, i6, i, str, z, drmInitData, stsdData, i5);
            } else {
                if (i7 == 1414810956 || i7 == 1954034535 || i7 == 2004251764 || i7 == 1937010800 || i7 == 1664495672) {
                    parseTextSampleEntry(parsableByteArray, i7, position, i6, i, str, stsdData);
                } else if (i7 == 1835365492) {
                    parseMetaDataSampleEntry(parsableByteArray, i7, position, i, stsdData);
                } else if (i7 == 1667329389) {
                    stsdData.format = new Format.Builder().setId(i).setSampleMimeType(MimeTypes.APPLICATION_CAMERA_MOTION).build();
                }
                i3 = position;
            }
            parsableByteArray.setPosition(i3 + i6);
        }
        return stsdData;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, String str, StsdData stsdData) {
        parsableByteArray.setPosition(i2 + 8 + 8);
        String str2 = MimeTypes.APPLICATION_TTML;
        ImmutableList immutableListOf = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = (i3 - 8) - 8;
                byte[] bArr = new byte[i5];
                parsableByteArray.readBytes(bArr, 0, i5);
                immutableListOf = ImmutableList.of(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i == 2004251764) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i == 1937010800) {
                j = 0;
            } else if (i == 1664495672) {
                stsdData.requiredSampleTransformation = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            } else {
                throw new IllegalStateException();
            }
        }
        stsdData.format = new Format.Builder().setId(i4).setSampleMimeType(str2).setLanguage(str).setSubsampleOffsetUs(j).setInitializationData(immutableListOf).build();
    }

    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, int i5, DrmInitData drmInitData, StsdData stsdData, int i6) throws ParserException {
        DrmInitData drmInitData2;
        List<byte[]> list;
        String str;
        List<byte[]> list2;
        String str2;
        String str3;
        int i7 = i2;
        int i8 = i3;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i7 + 8 + 8);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        String str4 = null;
        int iIntValue = i;
        if (iIntValue == 1701733238) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i7, i8);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i6] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        List<byte[]> listOf = null;
        String str5 = iIntValue == 1831958048 ? MimeTypes.VIDEO_MPEG : null;
        int i9 = -1;
        float paspFromParent = 1.0f;
        boolean z = false;
        byte[] projFromParent = null;
        while (true) {
            if (position - i7 >= i8) {
                drmInitData2 = drmInitDataCopyWithSchemeType;
                list = listOf;
                break;
            }
            parsableByteArray.setPosition(position);
            int position2 = parsableByteArray.getPosition();
            drmInitData2 = drmInitDataCopyWithSchemeType;
            int i10 = parsableByteArray.readInt();
            if (i10 == 0) {
                list = listOf;
                if (parsableByteArray.getPosition() - i7 == i8) {
                    break;
                }
            } else {
                list = listOf;
            }
            Assertions.checkState(i10 > 0, "childAtomSize should be positive");
            int i11 = parsableByteArray.readInt();
            if (i11 == 1635148611) {
                Assertions.checkState(str5 == null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                list2 = avcConfig.initializationData;
                stsdData.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!z) {
                    paspFromParent = avcConfig.pixelWidthAspectRatio;
                }
                str2 = avcConfig.codecs;
                str3 = MimeTypes.VIDEO_H264;
            } else {
                if (i11 == 1752589123) {
                    Assertions.checkState(str5 == null);
                    parsableByteArray.setPosition(position2 + 8);
                    HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                    list2 = hevcConfig.initializationData;
                    stsdData.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                    str2 = hevcConfig.codecs;
                    str3 = MimeTypes.VIDEO_H265;
                } else {
                    if (i11 == 1685480259 || i11 == 1685485123) {
                        DolbyVisionConfig dolbyVisionConfig = DolbyVisionConfig.parse(parsableByteArray);
                        if (dolbyVisionConfig != null) {
                            str4 = dolbyVisionConfig.codecs;
                            str5 = MimeTypes.VIDEO_DOLBY_VISION;
                        }
                    } else {
                        if (i11 == 1987076931) {
                            Assertions.checkState(str5 == null);
                            str = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                        } else if (i11 == 1635135811) {
                            Assertions.checkState(str5 == null);
                            str = MimeTypes.VIDEO_AV1;
                        } else if (i11 == 1681012275) {
                            Assertions.checkState(str5 == null);
                            str = MimeTypes.VIDEO_H263;
                        } else if (i11 == 1702061171) {
                            Assertions.checkState(str5 == null);
                            Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, position2);
                            String str6 = (String) esdsFromParent.first;
                            byte[] bArr = (byte[]) esdsFromParent.second;
                            listOf = bArr != null ? ImmutableList.of(bArr) : list;
                            str5 = str6;
                        } else if (i11 == 1885434736) {
                            listOf = list;
                            paspFromParent = parsePaspFromParent(parsableByteArray, position2);
                            z = true;
                        } else if (i11 == 1937126244) {
                            listOf = list;
                            projFromParent = parseProjFromParent(parsableByteArray, position2, i10);
                        } else if (i11 == 1936995172) {
                            int unsignedByte = parsableByteArray.readUnsignedByte();
                            parsableByteArray.skipBytes(3);
                            if (unsignedByte == 0) {
                                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                                if (unsignedByte2 == 0) {
                                    listOf = list;
                                    i9 = 0;
                                } else if (unsignedByte2 == 1) {
                                    listOf = list;
                                    i9 = 1;
                                } else if (unsignedByte2 == 2) {
                                    listOf = list;
                                    i9 = 2;
                                } else if (unsignedByte2 == 3) {
                                    listOf = list;
                                    i9 = 3;
                                }
                            }
                        }
                        listOf = list;
                        str5 = str;
                    }
                    listOf = list;
                }
                position += i10;
                i7 = i2;
                i8 = i3;
                drmInitDataCopyWithSchemeType = drmInitData2;
            }
            listOf = list2;
            str5 = str3;
            str4 = str2;
            position += i10;
            i7 = i2;
            i8 = i3;
            drmInitDataCopyWithSchemeType = drmInitData2;
        }
        if (str5 == null) {
            return;
        }
        stsdData.format = new Format.Builder().setId(i4).setSampleMimeType(str5).setCodecs(str4).setWidth(unsignedShort).setHeight(unsignedShort2).setPixelWidthHeightRatio(paspFromParent).setRotationDegrees(i5).setProjectionData(projFromParent).setStereoMode(i9).setInitializationData(list).setDrmInitData(drmInitData2).build();
    }

    private static void parseMetaDataSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, StsdData stsdData) {
        parsableByteArray.setPosition(i2 + 8 + 8);
        if (i == 1835365492) {
            parsableByteArray.readNullTerminatedString();
            String nullTerminatedString = parsableByteArray.readNullTerminatedString();
            if (nullTerminatedString != null) {
                stsdData.format = new Format.Builder().setId(i3).setSampleMimeType(nullTerminatedString).build();
            }
        }
    }

    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_elst);
        if (leafAtomOfType == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i = 0; i < unsignedIntToInt; i++) {
            jArr[i] = fullAtomVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i] = fullAtomVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.setPosition(i + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0165  */
    /* JADX WARN: Code duplicated, block: B:104:0x0179  */
    /* JADX WARN: Code duplicated, block: B:106:0x017e  */
    /* JADX WARN: Code duplicated, block: B:107:0x018e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0193  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:121:0x0226  */
    /* JADX WARN: Code duplicated, block: B:123:0x022f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0258  */
    /* JADX WARN: Code duplicated, block: B:126:0x0262  */
    /* JADX WARN: Code duplicated, block: B:127:0x0264  */
    /* JADX WARN: Code duplicated, block: B:130:0x026b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0279  */
    /* JADX WARN: Code duplicated, block: B:134:0x0281  */
    /* JADX WARN: Code duplicated, block: B:147:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0136  */
    /* JADX WARN: Code duplicated, block: B:93:0x0140  */
    /* JADX WARN: Code duplicated, block: B:96:0x014f  */
    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, String str, boolean z, DrmInitData drmInitData, StsdData stsdData, int i5) throws ParserException {
        int unsignedShort;
        int iRound;
        int iIntValue;
        DrmInitData drmInitDataCopyWithSchemeType;
        int i6;
        String str2;
        String str3;
        List<byte[]> listOf;
        int i7;
        int i8;
        int i9;
        int iFindEsdsPosition;
        byte[] bArr;
        int i10 = i2;
        parsableByteArray.setPosition(i10 + 8 + 8);
        if (z) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        boolean z2 = true;
        if (unsignedShort == 0 || unsignedShort == 1) {
            int unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            int unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            iRound = unsignedFixedPoint1616;
            iIntValue = unsignedShort2;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            iRound = (int) Math.round(parsableByteArray.readDouble());
            iIntValue = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(20);
        }
        int position = parsableByteArray.getPosition();
        int iIntValue2 = i;
        if (iIntValue2 == 1701733217) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i10, i3);
            if (sampleEntryEncryptionData != null) {
                iIntValue2 = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitData == null ? null : drmInitData.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i5] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            } else {
                drmInitDataCopyWithSchemeType = drmInitData;
            }
            parsableByteArray.setPosition(position);
        } else {
            drmInitDataCopyWithSchemeType = drmInitData;
        }
        String str4 = MimeTypes.AUDIO_RAW;
        if (iIntValue2 == 1633889587) {
            str4 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue2 == 1700998451) {
            str4 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue2 == 1633889588) {
            str4 = MimeTypes.AUDIO_AC4;
        } else if (iIntValue2 == 1685353315) {
            str4 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue2 == 1685353320 || iIntValue2 == 1685353324) {
            str4 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue2 == 1685353317) {
            str4 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue2 == 1935764850) {
            str4 = MimeTypes.AUDIO_AMR_NB;
        } else {
            if (iIntValue2 != 1935767394) {
                if (iIntValue2 == 1819304813 || iIntValue2 == 1936684916) {
                    i6 = 2;
                } else if (iIntValue2 == 1953984371) {
                    i6 = 268435456;
                } else if (iIntValue2 == 778924082 || iIntValue2 == 778924083) {
                    str4 = MimeTypes.AUDIO_MPEG;
                } else if (iIntValue2 == 1634492771) {
                    str4 = MimeTypes.AUDIO_ALAC;
                } else if (iIntValue2 == 1634492791) {
                    str4 = MimeTypes.AUDIO_ALAW;
                } else if (iIntValue2 == 1970037111) {
                    str4 = MimeTypes.AUDIO_MLAW;
                } else if (iIntValue2 == 1332770163) {
                    str4 = MimeTypes.AUDIO_OPUS;
                } else if (iIntValue2 == 1716281667) {
                    str4 = MimeTypes.AUDIO_FLAC;
                } else {
                    i6 = -1;
                    str4 = null;
                }
                str2 = str4;
                str3 = null;
                listOf = null;
                while (position - i10 < i3) {
                    parsableByteArray.setPosition(position);
                    i7 = parsableByteArray.readInt();
                    if (i7 <= 0) {
                        z2 = false;
                    }
                    Assertions.checkState(z2, "childAtomSize should be positive");
                    i8 = parsableByteArray.readInt();
                    if (i8 != 1702061171) {
                        if (!z && i8 == 2002876005) {
                            i9 = Atom.TYPE_esds;
                        } else if (i8 == 1684103987) {
                            parsableByteArray.setPosition(position + 8);
                            stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i4), str, drmInitDataCopyWithSchemeType);
                        } else if (i8 == 1684366131) {
                            parsableByteArray.setPosition(position + 8);
                            stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i4), str, drmInitDataCopyWithSchemeType);
                        } else if (i8 == 1684103988) {
                            parsableByteArray.setPosition(position + 8);
                            stsdData.format = Ac4Util.parseAc4AnnexEFormat(parsableByteArray, Integer.toString(i4), str, drmInitDataCopyWithSchemeType);
                        } else if (i8 == 1684305011) {
                            stsdData.format = new Format.Builder().setId(i4).setSampleMimeType(str2).setChannelCount(iIntValue).setSampleRate(iRound).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str).build();
                        } else if (i8 == 1682927731) {
                            int i11 = i7 - 8;
                            byte[] bArr2 = opusMagic;
                            byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length + i11);
                            parsableByteArray.setPosition(position + 8);
                            parsableByteArray.readBytes(bArrCopyOf, opusMagic.length, i11);
                            listOf = OpusUtil.buildInitializationData(bArrCopyOf);
                        } else if (i8 == 1684425825) {
                            int i12 = i7 - 12;
                            byte[] bArr3 = new byte[i12 + 4];
                            bArr3[0] = 102;
                            bArr3[1] = 76;
                            bArr3[2] = 97;
                            bArr3[3] = 67;
                            parsableByteArray.setPosition(position + 12);
                            parsableByteArray.readBytes(bArr3, 4, i12);
                            listOf = ImmutableList.of(bArr3);
                        } else if (i8 == 1634492771) {
                            int i13 = i7 - 12;
                            byte[] bArr4 = new byte[i13];
                            parsableByteArray.setPosition(position + 12);
                            parsableByteArray.readBytes(bArr4, 0, i13);
                            Pair<Integer, Integer> alacAudioSpecificConfig = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(bArr4);
                            int iIntValue3 = ((Integer) alacAudioSpecificConfig.first).intValue();
                            iIntValue = ((Integer) alacAudioSpecificConfig.second).intValue();
                            listOf = ImmutableList.of(bArr4);
                            iRound = iIntValue3;
                        }
                        position += i7;
                        i10 = i2;
                        z2 = true;
                    } else {
                        i9 = Atom.TYPE_esds;
                    }
                    if (i8 == i9) {
                        iFindEsdsPosition = position;
                    } else {
                        iFindEsdsPosition = findEsdsPosition(parsableByteArray, position, i7);
                    }
                    if (iFindEsdsPosition != -1) {
                        Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindEsdsPosition);
                        str2 = (String) esdsFromParent.first;
                        bArr = (byte[]) esdsFromParent.second;
                        if (bArr == null) {
                            if (MimeTypes.AUDIO_AAC.equals(str2)) {
                                AacUtil.Config audioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArr);
                                iRound = audioSpecificConfig.sampleRateHz;
                                int i14 = audioSpecificConfig.channelCount;
                                str3 = audioSpecificConfig.codecs;
                                iIntValue = i14;
                            }
                            listOf = ImmutableList.of(bArr);
                        }
                    }
                    position += i7;
                    i10 = i2;
                    z2 = true;
                }
                if (stsdData.format == null || str2 == null) {
                }
                stsdData.format = new Format.Builder().setId(i4).setSampleMimeType(str2).setCodecs(str3).setChannelCount(iIntValue).setSampleRate(iRound).setPcmEncoding(i6).setInitializationData(listOf).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str).build();
                return;
            }
            str4 = MimeTypes.AUDIO_AMR_WB;
        }
        i6 = -1;
        str2 = str4;
        str3 = null;
        listOf = null;
        while (position - i10 < i3) {
            parsableByteArray.setPosition(position);
            i7 = parsableByteArray.readInt();
            if (i7 <= 0) {
                z2 = false;
            }
            Assertions.checkState(z2, "childAtomSize should be positive");
            i8 = parsableByteArray.readInt();
            if (i8 != 1702061171) {
                if (!z) {
                }
                if (i8 == 1684103987) {
                    parsableByteArray.setPosition(position + 8);
                    stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i4), str, drmInitDataCopyWithSchemeType);
                } else if (i8 == 1684366131) {
                    parsableByteArray.setPosition(position + 8);
                    stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i4), str, drmInitDataCopyWithSchemeType);
                } else if (i8 == 1684103988) {
                    parsableByteArray.setPosition(position + 8);
                    stsdData.format = Ac4Util.parseAc4AnnexEFormat(parsableByteArray, Integer.toString(i4), str, drmInitDataCopyWithSchemeType);
                } else {
                    if (i8 == 1684305011) {
                        stsdData.format = new Format.Builder().setId(i4).setSampleMimeType(str2).setChannelCount(iIntValue).setSampleRate(iRound).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str).build();
                    } else if (i8 == 1682927731) {
                        int i15 = i7 - 8;
                        byte[] bArr5 = opusMagic;
                        byte[] bArrCopyOf2 = Arrays.copyOf(bArr5, bArr5.length + i15);
                        parsableByteArray.setPosition(position + 8);
                        parsableByteArray.readBytes(bArrCopyOf2, opusMagic.length, i15);
                        listOf = OpusUtil.buildInitializationData(bArrCopyOf2);
                    } else if (i8 == 1684425825) {
                        int i16 = i7 - 12;
                        byte[] bArr6 = new byte[i16 + 4];
                        bArr6[0] = 102;
                        bArr6[1] = 76;
                        bArr6[2] = 97;
                        bArr6[3] = 67;
                        parsableByteArray.setPosition(position + 12);
                        parsableByteArray.readBytes(bArr6, 4, i16);
                        listOf = ImmutableList.of(bArr6);
                    } else if (i8 == 1634492771) {
                        int i17 = i7 - 12;
                        byte[] bArr7 = new byte[i17];
                        parsableByteArray.setPosition(position + 12);
                        parsableByteArray.readBytes(bArr7, 0, i17);
                        Pair<Integer, Integer> alacAudioSpecificConfig2 = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(bArr7);
                        int iIntValue4 = ((Integer) alacAudioSpecificConfig2.first).intValue();
                        iIntValue = ((Integer) alacAudioSpecificConfig2.second).intValue();
                        listOf = ImmutableList.of(bArr7);
                        iRound = iIntValue4;
                    }
                    position += i7;
                    i10 = i2;
                    z2 = true;
                }
                position += i7;
                i10 = i2;
                z2 = true;
            } else {
                i9 = Atom.TYPE_esds;
            }
            if (i8 == i9) {
                iFindEsdsPosition = position;
            } else {
                iFindEsdsPosition = findEsdsPosition(parsableByteArray, position, i7);
            }
            if (iFindEsdsPosition != -1) {
                Pair<String, byte[]> esdsFromParent2 = parseEsdsFromParent(parsableByteArray, iFindEsdsPosition);
                str2 = (String) esdsFromParent2.first;
                bArr = (byte[]) esdsFromParent2.second;
                if (bArr == null) {
                    if (MimeTypes.AUDIO_AAC.equals(str2)) {
                        AacUtil.Config audioSpecificConfig2 = AacUtil.parseAudioSpecificConfig(bArr);
                        iRound = audioSpecificConfig2.sampleRateHz;
                        int i18 = audioSpecificConfig2.channelCount;
                        str3 = audioSpecificConfig2.codecs;
                        iIntValue = i18;
                    }
                    listOf = ImmutableList.of(bArr);
                }
            }
            position += i7;
            i10 = i2;
            z2 = true;
        }
        if (stsdData.format == null) {
        }
    }

    private static int findEsdsPosition(ParsableByteArray parsableByteArray, int i, int i2) {
        int position = parsableByteArray.getPosition();
        while (position - i < i2) {
            parsableByteArray.setPosition(position);
            int i3 = parsableByteArray.readInt();
            Assertions.checkState(i3 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == 1702061171) {
                return position;
            }
            position += i3;
        }
        return -1;
    }

    private static Pair<String, byte[]> parseEsdsFromParent(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.setPosition(i + 8 + 4);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return Pair.create(mimeTypeFromMp4ObjectType, null);
        }
        parsableByteArray.skipBytes(12);
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        return Pair.create(mimeTypeFromMp4ObjectType, bArr);
    }

    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i, int i2) {
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i < i2) {
            parsableByteArray.setPosition(position);
            int i3 = parsableByteArray.readInt();
            Assertions.checkState(i3 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == 1936289382 && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i3)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i3;
        }
        return null;
    }

    static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = i + 8;
        String string = null;
        Integer numValueOf = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            parsableByteArray.setPosition(i3);
            int i6 = parsableByteArray.readInt();
            int i7 = parsableByteArray.readInt();
            if (i7 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i7 == 1935894637) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i7 == 1935894633) {
                i4 = i3;
                i5 = i6;
            }
            i3 += i6;
        }
        if (!C.CENC_TYPE_cenc.equals(string) && !C.CENC_TYPE_cbc1.equals(string) && !C.CENC_TYPE_cens.equals(string) && !C.CENC_TYPE_cbcs.equals(string)) {
            return null;
        }
        Assertions.checkStateNotNull(numValueOf, "frma atom is mandatory");
        Assertions.checkState(i4 != -1, "schi atom is mandatory");
        return Pair.create(numValueOf, (TrackEncryptionBox) Assertions.checkStateNotNull(parseSchiFromParent(parsableByteArray, i4, i5, string), "tenc atom is mandatory"));
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            parsableByteArray.setPosition(i5);
            int i6 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1952804451) {
                int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullAtomVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i3 = unsignedByte & 15;
                    i4 = (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z, str, unsignedByte2, bArr2, i4, i3, bArr);
            }
            i5 += i6;
        }
    }

    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            parsableByteArray.setPosition(i3);
            int i4 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.getData(), i3, i4 + i3);
            }
            i3 += i4;
        }
        return null;
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i = (i << 7) | (unsignedByte & 127);
        }
        return i;
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[Util.constrainValue(4, 0, length)] && jArr[Util.constrainValue(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }

    private AtomParsers() {
    }

    private static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            Assertions.checkState(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public boolean moveNext() {
            int i = this.index + 1;
            this.index = i;
            if (i == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i2 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i2;
                this.nextSamplesPerChunkChangeIndex = i2 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    private static final class TkhdData {
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public TkhdData(int i, long j, int i2) {
            this.id = i;
            this.duration = j;
            this.rotationDegrees = i2;
        }
    }

    private static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int i) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i];
        }
    }

    static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom, Format format) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            int unsignedIntToInt = this.data.readUnsignedIntToInt();
            if (MimeTypes.AUDIO_RAW.equals(format.sampleMimeType)) {
                int pcmFrameSize = Util.getPcmFrameSize(format.pcmEncoding, format.channelCount);
                if (unsignedIntToInt == 0 || unsignedIntToInt % pcmFrameSize != 0) {
                    Log.w(AtomParsers.TAG, "Audio sample size mismatch. stsd sample size: " + pcmFrameSize + ", stsz sample size: " + unsignedIntToInt);
                    unsignedIntToInt = pcmFrameSize;
                }
            }
            this.fixedSampleSize = unsignedIntToInt == 0 ? -1 : unsignedIntToInt;
            this.sampleCount = this.data.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getFixedSampleSize() {
            return this.fixedSampleSize;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fixedSampleSize;
            return i == -1 ? this.data.readUnsignedIntToInt() : i;
        }
    }

    static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getFixedSampleSize() {
            return -1;
        }

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = this.data.readUnsignedIntToInt() & 255;
            this.sampleCount = this.data.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fieldSize;
            if (i == 8) {
                return this.data.readUnsignedByte();
            }
            if (i == 16) {
                return this.data.readUnsignedShort();
            }
            int i2 = this.sampleIndex;
            this.sampleIndex = i2 + 1;
            if (i2 % 2 == 0) {
                int unsignedByte = this.data.readUnsignedByte();
                this.currentByte = unsignedByte;
                return (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
            }
            return this.currentByte & 15;
        }
    }
}
