package com.google.android.gms.internal.ads;

import android.util.Log;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.net.HttpHeaders;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzte {
    static final String[] zza = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", HttpHeaders.TRAILER, "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};
    public static final /* synthetic */ int zzb = 0;

    public static zzxt zza(zzahd zzahdVar) {
        String str;
        int iZzg = zzahdVar.zzg() + zzahdVar.zzv();
        int iZzv = zzahdVar.zzv();
        int i = (iZzv >> 24) & 255;
        zzxt zzyoVar = null;
        try {
            if (i == 169 || i == 253) {
                int i2 = iZzv & ViewCompat.MEASURED_SIZE_MASK;
                if (i2 == 6516084) {
                    int iZzv2 = zzahdVar.zzv();
                    if (zzahdVar.zzv() == 1684108385) {
                        zzahdVar.zzk(8);
                        String strZzF = zzahdVar.zzF(iZzv2 - 16);
                        zzyoVar = new zzyo(C.LANGUAGE_UNDETERMINED, strZzF, strZzF);
                    } else {
                        String strValueOf = String.valueOf(zzsq.zzf(iZzv));
                        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(strValueOf) : new String("Failed to parse comment attribute: "));
                    }
                    zzahdVar.zzh(iZzg);
                    return zzyoVar;
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    zzzd zzzdVarZzb = zzb(iZzv, "TIT2", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb;
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    zzzd zzzdVarZzb2 = zzb(iZzv, "TCOM", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb2;
                }
                if (i2 == 6578553) {
                    zzzd zzzdVarZzb3 = zzb(iZzv, "TDRC", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb3;
                }
                if (i2 == 4280916) {
                    zzzd zzzdVarZzb4 = zzb(iZzv, "TPE1", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb4;
                }
                if (i2 == 7630703) {
                    zzzd zzzdVarZzb5 = zzb(iZzv, "TSSE", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb5;
                }
                if (i2 == 6384738) {
                    zzzd zzzdVarZzb6 = zzb(iZzv, "TALB", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb6;
                }
                if (i2 == 7108978) {
                    zzzd zzzdVarZzb7 = zzb(iZzv, "USLT", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb7;
                }
                if (i2 == 6776174) {
                    zzzd zzzdVarZzb8 = zzb(iZzv, "TCON", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb8;
                }
                if (i2 == 6779504) {
                    zzzd zzzdVarZzb9 = zzb(iZzv, "TIT1", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb9;
                }
            } else {
                if (iZzv == 1735291493) {
                    int iZze = zze(zzahdVar);
                    String str2 = (iZze <= 0 || iZze > 192) ? null : zza[iZze - 1];
                    if (str2 != null) {
                        zzyoVar = new zzzd("TCON", null, str2);
                    } else {
                        Log.w("MetadataUtil", "Failed to parse standard genre code");
                    }
                    zzahdVar.zzh(iZzg);
                    return zzyoVar;
                }
                if (iZzv == 1684632427) {
                    zzzd zzzdVarZzd = zzd(1684632427, "TPOS", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzd;
                }
                if (iZzv == 1953655662) {
                    zzzd zzzdVarZzd2 = zzd(1953655662, "TRCK", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzd2;
                }
                if (iZzv == 1953329263) {
                    zzyv zzyvVarZzc = zzc(1953329263, "TBPM", zzahdVar, true, false);
                    zzahdVar.zzh(iZzg);
                    return zzyvVarZzc;
                }
                if (iZzv == 1668311404) {
                    zzyv zzyvVarZzc2 = zzc(1668311404, "TCMP", zzahdVar, true, true);
                    zzahdVar.zzh(iZzg);
                    return zzyvVarZzc2;
                }
                if (iZzv == 1668249202) {
                    int iZzv3 = zzahdVar.zzv();
                    if (zzahdVar.zzv() == 1684108385) {
                        int iZzv4 = zzahdVar.zzv() & ViewCompat.MEASURED_SIZE_MASK;
                        if (iZzv4 == 13) {
                            str = MimeTypes.IMAGE_JPEG;
                        } else if (iZzv4 == 14) {
                            str = "image/png";
                            iZzv4 = 14;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            StringBuilder sb = new StringBuilder(41);
                            sb.append("Unrecognized cover art flags: ");
                            sb.append(iZzv4);
                            Log.w("MetadataUtil", sb.toString());
                        } else {
                            zzahdVar.zzk(4);
                            int i3 = iZzv3 - 16;
                            byte[] bArr = new byte[i3];
                            zzahdVar.zzm(bArr, 0, i3);
                            zzyoVar = new zzyg(str, null, 3, bArr);
                        }
                    } else {
                        Log.w("MetadataUtil", "Failed to parse cover art attribute");
                    }
                    zzahdVar.zzh(iZzg);
                    return zzyoVar;
                }
                if (iZzv == 1631670868) {
                    zzzd zzzdVarZzb10 = zzb(1631670868, "TPE2", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb10;
                }
                if (iZzv == 1936682605) {
                    zzzd zzzdVarZzb11 = zzb(1936682605, "TSOT", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb11;
                }
                if (iZzv == 1936679276) {
                    zzzd zzzdVarZzb12 = zzb(1936679276, "TSO2", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb12;
                }
                if (iZzv == 1936679282) {
                    zzzd zzzdVarZzb13 = zzb(1936679282, "TSOA", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb13;
                }
                if (iZzv == 1936679265) {
                    zzzd zzzdVarZzb14 = zzb(1936679265, "TSOP", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb14;
                }
                if (iZzv == 1936679791) {
                    zzzd zzzdVarZzb15 = zzb(1936679791, "TSOC", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb15;
                }
                if (iZzv == 1920233063) {
                    zzyv zzyvVarZzc3 = zzc(1920233063, "ITUNESADVISORY", zzahdVar, false, false);
                    zzahdVar.zzh(iZzg);
                    return zzyvVarZzc3;
                }
                if (iZzv == 1885823344) {
                    zzyv zzyvVarZzc4 = zzc(1885823344, "ITUNESGAPLESS", zzahdVar, false, true);
                    zzahdVar.zzh(iZzg);
                    return zzyvVarZzc4;
                }
                if (iZzv == 1936683886) {
                    zzzd zzzdVarZzb16 = zzb(1936683886, "TVSHOWSORT", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb16;
                }
                if (iZzv == 1953919848) {
                    zzzd zzzdVarZzb17 = zzb(1953919848, "TVSHOW", zzahdVar);
                    zzahdVar.zzh(iZzg);
                    return zzzdVarZzb17;
                }
                if (iZzv == 757935405) {
                    String strZzF2 = null;
                    String strZzF3 = null;
                    int i4 = -1;
                    int i5 = -1;
                    while (zzahdVar.zzg() < iZzg) {
                        int iZzg2 = zzahdVar.zzg();
                        int iZzv5 = zzahdVar.zzv();
                        int iZzv6 = zzahdVar.zzv();
                        zzahdVar.zzk(4);
                        if (iZzv6 == 1835360622) {
                            strZzF2 = zzahdVar.zzF(iZzv5 - 12);
                        } else if (iZzv6 == 1851878757) {
                            strZzF3 = zzahdVar.zzF(iZzv5 - 12);
                        } else {
                            if (iZzv6 == 1684108385) {
                                i5 = iZzv5;
                            }
                            if (iZzv6 == 1684108385) {
                                i4 = iZzg2;
                            }
                            zzahdVar.zzk(iZzv5 - 12);
                        }
                    }
                    if (strZzF2 != null && strZzF3 != null && i4 != -1) {
                        zzahdVar.zzh(i4);
                        zzahdVar.zzk(16);
                        zzyoVar = new zzyx(strZzF2, strZzF3, zzahdVar.zzF(i5 - 16));
                    }
                    zzahdVar.zzh(iZzg);
                    return zzyoVar;
                }
            }
            String strValueOf2 = String.valueOf(zzsq.zzf(iZzv));
            Log.d("MetadataUtil", strValueOf2.length() != 0 ? "Skipped unknown metadata entry: ".concat(strValueOf2) : new String("Skipped unknown metadata entry: "));
            zzahdVar.zzh(iZzg);
            return null;
        } catch (Throwable th) {
            zzahdVar.zzh(iZzg);
            throw th;
        }
    }

    private static zzzd zzb(int i, String str, zzahd zzahdVar) {
        int iZzv = zzahdVar.zzv();
        if (zzahdVar.zzv() == 1684108385) {
            zzahdVar.zzk(8);
            return new zzzd(str, null, zzahdVar.zzF(iZzv - 16));
        }
        String strValueOf = String.valueOf(zzsq.zzf(i));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse text attribute: ".concat(strValueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    private static zzyv zzc(int i, String str, zzahd zzahdVar, boolean z, boolean z2) {
        int iZze = zze(zzahdVar);
        if (z2) {
            iZze = Math.min(1, iZze);
        }
        if (iZze >= 0) {
            return z ? new zzzd(str, null, Integer.toString(iZze)) : new zzyo(C.LANGUAGE_UNDETERMINED, str, Integer.toString(iZze));
        }
        String strValueOf = String.valueOf(zzsq.zzf(i));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(strValueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    private static zzzd zzd(int i, String str, zzahd zzahdVar) {
        int iZzv = zzahdVar.zzv();
        if (zzahdVar.zzv() == 1684108385 && iZzv >= 22) {
            zzahdVar.zzk(10);
            int iZzo = zzahdVar.zzo();
            if (iZzo > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(iZzo);
                String string = sb.toString();
                int iZzo2 = zzahdVar.zzo();
                if (iZzo2 > 0) {
                    String strValueOf = String.valueOf(string);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 12);
                    sb2.append(strValueOf);
                    sb2.append("/");
                    sb2.append(iZzo2);
                    string = sb2.toString();
                }
                return new zzzd(str, null, string);
            }
        }
        String strValueOf2 = String.valueOf(zzsq.zzf(i));
        Log.w("MetadataUtil", strValueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(strValueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    private static int zze(zzahd zzahdVar) {
        zzahdVar.zzk(4);
        if (zzahdVar.zzv() == 1684108385) {
            zzahdVar.zzk(8);
            return zzahdVar.zzn();
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
