package com.google.android.gms.internal.consent_sdk;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.ump:user-messaging-platform@@1.0.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzby {
    public String zzb;
    public String zzc;
    public String zzd;
    public int zza = zzbu.zzg;
    public List<String> zze = Collections.emptyList();
    public List<zzbx> zzf = Collections.emptyList();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x005d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3  */
    public static zzby zza(JsonReader jsonReader) throws IOException {
        byte b;
        byte b2;
        zzby zzbyVar = new zzby();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "consent_signal":
                    b = 0;
                    break;
                case "error_message":
                    b = 3;
                    break;
                case "consent_form_base_url":
                    b = 2;
                    break;
                case "actions":
                    b = 5;
                    break;
                case "request_info_keys":
                    b = 4;
                    break;
                case "consent_form_payload":
                    b = 1;
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                zzbyVar.zza = zzbu.zzb(jsonReader);
            } else if (b == 1) {
                zzbyVar.zzb = jsonReader.nextString();
            } else if (b == 2) {
                zzbyVar.zzc = jsonReader.nextString();
            } else if (b == 3) {
                zzbyVar.zzd = jsonReader.nextString();
            } else if (b == 4) {
                zzbyVar.zze = new ArrayList();
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    zzbyVar.zze.add(jsonReader.nextString());
                }
                jsonReader.endArray();
            } else if (b == 5) {
                zzbyVar.zzf = new ArrayList();
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    zzbx zzbxVar = new zzbx();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName = jsonReader.nextName();
                        int iHashCode = strNextName.hashCode();
                        if (iHashCode != -2105551094) {
                            if (iHashCode == 1583758243 && strNextName.equals("action_type")) {
                                b2 = 0;
                            } else {
                                b2 = -1;
                            }
                        } else if (strNextName.equals("args_json")) {
                            b2 = 1;
                        } else {
                            b2 = -1;
                        }
                        if (b2 == 0) {
                            zzbxVar.zza = zzbu.zza(jsonReader);
                        } else if (b2 == 1) {
                            zzbxVar.zzb = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    zzbyVar.zzf.add(zzbxVar);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return zzbyVar;
    }
}
