package com.yandex.mobile.ads.impl;

import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.net.HttpHeaders;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ps {
    static final String[] a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", HttpHeaders.TRAILER, "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    public static le a(int i, le leVar, rx rxVar, rx rxVar2, oj ojVar) {
        if (i == 1) {
            if (ojVar.a()) {
                leVar = leVar.a(ojVar.a, ojVar.b);
            }
            return rxVar != null ? leVar.a(rxVar) : leVar;
        }
        if (i != 2 || rxVar2 == null) {
            return leVar;
        }
        for (int i2 = 0; i2 < rxVar2.a(); i2++) {
            rx.a aVarA = rxVar2.a(i2);
            if (aVarA instanceof pr) {
                pr prVar = (pr) aVarA;
                if (MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS.equals(prVar.a)) {
                    leVar = leVar.a(new rx(prVar));
                }
            }
        }
        return leVar;
    }

    public static rx.a a(yk ykVar) {
        String str;
        int iD = ykVar.d() + ykVar.o();
        int iO = ykVar.o();
        int i = (iO >> 24) & 255;
        rx.a spVar = null;
        try {
            if (i == 169 || i == 253) {
                int i2 = iO & ViewCompat.MEASURED_SIZE_MASK;
                if (i2 == 6516084) {
                    int iO2 = ykVar.o();
                    if (ykVar.o() == 1684108385) {
                        ykVar.d(8);
                        String strF = ykVar.f(iO2 - 16);
                        spVar = new sp(C.LANGUAGE_UNDETERMINED, strF, strF);
                    } else {
                        ye.c("MetadataUtil", "Failed to parse comment attribute: " + pm.b(iO));
                    }
                    ykVar.c(iD);
                    return spVar;
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    sw swVarA = a(iO, "TIT2", ykVar);
                    ykVar.c(iD);
                    return swVarA;
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    sw swVarA2 = a(iO, "TCOM", ykVar);
                    ykVar.c(iD);
                    return swVarA2;
                }
                if (i2 == 6578553) {
                    sw swVarA3 = a(iO, "TDRC", ykVar);
                    ykVar.c(iD);
                    return swVarA3;
                }
                if (i2 == 4280916) {
                    sw swVarA4 = a(iO, "TPE1", ykVar);
                    ykVar.c(iD);
                    return swVarA4;
                }
                if (i2 == 7630703) {
                    sw swVarA5 = a(iO, "TSSE", ykVar);
                    ykVar.c(iD);
                    return swVarA5;
                }
                if (i2 == 6384738) {
                    sw swVarA6 = a(iO, "TALB", ykVar);
                    ykVar.c(iD);
                    return swVarA6;
                }
                if (i2 == 7108978) {
                    sw swVarA7 = a(iO, "USLT", ykVar);
                    ykVar.c(iD);
                    return swVarA7;
                }
                if (i2 == 6776174) {
                    sw swVarA8 = a(iO, "TCON", ykVar);
                    ykVar.c(iD);
                    return swVarA8;
                }
                if (i2 == 6779504) {
                    sw swVarA9 = a(iO, "TIT1", ykVar);
                    ykVar.c(iD);
                    return swVarA9;
                }
            } else {
                if (iO == 1735291493) {
                    int iB = b(ykVar);
                    String str2 = (iB <= 0 || iB > a.length) ? null : a[iB - 1];
                    if (str2 != null) {
                        spVar = new sw("TCON", null, str2);
                    } else {
                        ye.c("MetadataUtil", "Failed to parse standard genre code");
                    }
                    ykVar.c(iD);
                    return spVar;
                }
                if (iO == 1684632427) {
                    sw swVarB = b(iO, "TPOS", ykVar);
                    ykVar.c(iD);
                    return swVarB;
                }
                if (iO == 1953655662) {
                    sw swVarB2 = b(iO, "TRCK", ykVar);
                    ykVar.c(iD);
                    return swVarB2;
                }
                if (iO == 1953329263) {
                    ss ssVarA = a(iO, "TBPM", ykVar, true, false);
                    ykVar.c(iD);
                    return ssVarA;
                }
                if (iO == 1668311404) {
                    ss ssVarA2 = a(iO, "TCMP", ykVar, true, true);
                    ykVar.c(iD);
                    return ssVarA2;
                }
                if (iO == 1668249202) {
                    int iO3 = ykVar.o();
                    if (ykVar.o() == 1684108385) {
                        int iO4 = ykVar.o() & ViewCompat.MEASURED_SIZE_MASK;
                        if (iO4 == 13) {
                            str = MimeTypes.IMAGE_JPEG;
                        } else {
                            str = iO4 == 14 ? "image/png" : null;
                        }
                        if (str == null) {
                            ye.c("MetadataUtil", "Unrecognized cover art flags: ".concat(String.valueOf(iO4)));
                        } else {
                            ykVar.d(4);
                            int i3 = iO3 - 16;
                            byte[] bArr = new byte[i3];
                            ykVar.a(bArr, 0, i3);
                            spVar = new sl(str, null, 3, bArr);
                        }
                    } else {
                        ye.c("MetadataUtil", "Failed to parse cover art attribute");
                    }
                    ykVar.c(iD);
                    return spVar;
                }
                if (iO == 1631670868) {
                    sw swVarA10 = a(iO, "TPE2", ykVar);
                    ykVar.c(iD);
                    return swVarA10;
                }
                if (iO == 1936682605) {
                    sw swVarA11 = a(iO, "TSOT", ykVar);
                    ykVar.c(iD);
                    return swVarA11;
                }
                if (iO == 1936679276) {
                    sw swVarA12 = a(iO, "TSO2", ykVar);
                    ykVar.c(iD);
                    return swVarA12;
                }
                if (iO == 1936679282) {
                    sw swVarA13 = a(iO, "TSOA", ykVar);
                    ykVar.c(iD);
                    return swVarA13;
                }
                if (iO == 1936679265) {
                    sw swVarA14 = a(iO, "TSOP", ykVar);
                    ykVar.c(iD);
                    return swVarA14;
                }
                if (iO == 1936679791) {
                    sw swVarA15 = a(iO, "TSOC", ykVar);
                    ykVar.c(iD);
                    return swVarA15;
                }
                if (iO == 1920233063) {
                    ss ssVarA3 = a(iO, "ITUNESADVISORY", ykVar, false, false);
                    ykVar.c(iD);
                    return ssVarA3;
                }
                if (iO == 1885823344) {
                    ss ssVarA4 = a(iO, "ITUNESGAPLESS", ykVar, false, true);
                    ykVar.c(iD);
                    return ssVarA4;
                }
                if (iO == 1936683886) {
                    sw swVarA16 = a(iO, "TVSHOWSORT", ykVar);
                    ykVar.c(iD);
                    return swVarA16;
                }
                if (iO == 1953919848) {
                    sw swVarA17 = a(iO, "TVSHOW", ykVar);
                    ykVar.c(iD);
                    return swVarA17;
                }
                if (iO == 757935405) {
                    ss ssVarA5 = a(ykVar, iD);
                    ykVar.c(iD);
                    return ssVarA5;
                }
            }
            ye.a("MetadataUtil", "Skipped unknown metadata entry: " + pm.b(iO));
            ykVar.c(iD);
            return null;
        } catch (Throwable th) {
            ykVar.c(iD);
            throw th;
        }
    }

    public static pr a(yk ykVar, int i, String str) {
        while (true) {
            int iD = ykVar.d();
            if (iD >= i) {
                return null;
            }
            int iO = ykVar.o();
            if (ykVar.o() == 1684108385) {
                int iO2 = ykVar.o();
                int iO3 = ykVar.o();
                int i2 = iO - 16;
                byte[] bArr = new byte[i2];
                ykVar.a(bArr, 0, i2);
                return new pr(str, bArr, iO3, iO2);
            }
            ykVar.c(iD + iO);
        }
    }

    private static sw a(int i, String str, yk ykVar) {
        int iO = ykVar.o();
        if (ykVar.o() == 1684108385) {
            ykVar.d(8);
            return new sw(str, null, ykVar.f(iO - 16));
        }
        ye.c("MetadataUtil", "Failed to parse text attribute: " + pm.b(i));
        return null;
    }

    private static ss a(int i, String str, yk ykVar, boolean z, boolean z2) {
        int iB = b(ykVar);
        if (z2) {
            iB = Math.min(1, iB);
        }
        if (iB >= 0) {
            if (z) {
                return new sw(str, null, Integer.toString(iB));
            }
            return new sp(C.LANGUAGE_UNDETERMINED, str, Integer.toString(iB));
        }
        ye.c("MetadataUtil", "Failed to parse uint8 attribute: " + pm.b(i));
        return null;
    }

    private static sw b(int i, String str, yk ykVar) {
        int iO = ykVar.o();
        if (ykVar.o() == 1684108385 && iO >= 22) {
            ykVar.d(10);
            int iH = ykVar.h();
            if (iH > 0) {
                String strValueOf = String.valueOf(iH);
                int iH2 = ykVar.h();
                if (iH2 > 0) {
                    strValueOf = strValueOf + "/" + iH2;
                }
                return new sw(str, null, strValueOf);
            }
        }
        ye.c("MetadataUtil", "Failed to parse index/count attribute: " + pm.b(i));
        return null;
    }

    private static ss a(yk ykVar, int i) {
        String strF = null;
        String strF2 = null;
        int i2 = -1;
        int i3 = -1;
        while (ykVar.d() < i) {
            int iD = ykVar.d();
            int iO = ykVar.o();
            int iO2 = ykVar.o();
            ykVar.d(4);
            if (iO2 == 1835360622) {
                strF = ykVar.f(iO - 12);
            } else if (iO2 == 1851878757) {
                strF2 = ykVar.f(iO - 12);
            } else {
                if (iO2 == 1684108385) {
                    i2 = iD;
                    i3 = iO;
                }
                ykVar.d(iO - 12);
            }
        }
        if (strF == null || strF2 == null || i2 == -1) {
            return null;
        }
        ykVar.c(i2);
        ykVar.d(16);
        return new st(strF, strF2, ykVar.f(i3 - 16));
    }

    private static int b(yk ykVar) {
        ykVar.d(4);
        if (ykVar.o() == 1684108385) {
            ykVar.d(8);
            return ykVar.g();
        }
        ye.c("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
