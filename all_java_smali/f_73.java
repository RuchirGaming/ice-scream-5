package com.fyber.inneractive.sdk.player.c.d.d;

import android.util.Log;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.IronSourceSegment;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class f {
    private static final int a = t.e("nam");
    private static final int b = t.e("trk");
    private static final int c = t.e("cmt");
    private static final int d = t.e("day");
    private static final int e = t.e("ART");
    private static final int f = t.e("too");
    private static final int g = t.e("alb");
    private static final int h = t.e("com");
    private static final int i = t.e("wrt");
    private static final int j = t.e("lyr");
    private static final int k = t.e(IronSourceSegment.GENDER);
    private static final int l = t.e("covr");
    private static final int m = t.e("gnre");
    private static final int n = t.e("grp");
    private static final int o = t.e("disk");
    private static final int p = t.e("trkn");
    private static final int q = t.e("tmpo");
    private static final int r = t.e("cpil");
    private static final int s = t.e("aART");
    private static final int t = t.e("sonm");
    private static final int u = t.e("soal");
    private static final int v = t.e("soar");
    private static final int w = t.e("soaa");
    private static final int x = t.e("soco");
    private static final int y = t.e("rtng");
    private static final int z = t.e("pgap");
    private static final int A = t.e("sosn");
    private static final int B = t.e("tvsh");
    private static final int C = t.e(InternalFrame.ID);
    private static final String[] D = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", HttpHeaders.TRAILER, "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    private static com.fyber.inneractive.sdk.player.c.f.a.j a(int i2, String str, com.fyber.inneractive.sdk.player.c.k.k kVar) {
        int iJ = kVar.j();
        if (kVar.j() == a.aF) {
            kVar.d(8);
            return new com.fyber.inneractive.sdk.player.c.f.a.j(str, null, kVar.f(iJ - 16));
        }
        Log.w("MetadataUtil", "Failed to parse text attribute: " + a.c(i2));
        return null;
    }

    private static com.fyber.inneractive.sdk.player.c.f.a.h a(int i2, String str, com.fyber.inneractive.sdk.player.c.k.k kVar, boolean z2, boolean z3) {
        int iB = b(kVar);
        if (z3) {
            iB = Math.min(1, iB);
        }
        if (iB >= 0) {
            if (z2) {
                return new com.fyber.inneractive.sdk.player.c.f.a.j(str, null, Integer.toString(iB));
            }
            return new com.fyber.inneractive.sdk.player.c.f.a.e(C.LANGUAGE_UNDETERMINED, str, Integer.toString(iB));
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute: " + a.c(i2));
        return null;
    }

    private static com.fyber.inneractive.sdk.player.c.f.a.j b(int i2, String str, com.fyber.inneractive.sdk.player.c.k.k kVar) {
        int iJ = kVar.j();
        if (kVar.j() == a.aF && iJ >= 22) {
            kVar.d(10);
            int iE = kVar.e();
            if (iE > 0) {
                String strValueOf = String.valueOf(iE);
                int iE2 = kVar.e();
                if (iE2 > 0) {
                    strValueOf = strValueOf + "/" + iE2;
                }
                return new com.fyber.inneractive.sdk.player.c.f.a.j(str, null, strValueOf);
            }
        }
        Log.w("MetadataUtil", "Failed to parse index/count attribute: " + a.c(i2));
        return null;
    }

    private static int b(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        kVar.d(4);
        if (kVar.j() == a.aF) {
            kVar.d(8);
            return kVar.d();
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    public static com.fyber.inneractive.sdk.player.c.f.a.InterfaceC0107a a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        String str;
        int iJ = kVar.b + kVar.j();
        int iJ2 = kVar.j();
        int i2 = (iJ2 >> 24) & 255;
        com.fyber.inneractive.sdk.player.c.f.a.InterfaceC0107a eVar = null;
        try {
            if (i2 == 169 || i2 == 65533) {
                int i3 = 16777215 & iJ2;
                if (i3 == c) {
                    int iJ3 = kVar.j();
                    if (kVar.j() == a.aF) {
                        kVar.d(8);
                        String strF = kVar.f(iJ3 - 16);
                        eVar = new com.fyber.inneractive.sdk.player.c.f.a.e(C.LANGUAGE_UNDETERMINED, strF, strF);
                    } else {
                        Log.w("MetadataUtil", "Failed to parse comment attribute: " + a.c(iJ2));
                    }
                    kVar.c(iJ);
                    return eVar;
                }
                if (i3 != a && i3 != b) {
                    if (i3 != h && i3 != i) {
                        if (i3 == d) {
                            com.fyber.inneractive.sdk.player.c.f.a.j jVarA = a(iJ2, "TDRC", kVar);
                            kVar.c(iJ);
                            return jVarA;
                        }
                        if (i3 == e) {
                            com.fyber.inneractive.sdk.player.c.f.a.j jVarA2 = a(iJ2, "TPE1", kVar);
                            kVar.c(iJ);
                            return jVarA2;
                        }
                        if (i3 == f) {
                            com.fyber.inneractive.sdk.player.c.f.a.j jVarA3 = a(iJ2, "TSSE", kVar);
                            kVar.c(iJ);
                            return jVarA3;
                        }
                        if (i3 == g) {
                            com.fyber.inneractive.sdk.player.c.f.a.j jVarA4 = a(iJ2, "TALB", kVar);
                            kVar.c(iJ);
                            return jVarA4;
                        }
                        if (i3 == j) {
                            com.fyber.inneractive.sdk.player.c.f.a.j jVarA5 = a(iJ2, "USLT", kVar);
                            kVar.c(iJ);
                            return jVarA5;
                        }
                        if (i3 == k) {
                            com.fyber.inneractive.sdk.player.c.f.a.j jVarA6 = a(iJ2, "TCON", kVar);
                            kVar.c(iJ);
                            return jVarA6;
                        }
                        if (i3 == n) {
                            com.fyber.inneractive.sdk.player.c.f.a.j jVarA7 = a(iJ2, "TIT1", kVar);
                            kVar.c(iJ);
                            return jVarA7;
                        }
                    }
                    com.fyber.inneractive.sdk.player.c.f.a.j jVarA8 = a(iJ2, "TCOM", kVar);
                    kVar.c(iJ);
                    return jVarA8;
                }
                com.fyber.inneractive.sdk.player.c.f.a.j jVarA9 = a(iJ2, "TIT2", kVar);
                kVar.c(iJ);
                return jVarA9;
            }
            if (iJ2 == m) {
                int iB = b(kVar);
                String str2 = (iB <= 0 || iB > D.length) ? null : D[iB - 1];
                if (str2 != null) {
                    eVar = new com.fyber.inneractive.sdk.player.c.f.a.j("TCON", null, str2);
                } else {
                    Log.w("MetadataUtil", "Failed to parse standard genre code");
                }
                kVar.c(iJ);
                return eVar;
            }
            if (iJ2 == o) {
                com.fyber.inneractive.sdk.player.c.f.a.j jVarB = b(iJ2, "TPOS", kVar);
                kVar.c(iJ);
                return jVarB;
            }
            if (iJ2 == p) {
                com.fyber.inneractive.sdk.player.c.f.a.j jVarB2 = b(iJ2, "TRCK", kVar);
                kVar.c(iJ);
                return jVarB2;
            }
            if (iJ2 == q) {
                com.fyber.inneractive.sdk.player.c.f.a.h hVarA = a(iJ2, "TBPM", kVar, true, false);
                kVar.c(iJ);
                return hVarA;
            }
            if (iJ2 == r) {
                com.fyber.inneractive.sdk.player.c.f.a.h hVarA2 = a(iJ2, "TCMP", kVar, true, true);
                kVar.c(iJ);
                return hVarA2;
            }
            if (iJ2 == l) {
                int iJ4 = kVar.j();
                if (kVar.j() == a.aF) {
                    int iB2 = a.b(kVar.j());
                    if (iB2 == 13) {
                        str = MimeTypes.IMAGE_JPEG;
                    } else {
                        str = iB2 == 14 ? "image/png" : null;
                    }
                    if (str == null) {
                        Log.w("MetadataUtil", "Unrecognized cover art flags: " + iB2);
                    } else {
                        kVar.d(4);
                        int i4 = iJ4 - 16;
                        byte[] bArr = new byte[i4];
                        kVar.a(bArr, 0, i4);
                        eVar = new com.fyber.inneractive.sdk.player.c.f.a.a(str, null, 3, bArr);
                    }
                } else {
                    Log.w("MetadataUtil", "Failed to parse cover art attribute");
                }
                kVar.c(iJ);
                return eVar;
            }
            if (iJ2 == s) {
                com.fyber.inneractive.sdk.player.c.f.a.j jVarA10 = a(iJ2, "TPE2", kVar);
                kVar.c(iJ);
                return jVarA10;
            }
            if (iJ2 == t) {
                com.fyber.inneractive.sdk.player.c.f.a.j jVarA11 = a(iJ2, "TSOT", kVar);
                kVar.c(iJ);
                return jVarA11;
            }
            if (iJ2 == u) {
                com.fyber.inneractive.sdk.player.c.f.a.j jVarA12 = a(iJ2, "TSO2", kVar);
                kVar.c(iJ);
                return jVarA12;
            }
            if (iJ2 == v) {
                com.fyber.inneractive.sdk.player.c.f.a.j jVarA13 = a(iJ2, "TSOA", kVar);
                kVar.c(iJ);
                return jVarA13;
            }
            if (iJ2 == w) {
                com.fyber.inneractive.sdk.player.c.f.a.j jVarA14 = a(iJ2, "TSOP", kVar);
                kVar.c(iJ);
                return jVarA14;
            }
            if (iJ2 == x) {
                com.fyber.inneractive.sdk.player.c.f.a.j jVarA15 = a(iJ2, "TSOC", kVar);
                kVar.c(iJ);
                return jVarA15;
            }
            if (iJ2 == y) {
                com.fyber.inneractive.sdk.player.c.f.a.h hVarA3 = a(iJ2, "ITUNESADVISORY", kVar, false, false);
                kVar.c(iJ);
                return hVarA3;
            }
            if (iJ2 == z) {
                com.fyber.inneractive.sdk.player.c.f.a.h hVarA4 = a(iJ2, "ITUNESGAPLESS", kVar, false, true);
                kVar.c(iJ);
                return hVarA4;
            }
            if (iJ2 == A) {
                com.fyber.inneractive.sdk.player.c.f.a.j jVarA16 = a(iJ2, "TVSHOWSORT", kVar);
                kVar.c(iJ);
                return jVarA16;
            }
            if (iJ2 == B) {
                com.fyber.inneractive.sdk.player.c.f.a.j jVarA17 = a(iJ2, "TVSHOW", kVar);
                kVar.c(iJ);
                return jVarA17;
            }
            if (iJ2 == C) {
                com.fyber.inneractive.sdk.player.c.f.a.h hVarA5 = a(kVar, iJ);
                kVar.c(iJ);
                return hVarA5;
            }
            Log.d("MetadataUtil", "Skipped unknown metadata entry: " + a.c(iJ2));
            kVar.c(iJ);
            return null;
        } catch (Throwable th) {
            kVar.c(iJ);
            throw th;
        }
    }

    private static com.fyber.inneractive.sdk.player.c.f.a.h a(com.fyber.inneractive.sdk.player.c.k.k kVar, int i2) {
        String strF = null;
        String strF2 = null;
        int i3 = -1;
        int i4 = -1;
        while (kVar.b < i2) {
            int i5 = kVar.b;
            int iJ = kVar.j();
            int iJ2 = kVar.j();
            kVar.d(4);
            if (iJ2 == a.aD) {
                strF = kVar.f(iJ - 12);
            } else if (iJ2 == a.aE) {
                strF2 = kVar.f(iJ - 12);
            } else {
                if (iJ2 == a.aF) {
                    i3 = i5;
                    i4 = iJ;
                }
                kVar.d(iJ - 12);
            }
        }
        if (!"com.apple.iTunes".equals(strF) || !"iTunSMPB".equals(strF2) || i3 == -1) {
            return null;
        }
        kVar.c(i3);
        kVar.d(16);
        return new com.fyber.inneractive.sdk.player.c.f.a.e(C.LANGUAGE_UNDETERMINED, strF2, kVar.f(i4 - 16));
    }
}
