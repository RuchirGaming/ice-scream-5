package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.IronSourceSegment;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzanc {
    private static final int zza = zzarj.zzl("nam");
    private static final int zzb = zzarj.zzl("trk");
    private static final int zzc = zzarj.zzl("cmt");
    private static final int zzd = zzarj.zzl("day");
    private static final int zze = zzarj.zzl("ART");
    private static final int zzf = zzarj.zzl("too");
    private static final int zzg = zzarj.zzl("alb");
    private static final int zzh = zzarj.zzl("com");
    private static final int zzi = zzarj.zzl("wrt");
    private static final int zzj = zzarj.zzl("lyr");
    private static final int zzk = zzarj.zzl(IronSourceSegment.GENDER);
    private static final int zzl = zzarj.zzl("covr");
    private static final int zzm = zzarj.zzl("gnre");
    private static final int zzn = zzarj.zzl("grp");
    private static final int zzo = zzarj.zzl("disk");
    private static final int zzp = zzarj.zzl("trkn");
    private static final int zzq = zzarj.zzl("tmpo");
    private static final int zzr = zzarj.zzl("cpil");
    private static final int zzs = zzarj.zzl("aART");
    private static final int zzt = zzarj.zzl("sonm");
    private static final int zzu = zzarj.zzl("soal");
    private static final int zzv = zzarj.zzl("soar");
    private static final int zzw = zzarj.zzl("soaa");
    private static final int zzx = zzarj.zzl("soco");
    private static final int zzy = zzarj.zzl("rtng");
    private static final int zzz = zzarj.zzl("pgap");
    private static final int zzA = zzarj.zzl("sosn");
    private static final int zzB = zzarj.zzl("tvsh");
    private static final int zzC = zzarj.zzl(InternalFrame.ID);
    private static final String[] zzD = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", HttpHeaders.TRAILER, "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    /* JADX WARN: Code duplicated, block: B:11:0x0034  */
    public static zzany zza(zzarc zzarcVar) {
        String str;
        String str2;
        int iZzg = zzarcVar.zzg() + zzarcVar.zzr();
        int iZzr = zzarcVar.zzr();
        zzany zzaodVar = null;
        try {
            if (((iZzr >> 24) & 255) == 169) {
                int i = 16777215 & iZzr;
                if (i == zzc) {
                    int iZzr2 = zzarcVar.zzr();
                    if (zzarcVar.zzr() == zzamp.zzaH) {
                        zzarcVar.zzj(8);
                        String strZzw = zzarcVar.zzw(iZzr2 - 16);
                        zzaodVar = new zzaod(C.LANGUAGE_UNDETERMINED, strZzw, strZzw);
                    } else {
                        String strValueOf = String.valueOf(zzamp.zzg(iZzr));
                        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(strValueOf) : new String("Failed to parse comment attribute: "));
                    }
                    zzarcVar.zzi(iZzg);
                    return zzaodVar;
                }
                if (i != zza && i != zzb) {
                    if (i != zzh && i != zzi) {
                        if (i == zzd) {
                            zzaoh zzaohVarZzb = zzb(iZzr, "TDRC", zzarcVar);
                            zzarcVar.zzi(iZzg);
                            return zzaohVarZzb;
                        }
                        if (i == zze) {
                            zzaoh zzaohVarZzb2 = zzb(iZzr, "TPE1", zzarcVar);
                            zzarcVar.zzi(iZzg);
                            return zzaohVarZzb2;
                        }
                        if (i == zzf) {
                            zzaoh zzaohVarZzb3 = zzb(iZzr, "TSSE", zzarcVar);
                            zzarcVar.zzi(iZzg);
                            return zzaohVarZzb3;
                        }
                        if (i == zzg) {
                            zzaoh zzaohVarZzb4 = zzb(iZzr, "TALB", zzarcVar);
                            zzarcVar.zzi(iZzg);
                            return zzaohVarZzb4;
                        }
                        if (i == zzj) {
                            zzaoh zzaohVarZzb5 = zzb(iZzr, "USLT", zzarcVar);
                            zzarcVar.zzi(iZzg);
                            return zzaohVarZzb5;
                        }
                        if (i == zzk) {
                            zzaoh zzaohVarZzb6 = zzb(iZzr, "TCON", zzarcVar);
                            zzarcVar.zzi(iZzg);
                            return zzaohVarZzb6;
                        }
                        if (i == zzn) {
                            zzaoh zzaohVarZzb7 = zzb(iZzr, "TIT1", zzarcVar);
                            zzarcVar.zzi(iZzg);
                            return zzaohVarZzb7;
                        }
                    }
                    zzaoh zzaohVarZzb8 = zzb(iZzr, "TCOM", zzarcVar);
                    zzarcVar.zzi(iZzg);
                    return zzaohVarZzb8;
                }
                zzaoh zzaohVarZzb9 = zzb(iZzr, "TIT2", zzarcVar);
                zzarcVar.zzi(iZzg);
                return zzaohVarZzb9;
            }
            if (iZzr == zzm) {
                int iZze = zze(zzarcVar);
                if (iZze > 0) {
                    int length = zzD.length;
                    if (iZze <= 148) {
                        str2 = zzD[iZze - 1];
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    zzaodVar = new zzaoh("TCON", null, str2);
                } else {
                    Log.w("MetadataUtil", "Failed to parse standard genre code");
                }
                zzarcVar.zzi(iZzg);
                return zzaodVar;
            }
            if (iZzr == zzo) {
                zzaoh zzaohVarZzd = zzd(iZzr, "TPOS", zzarcVar);
                zzarcVar.zzi(iZzg);
                return zzaohVarZzd;
            }
            if (iZzr == zzp) {
                zzaoh zzaohVarZzd2 = zzd(iZzr, "TRCK", zzarcVar);
                zzarcVar.zzi(iZzg);
                return zzaohVarZzd2;
            }
            if (iZzr == zzq) {
                zzaof zzaofVarZzc = zzc(iZzr, "TBPM", zzarcVar, true, false);
                zzarcVar.zzi(iZzg);
                return zzaofVarZzc;
            }
            if (iZzr == zzr) {
                zzaof zzaofVarZzc2 = zzc(iZzr, "TCMP", zzarcVar, true, true);
                zzarcVar.zzi(iZzg);
                return zzaofVarZzc2;
            }
            if (iZzr == zzl) {
                int iZzr3 = zzarcVar.zzr();
                if (zzarcVar.zzr() == zzamp.zzaH) {
                    int iZzf = zzamp.zzf(zzarcVar.zzr());
                    if (iZzf == 13) {
                        str = MimeTypes.IMAGE_JPEG;
                    } else if (iZzf == 14) {
                        str = "image/png";
                        iZzf = 14;
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        StringBuilder sb = new StringBuilder(41);
                        sb.append("Unrecognized cover art flags: ");
                        sb.append(iZzf);
                        Log.w("MetadataUtil", sb.toString());
                    } else {
                        zzarcVar.zzj(4);
                        int i2 = iZzr3 - 16;
                        byte[] bArr = new byte[i2];
                        zzarcVar.zzk(bArr, 0, i2);
                        zzaodVar = new zzaob(str, null, 3, bArr);
                    }
                } else {
                    Log.w("MetadataUtil", "Failed to parse cover art attribute");
                }
                zzarcVar.zzi(iZzg);
                return zzaodVar;
            }
            if (iZzr == zzs) {
                zzaoh zzaohVarZzb10 = zzb(iZzr, "TPE2", zzarcVar);
                zzarcVar.zzi(iZzg);
                return zzaohVarZzb10;
            }
            if (iZzr == zzt) {
                zzaoh zzaohVarZzb11 = zzb(iZzr, "TSOT", zzarcVar);
                zzarcVar.zzi(iZzg);
                return zzaohVarZzb11;
            }
            if (iZzr == zzu) {
                zzaoh zzaohVarZzb12 = zzb(iZzr, "TSO2", zzarcVar);
                zzarcVar.zzi(iZzg);
                return zzaohVarZzb12;
            }
            if (iZzr == zzv) {
                zzaoh zzaohVarZzb13 = zzb(iZzr, "TSOA", zzarcVar);
                zzarcVar.zzi(iZzg);
                return zzaohVarZzb13;
            }
            if (iZzr == zzw) {
                zzaoh zzaohVarZzb14 = zzb(iZzr, "TSOP", zzarcVar);
                zzarcVar.zzi(iZzg);
                return zzaohVarZzb14;
            }
            if (iZzr == zzx) {
                zzaoh zzaohVarZzb15 = zzb(iZzr, "TSOC", zzarcVar);
                zzarcVar.zzi(iZzg);
                return zzaohVarZzb15;
            }
            if (iZzr == zzy) {
                zzaof zzaofVarZzc3 = zzc(iZzr, "ITUNESADVISORY", zzarcVar, false, false);
                zzarcVar.zzi(iZzg);
                return zzaofVarZzc3;
            }
            if (iZzr == zzz) {
                zzaof zzaofVarZzc4 = zzc(iZzr, "ITUNESGAPLESS", zzarcVar, false, true);
                zzarcVar.zzi(iZzg);
                return zzaofVarZzc4;
            }
            if (iZzr == zzA) {
                zzaoh zzaohVarZzb16 = zzb(iZzr, "TVSHOWSORT", zzarcVar);
                zzarcVar.zzi(iZzg);
                return zzaohVarZzb16;
            }
            if (iZzr == zzB) {
                zzaoh zzaohVarZzb17 = zzb(iZzr, "TVSHOW", zzarcVar);
                zzarcVar.zzi(iZzg);
                return zzaohVarZzb17;
            }
            if (iZzr == zzC) {
                String strZzw2 = null;
                String strZzw3 = null;
                int i3 = -1;
                int i4 = -1;
                while (zzarcVar.zzg() < iZzg) {
                    int iZzg2 = zzarcVar.zzg();
                    int iZzr4 = zzarcVar.zzr();
                    int iZzr5 = zzarcVar.zzr();
                    zzarcVar.zzj(4);
                    if (iZzr5 == zzamp.zzaF) {
                        strZzw2 = zzarcVar.zzw(iZzr4 - 12);
                    } else if (iZzr5 == zzamp.zzaG) {
                        strZzw3 = zzarcVar.zzw(iZzr4 - 12);
                    } else {
                        int i5 = zzamp.zzaH;
                        if (iZzr5 == i5) {
                            i4 = iZzr4;
                        }
                        if (iZzr5 == i5) {
                            i3 = iZzg2;
                        }
                        zzarcVar.zzj(iZzr4 - 12);
                    }
                }
                if ("com.apple.iTunes".equals(strZzw2) && "iTunSMPB".equals(strZzw3) && i3 != -1) {
                    zzarcVar.zzi(i3);
                    zzarcVar.zzj(16);
                    zzaodVar = new zzaod(C.LANGUAGE_UNDETERMINED, strZzw3, zzarcVar.zzw(i4 - 16));
                }
                zzarcVar.zzi(iZzg);
                return zzaodVar;
            }
            String strValueOf2 = String.valueOf(zzamp.zzg(iZzr));
            Log.d("MetadataUtil", strValueOf2.length() != 0 ? "Skipped unknown metadata entry: ".concat(strValueOf2) : new String("Skipped unknown metadata entry: "));
            zzarcVar.zzi(iZzg);
            return null;
        } catch (Throwable th) {
            zzarcVar.zzi(iZzg);
            throw th;
        }
    }

    private static zzaoh zzb(int i, String str, zzarc zzarcVar) {
        int iZzr = zzarcVar.zzr();
        if (zzarcVar.zzr() == zzamp.zzaH) {
            zzarcVar.zzj(8);
            return new zzaoh(str, null, zzarcVar.zzw(iZzr - 16));
        }
        String strValueOf = String.valueOf(zzamp.zzg(i));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse text attribute: ".concat(strValueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    private static zzaof zzc(int i, String str, zzarc zzarcVar, boolean z, boolean z2) {
        int iZze = zze(zzarcVar);
        if (z2) {
            iZze = Math.min(1, iZze);
        }
        if (iZze >= 0) {
            return z ? new zzaoh(str, null, Integer.toString(iZze)) : new zzaod(C.LANGUAGE_UNDETERMINED, str, Integer.toString(iZze));
        }
        String strValueOf = String.valueOf(zzamp.zzg(i));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(strValueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    private static zzaoh zzd(int i, String str, zzarc zzarcVar) {
        int iZzr = zzarcVar.zzr();
        if (zzarcVar.zzr() == zzamp.zzaH && iZzr >= 22) {
            zzarcVar.zzj(10);
            int iZzm = zzarcVar.zzm();
            if (iZzm > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(iZzm);
                String string = sb.toString();
                int iZzm2 = zzarcVar.zzm();
                if (iZzm2 > 0) {
                    String strValueOf = String.valueOf(string);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 12);
                    sb2.append(strValueOf);
                    sb2.append("/");
                    sb2.append(iZzm2);
                    string = sb2.toString();
                }
                return new zzaoh(str, null, string);
            }
        }
        String strValueOf2 = String.valueOf(zzamp.zzg(i));
        Log.w("MetadataUtil", strValueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(strValueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    private static int zze(zzarc zzarcVar) {
        zzarcVar.zzj(4);
        if (zzarcVar.zzr() == zzamp.zzaH) {
            zzarcVar.zzj(8);
            return zzarcVar.zzl();
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
