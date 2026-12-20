package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import com.applovin.sdk.AppLovinEventParameters;
import com.google.common.base.Ascii;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TapjoyConstants;
import com.vungle.warren.model.AdvertisementDBAdapter;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzess {
    public final String zzA;
    public final JSONObject zzB;
    public final JSONObject zzC;
    public final String zzD;
    public final boolean zzE;
    public final boolean zzF;
    public final boolean zzG;
    public final boolean zzH;
    public final boolean zzI;
    public final boolean zzJ;
    public final boolean zzK;
    public final int zzL;
    public final int zzM;
    public final boolean zzN;
    public final String zzO;
    public final zzetn zzP;
    public final boolean zzQ;
    public final boolean zzR;
    public final int zzS;
    public final String zzT;
    public final int zzU;
    public final String zzV;
    public final boolean zzW;
    public final zzbvs zzX;
    public final boolean zzY;
    public final zzazz zzZ;
    public final List<String> zza;
    public final String zzaa;
    public final boolean zzab;
    public final JSONObject zzac;
    public final boolean zzad;
    public final JSONObject zzae;
    public final boolean zzaf;
    public final String zzag;
    public final boolean zzah;
    public final int zzb;
    public final List<String> zzc;
    public final List<String> zzd;
    public final int zze;
    public final List<String> zzf;
    public final List<String> zzg;
    public final List<String> zzh;
    public final List<String> zzi;
    public final String zzj;
    public final String zzk;
    public final zzbyh zzl;
    public final List<String> zzm;
    public final List<String> zzn;
    public final List<String> zzo;
    public final int zzp;
    public final List<zzest> zzq;
    public final zzesx zzr;
    public final List<String> zzs;
    public final List<zzest> zzt;
    public final JSONObject zzu;
    public final String zzv;
    public final String zzw;
    public final String zzx;
    public final String zzy;
    public final zzbzr zzz;

    /* JADX WARN: Code duplicated, block: B:195:0x0521 A[PHI: r65 r67
      0x0521: PHI (r65v69 java.util.List<java.lang.String>) = 
      (r65v4 java.util.List<java.lang.String>)
      (r65v5 java.util.List<java.lang.String>)
      (r65v6 java.util.List<java.lang.String>)
      (r65v7 java.util.List<java.lang.String>)
      (r65v8 java.util.List<java.lang.String>)
      (r65v9 java.util.List<java.lang.String>)
      (r65v10 java.util.List<java.lang.String>)
      (r65v11 java.util.List<java.lang.String>)
      (r65v12 java.util.List<java.lang.String>)
      (r65v13 java.util.List<java.lang.String>)
      (r65v14 java.util.List<java.lang.String>)
      (r65v15 java.util.List<java.lang.String>)
      (r65v16 java.util.List<java.lang.String>)
      (r65v17 java.util.List<java.lang.String>)
      (r65v18 java.util.List<java.lang.String>)
      (r65v19 java.util.List<java.lang.String>)
      (r65v20 java.util.List<java.lang.String>)
      (r65v21 java.util.List<java.lang.String>)
      (r65v22 java.util.List<java.lang.String>)
      (r65v23 java.util.List<java.lang.String>)
      (r65v24 java.util.List<java.lang.String>)
      (r65v25 java.util.List<java.lang.String>)
      (r65v26 java.util.List<java.lang.String>)
      (r65v27 java.util.List<java.lang.String>)
      (r65v28 java.util.List<java.lang.String>)
      (r65v29 java.util.List<java.lang.String>)
      (r65v30 java.util.List<java.lang.String>)
      (r65v31 java.util.List<java.lang.String>)
      (r65v32 java.util.List<java.lang.String>)
      (r65v33 java.util.List<java.lang.String>)
      (r65v34 java.util.List<java.lang.String>)
      (r65v35 java.util.List<java.lang.String>)
      (r65v36 java.util.List<java.lang.String>)
      (r65v37 java.util.List<java.lang.String>)
      (r65v38 java.util.List<java.lang.String>)
      (r65v39 java.util.List<java.lang.String>)
      (r65v40 java.util.List<java.lang.String>)
      (r65v41 java.util.List<java.lang.String>)
      (r65v42 java.util.List<java.lang.String>)
      (r65v43 java.util.List<java.lang.String>)
      (r65v44 java.util.List<java.lang.String>)
      (r65v45 java.util.List<java.lang.String>)
      (r65v46 java.util.List<java.lang.String>)
      (r65v47 java.util.List<java.lang.String>)
      (r65v48 java.util.List<java.lang.String>)
      (r65v49 java.util.List<java.lang.String>)
      (r65v50 java.util.List<java.lang.String>)
      (r65v51 java.util.List<java.lang.String>)
      (r65v52 java.util.List<java.lang.String>)
      (r65v53 java.util.List<java.lang.String>)
      (r65v54 java.util.List<java.lang.String>)
      (r65v55 java.util.List<java.lang.String>)
      (r65v56 java.util.List<java.lang.String>)
      (r65v57 java.util.List<java.lang.String>)
      (r65v58 java.util.List<java.lang.String>)
      (r65v59 java.util.List<java.lang.String>)
      (r65v60 java.util.List<java.lang.String>)
      (r65v61 java.util.List<java.lang.String>)
      (r65v62 java.util.List<java.lang.String>)
      (r65v63 java.util.List<java.lang.String>)
      (r65v64 java.util.List<java.lang.String>)
      (r65v70 java.util.List<java.lang.String>)
     binds: [B:193:0x051c, B:190:0x050b, B:187:0x04fa, B:184:0x04e9, B:181:0x04d8, B:178:0x04c7, B:175:0x04b5, B:172:0x04a3, B:169:0x0491, B:166:0x047f, B:163:0x046d, B:160:0x045b, B:157:0x0449, B:154:0x0437, B:151:0x0425, B:148:0x0413, B:145:0x0401, B:142:0x03f0, B:139:0x03de, B:136:0x03cc, B:133:0x03ba, B:130:0x03a8, B:127:0x0396, B:124:0x0384, B:121:0x0373, B:118:0x0361, B:115:0x0350, B:112:0x033e, B:109:0x032c, B:106:0x031a, B:103:0x0308, B:100:0x02f6, B:97:0x02e4, B:94:0x02d2, B:91:0x02c0, B:88:0x02ae, B:85:0x029c, B:82:0x028a, B:79:0x0278, B:76:0x0266, B:73:0x0254, B:70:0x0242, B:67:0x0231, B:64:0x021f, B:61:0x020d, B:58:0x01fb, B:55:0x01ea, B:52:0x01d8, B:49:0x01c7, B:46:0x01b5, B:43:0x01a3, B:40:0x0191, B:37:0x017f, B:34:0x016e, B:31:0x015c, B:28:0x014a, B:25:0x0138, B:22:0x0127, B:19:0x0115, B:16:0x0103, B:13:0x00f1, B:11:0x00df] A[DONT_GENERATE, DONT_INLINE]
      0x0521: PHI (r67v63 java.util.List<java.lang.String>) = 
      (r67v1 java.util.List<java.lang.String>)
      (r67v2 java.util.List<java.lang.String>)
      (r67v3 java.util.List<java.lang.String>)
      (r67v4 java.util.List<java.lang.String>)
      (r67v5 java.util.List<java.lang.String>)
      (r67v6 java.util.List<java.lang.String>)
      (r67v7 java.util.List<java.lang.String>)
      (r67v8 java.util.List<java.lang.String>)
      (r67v9 java.util.List<java.lang.String>)
      (r67v10 java.util.List<java.lang.String>)
      (r67v11 java.util.List<java.lang.String>)
      (r67v12 java.util.List<java.lang.String>)
      (r67v13 java.util.List<java.lang.String>)
      (r67v14 java.util.List<java.lang.String>)
      (r67v15 java.util.List<java.lang.String>)
      (r67v16 java.util.List<java.lang.String>)
      (r67v17 java.util.List<java.lang.String>)
      (r67v18 java.util.List<java.lang.String>)
      (r67v19 java.util.List<java.lang.String>)
      (r67v20 java.util.List<java.lang.String>)
      (r67v21 java.util.List<java.lang.String>)
      (r67v22 java.util.List<java.lang.String>)
      (r67v23 java.util.List<java.lang.String>)
      (r67v24 java.util.List<java.lang.String>)
      (r67v25 java.util.List<java.lang.String>)
      (r67v26 java.util.List<java.lang.String>)
      (r67v27 java.util.List<java.lang.String>)
      (r67v28 java.util.List<java.lang.String>)
      (r67v29 java.util.List<java.lang.String>)
      (r67v30 java.util.List<java.lang.String>)
      (r67v31 java.util.List<java.lang.String>)
      (r67v32 java.util.List<java.lang.String>)
      (r67v33 java.util.List<java.lang.String>)
      (r67v34 java.util.List<java.lang.String>)
      (r67v35 java.util.List<java.lang.String>)
      (r67v36 java.util.List<java.lang.String>)
      (r67v37 java.util.List<java.lang.String>)
      (r67v38 java.util.List<java.lang.String>)
      (r67v39 java.util.List<java.lang.String>)
      (r67v40 java.util.List<java.lang.String>)
      (r67v41 java.util.List<java.lang.String>)
      (r67v42 java.util.List<java.lang.String>)
      (r67v43 java.util.List<java.lang.String>)
      (r67v44 java.util.List<java.lang.String>)
      (r67v45 java.util.List<java.lang.String>)
      (r67v46 java.util.List<java.lang.String>)
      (r67v47 java.util.List<java.lang.String>)
      (r67v48 java.util.List<java.lang.String>)
      (r67v49 java.util.List<java.lang.String>)
      (r67v50 java.util.List<java.lang.String>)
      (r67v51 java.util.List<java.lang.String>)
      (r67v52 java.util.List<java.lang.String>)
      (r67v53 java.util.List<java.lang.String>)
      (r67v54 java.util.List<java.lang.String>)
      (r67v55 java.util.List<java.lang.String>)
      (r67v56 java.util.List<java.lang.String>)
      (r67v57 java.util.List<java.lang.String>)
      (r67v58 java.util.List<java.lang.String>)
      (r67v59 java.util.List<java.lang.String>)
      (r67v60 java.util.List<java.lang.String>)
      (r67v61 java.util.List<java.lang.String>)
      (r67v64 java.util.List<java.lang.String>)
     binds: [B:193:0x051c, B:190:0x050b, B:187:0x04fa, B:184:0x04e9, B:181:0x04d8, B:178:0x04c7, B:175:0x04b5, B:172:0x04a3, B:169:0x0491, B:166:0x047f, B:163:0x046d, B:160:0x045b, B:157:0x0449, B:154:0x0437, B:151:0x0425, B:148:0x0413, B:145:0x0401, B:142:0x03f0, B:139:0x03de, B:136:0x03cc, B:133:0x03ba, B:130:0x03a8, B:127:0x0396, B:124:0x0384, B:121:0x0373, B:118:0x0361, B:115:0x0350, B:112:0x033e, B:109:0x032c, B:106:0x031a, B:103:0x0308, B:100:0x02f6, B:97:0x02e4, B:94:0x02d2, B:91:0x02c0, B:88:0x02ae, B:85:0x029c, B:82:0x028a, B:79:0x0278, B:76:0x0266, B:73:0x0254, B:70:0x0242, B:67:0x0231, B:64:0x021f, B:61:0x020d, B:58:0x01fb, B:55:0x01ea, B:52:0x01d8, B:49:0x01c7, B:46:0x01b5, B:43:0x01a3, B:40:0x0191, B:37:0x017f, B:34:0x016e, B:31:0x015c, B:28:0x014a, B:25:0x0138, B:22:0x0127, B:19:0x0115, B:16:0x0103, B:13:0x00f1, B:11:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    zzess(JsonReader jsonReader) throws IllegalStateException, JSONException, IOException, NumberFormatException {
        List<String> list;
        List<String> listZzb;
        byte b;
        List<String> listEmptyList = Collections.emptyList();
        List<String> listEmptyList2 = Collections.emptyList();
        List<String> listEmptyList3 = Collections.emptyList();
        List<String> listEmptyList4 = Collections.emptyList();
        List<String> listEmptyList5 = Collections.emptyList();
        Collections.emptyList();
        List<String> listEmptyList6 = Collections.emptyList();
        List<String> listEmptyList7 = Collections.emptyList();
        List<String> listEmptyList8 = Collections.emptyList();
        List<String> listEmptyList9 = Collections.emptyList();
        List<String> listEmptyList10 = Collections.emptyList();
        List<zzest> listEmptyList11 = Collections.emptyList();
        List<String> listEmptyList12 = Collections.emptyList();
        List<zzest> listEmptyList13 = Collections.emptyList();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        jsonReader.beginObject();
        zzesx zzesxVar = null;
        List<zzest> listZza = listEmptyList11;
        JSONObject jSONObjectZzc = jSONObject3;
        JSONObject jSONObjectZzc2 = jSONObject4;
        JSONObject jSONObjectZzc3 = jSONObject5;
        JSONObject jSONObjectZzc4 = jSONObject6;
        zzbzr zzbzrVarZza = null;
        zzbvs zzbvsVarZza = null;
        zzazz zzazzVarZza = null;
        String strNextString = null;
        String strNextString2 = "";
        String strNextString3 = strNextString2;
        String strNextString4 = strNextString3;
        String strNextString5 = strNextString4;
        String string = strNextString5;
        String strNextString6 = string;
        String strNextString7 = strNextString6;
        String strNextString8 = strNextString7;
        String strNextString9 = strNextString8;
        String strNextString10 = strNextString9;
        String strNextString11 = strNextString10;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        boolean zNextBoolean3 = false;
        boolean zNextBoolean4 = false;
        boolean zNextBoolean5 = false;
        boolean zNextBoolean6 = false;
        boolean zNextBoolean7 = false;
        int iZzc = -1;
        int iNextInt2 = 0;
        boolean zNextBoolean8 = false;
        boolean zNextBoolean9 = false;
        boolean zNextBoolean10 = false;
        int iNextInt3 = 0;
        int iNextInt4 = -1;
        boolean zNextBoolean11 = false;
        boolean zNextBoolean12 = true;
        boolean zNextBoolean13 = false;
        boolean zNextBoolean14 = false;
        boolean zNextBoolean15 = false;
        boolean zNextBoolean16 = false;
        List<String> listZzb2 = listEmptyList12;
        List<zzest> listZza2 = listEmptyList13;
        JSONObject jSONObjectZzc5 = jSONObject;
        JSONObject jSONObjectZzc6 = jSONObject2;
        zzbyh zzbyhVarZza = null;
        String strNextString12 = strNextString11;
        int iZzb = 0;
        int iZza = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            String str = strNextName == null ? "" : strNextName;
            switch (str.hashCode()) {
                case -1980587809:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("debug_signals")) {
                        b = -1;
                    } else {
                        b = Ascii.FS;
                    }
                    break;
                case -1965512151:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("omid_settings")) {
                        b = -1;
                    } else {
                        b = 41;
                    }
                    break;
                case -1812055556:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("play_prewarm_options")) {
                        b = -1;
                    } else {
                        b = 49;
                    }
                    break;
                case -1662989631:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("is_interscroller")) {
                        b = -1;
                    } else {
                        b = 53;
                    }
                    break;
                case -1620470467:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("backend_query_id")) {
                        b = -1;
                    } else {
                        b = 47;
                    }
                    break;
                case -1440104884:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("is_custom_close_blocked")) {
                        b = -1;
                    } else {
                        b = 35;
                    }
                    break;
                case -1439500848:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("orientation")) {
                        b = -1;
                    } else {
                        b = 37;
                    }
                    break;
                case -1428969291:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("enable_omid")) {
                        b = -1;
                    } else {
                        b = 39;
                    }
                    break;
                case -1403779768:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("showable_impression_type")) {
                        b = -1;
                    } else {
                        b = 44;
                    }
                    break;
                case -1375413093:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("ad_cover")) {
                        b = -1;
                    } else {
                        b = 54;
                    }
                    break;
                case -1360811658:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("ad_sizes")) {
                        b = -1;
                    } else {
                        b = 19;
                    }
                    break;
                case -1306015996:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("adapters")) {
                        b = -1;
                    } else {
                        b = Ascii.DC4;
                    }
                    break;
                case -1303332046:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("test_mode_enabled")) {
                        b = -1;
                    } else {
                        b = 34;
                    }
                    break;
                case -1289032093:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("extras")) {
                        b = -1;
                    } else {
                        b = Ascii.GS;
                    }
                    break;
                case -1240082064:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("ad_event_value")) {
                        b = -1;
                    } else {
                        b = 51;
                    }
                    break;
                case -1234181075:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("allow_pub_rendered_attribution")) {
                        b = -1;
                    } else {
                        b = Ascii.RS;
                    }
                    break;
                case -1168140544:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("presentation_error_urls")) {
                        b = -1;
                    } else {
                        b = Ascii.SO;
                    }
                    break;
                case -1152230954:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("ad_type")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case -1146534047:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("is_scroll_aware")) {
                        b = -1;
                    } else {
                        b = 43;
                    }
                    break;
                case -1115838944:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("fill_urls")) {
                        b = -1;
                    } else {
                        b = Ascii.CR;
                    }
                    break;
                case -1081936678:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("allocation_id")) {
                        b = -1;
                    } else {
                        b = Ascii.NAK;
                    }
                    break;
                case -1078050970:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("video_complete_urls")) {
                        b = -1;
                    } else {
                        b = 9;
                    }
                    break;
                case -1051269058:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("active_view")) {
                        b = -1;
                    } else {
                        b = Ascii.EM;
                    }
                    break;
                case -982608540:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("valid_from_timestamp")) {
                        b = -1;
                    } else {
                        b = Ascii.VT;
                    }
                    break;
                case -776859333:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_CLICK_URLS)) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case -544216775:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("safe_browsing")) {
                        b = -1;
                    } else {
                        b = Ascii.SUB;
                    }
                    break;
                case -437057161:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("imp_urls")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case -404433734:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("rtb_native_required_assets")) {
                        b = -1;
                    } else {
                        b = 57;
                    }
                    break;
                case -404326515:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("render_timeout_ms")) {
                        b = -1;
                    } else {
                        b = 38;
                    }
                    break;
                case -397704715:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("ad_close_time_ms")) {
                        b = -1;
                    } else {
                        b = 45;
                    }
                    break;
                case -388807511:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("content_url")) {
                        b = -1;
                    } else {
                        b = 59;
                    }
                    break;
                case -369773488:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("is_close_button_enabled")) {
                        b = -1;
                    } else {
                        b = 50;
                    }
                    break;
                case -213449460:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("force_disable_hardware_acceleration")) {
                        b = -1;
                    } else {
                        b = 60;
                    }
                    break;
                case -213424028:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("watermark")) {
                        b = -1;
                    } else {
                        b = 46;
                    }
                    break;
                case -180214626:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("native_required_asset_viewability")) {
                        b = -1;
                    } else {
                        b = 58;
                    }
                    break;
                case -154616268:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("is_offline_ad")) {
                        b = -1;
                    } else {
                        b = 56;
                    }
                    break;
                case -29338502:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("allow_custom_click_gesture")) {
                        b = -1;
                    } else {
                        b = 32;
                    }
                    break;
                case 3107:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("ad")) {
                        b = -1;
                    } else {
                        b = Ascii.DC2;
                    }
                    break;
                case 3355:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("id")) {
                        b = -1;
                    } else {
                        b = Ascii.ETB;
                    }
                    break;
                case 3076010:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("data")) {
                        b = -1;
                    } else {
                        b = Ascii.SYN;
                    }
                    break;
                case 63195984:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("render_test_label")) {
                        b = -1;
                    } else {
                        b = 33;
                    }
                    break;
                case 107433883:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("qdata")) {
                        b = -1;
                    } else {
                        b = Ascii.CAN;
                    }
                    break;
                case 230323073:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("ad_load_urls")) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                case 418392395:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("is_closable_area_disabled")) {
                        b = -1;
                    } else {
                        b = 36;
                    }
                    break;
                case 549176928:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("presentation_error_timeout_ms")) {
                        b = -1;
                    } else {
                        b = Ascii.DLE;
                    }
                    break;
                case 597473788:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("debug_dialog_string")) {
                        b = -1;
                    } else {
                        b = Ascii.ESC;
                    }
                    break;
                case 673261304:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("reward_granted_urls")) {
                        b = -1;
                    } else {
                        b = 7;
                    }
                    break;
                case 754887508:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("container_sizes")) {
                        b = -1;
                    } else {
                        b = 17;
                    }
                    break;
                case 791122864:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("impression_type")) {
                        b = -1;
                    } else {
                        b = 5;
                    }
                    break;
                case 1010584092:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER)) {
                        b = -1;
                    } else {
                        b = 10;
                    }
                    break;
                case 1100650276:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("rewards")) {
                        b = -1;
                    } else {
                        b = Ascii.FF;
                    }
                    break;
                case 1321720943:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("allow_pub_owned_ad_view")) {
                        b = -1;
                    } else {
                        b = Ascii.US;
                    }
                    break;
                case 1637553475:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("bid_response")) {
                        b = -1;
                    } else {
                        b = 40;
                    }
                    break;
                case 1638957285:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("video_start_urls")) {
                        b = -1;
                    } else {
                        b = 6;
                    }
                    break;
                case 1686319423:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("ad_network_class_name")) {
                        b = -1;
                    } else {
                        b = 55;
                    }
                    break;
                case 1688341040:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("video_reward_urls")) {
                        b = -1;
                    } else {
                        b = 8;
                    }
                    break;
                case 1799285870:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("use_third_party_container_height")) {
                        b = -1;
                    } else {
                        b = 48;
                    }
                    break;
                case 1839650832:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("renderers")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case 1875425491:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("is_analytics_logging_enabled")) {
                        b = -1;
                    } else {
                        b = 42;
                    }
                    break;
                case 2068142375:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    if (!str.equals("rule_line_external_id")) {
                        b = -1;
                    } else {
                        b = 52;
                    }
                    break;
                case 2072888499:
                    listZzb = listEmptyList10;
                    list = listEmptyList9;
                    if (!str.equals("manual_tracking_urls")) {
                        b = -1;
                    } else {
                        b = Ascii.SI;
                    }
                    break;
                default:
                    list = listEmptyList9;
                    listZzb = listEmptyList10;
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    listEmptyList = com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 1:
                    iZza = zza(jsonReader.nextString());
                    listEmptyList9 = list;
                    break;
                case 2:
                    listEmptyList2 = com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 3:
                    listEmptyList3 = com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 4:
                    listEmptyList4 = com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 5:
                    iZzb = zzb(jsonReader.nextInt());
                    listEmptyList9 = list;
                    break;
                case 6:
                    listEmptyList5 = com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 7:
                    com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 8:
                    listEmptyList6 = com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 9:
                    listEmptyList7 = com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 10:
                    strNextString12 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 11:
                    strNextString2 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 12:
                    zzbyhVarZza = zzbyh.zza(com.google.android.gms.ads.internal.util.zzbv.zzd(jsonReader));
                    listEmptyList9 = list;
                    break;
                case 13:
                    listEmptyList8 = com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 14:
                    listEmptyList9 = com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    break;
                case 15:
                    listZzb = com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 16:
                    iNextInt = jsonReader.nextInt();
                    listEmptyList9 = list;
                    break;
                case 17:
                    listZza = zzest.zza(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 18:
                    zzesxVar = new zzesx(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 19:
                    listZza2 = zzest.zza(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 20:
                    listZzb2 = com.google.android.gms.ads.internal.util.zzbv.zzb(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 21:
                    strNextString3 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 22:
                    jSONObjectZzc5 = com.google.android.gms.ads.internal.util.zzbv.zzc(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 23:
                    strNextString4 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 24:
                    strNextString5 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 25:
                    string = com.google.android.gms.ads.internal.util.zzbv.zzc(jsonReader).toString();
                    listEmptyList9 = list;
                    break;
                case 26:
                    zzbzrVarZza = zzbzr.zza(com.google.android.gms.ads.internal.util.zzbv.zzc(jsonReader));
                    listEmptyList9 = list;
                    break;
                case 27:
                    strNextString6 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 28:
                    jSONObjectZzc6 = com.google.android.gms.ads.internal.util.zzbv.zzc(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 29:
                    jSONObjectZzc = com.google.android.gms.ads.internal.util.zzbv.zzc(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 30:
                    zNextBoolean = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 31:
                    zNextBoolean2 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 32:
                    zNextBoolean3 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 33:
                    zNextBoolean4 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 34:
                    zNextBoolean5 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 35:
                    zNextBoolean6 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 36:
                    zNextBoolean7 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 37:
                    iZzc = zzc(jsonReader.nextString());
                    listEmptyList9 = list;
                    break;
                case 38:
                    iNextInt2 = jsonReader.nextInt();
                    listEmptyList9 = list;
                    break;
                case 39:
                    zNextBoolean8 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 40:
                    strNextString7 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 41:
                    jSONObjectZzc2 = com.google.android.gms.ads.internal.util.zzbv.zzc(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 42:
                    zNextBoolean9 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 43:
                    zNextBoolean10 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 44:
                    iNextInt3 = jsonReader.nextInt();
                    listEmptyList9 = list;
                    break;
                case 45:
                    iNextInt4 = jsonReader.nextInt();
                    listEmptyList9 = list;
                    break;
                case 46:
                    strNextString8 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 47:
                    strNextString9 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 48:
                    zNextBoolean11 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 49:
                    zzbvsVarZza = zzbvs.zza(com.google.android.gms.ads.internal.util.zzbv.zzc(jsonReader));
                    listEmptyList9 = list;
                    break;
                case 50:
                    zNextBoolean12 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 51:
                    zzazzVarZza = zzazz.zza(com.google.android.gms.ads.internal.util.zzbv.zzc(jsonReader));
                    listEmptyList9 = list;
                    break;
                case 52:
                    strNextString10 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 53:
                    zNextBoolean13 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 54:
                    jSONObjectZzc3 = com.google.android.gms.ads.internal.util.zzbv.zzc(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 55:
                    strNextString11 = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 56:
                    zNextBoolean14 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 57:
                    jSONObjectZzc4 = com.google.android.gms.ads.internal.util.zzbv.zzc(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 58:
                    zNextBoolean15 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                case 59:
                    strNextString = jsonReader.nextString();
                    listEmptyList9 = list;
                    break;
                case 60:
                    zNextBoolean16 = jsonReader.nextBoolean();
                    listEmptyList9 = list;
                    break;
                default:
                    jsonReader.skipValue();
                    listEmptyList9 = list;
                    break;
            }
            listEmptyList10 = listZzb;
        }
        jsonReader.endObject();
        this.zza = listEmptyList;
        this.zzb = iZza;
        this.zzc = listEmptyList2;
        this.zzd = listEmptyList3;
        this.zzf = listEmptyList4;
        this.zze = iZzb;
        this.zzg = listEmptyList5;
        this.zzh = listEmptyList6;
        this.zzi = listEmptyList7;
        this.zzj = strNextString12;
        this.zzk = strNextString2;
        this.zzl = zzbyhVarZza;
        this.zzm = listEmptyList8;
        this.zzn = listEmptyList9;
        this.zzo = listEmptyList10;
        this.zzp = iNextInt;
        this.zzq = listZza;
        this.zzr = zzesxVar;
        this.zzs = listZzb2;
        this.zzt = listZza2;
        this.zzv = strNextString3;
        this.zzu = jSONObjectZzc5;
        this.zzw = strNextString4;
        this.zzx = strNextString5;
        this.zzy = string;
        this.zzz = zzbzrVarZza;
        this.zzA = strNextString6;
        this.zzB = jSONObjectZzc6;
        this.zzC = jSONObjectZzc;
        this.zzE = zNextBoolean;
        this.zzF = zNextBoolean2;
        this.zzG = zNextBoolean3;
        this.zzH = zNextBoolean4;
        this.zzI = zNextBoolean5;
        this.zzJ = zNextBoolean6;
        this.zzK = zNextBoolean7;
        this.zzL = iZzc;
        this.zzM = iNextInt2;
        this.zzN = zNextBoolean8;
        this.zzO = strNextString7;
        this.zzP = new zzetn(jSONObjectZzc2);
        this.zzQ = zNextBoolean9;
        this.zzR = zNextBoolean10;
        this.zzS = iNextInt3;
        this.zzT = strNextString8;
        this.zzU = iNextInt4;
        this.zzV = strNextString9;
        this.zzW = zNextBoolean11;
        this.zzX = zzbvsVarZza;
        this.zzY = zNextBoolean12;
        this.zzZ = zzazzVarZza;
        this.zzaa = strNextString10;
        this.zzab = zNextBoolean13;
        this.zzac = jSONObjectZzc3;
        this.zzD = strNextString11;
        this.zzad = zNextBoolean14;
        this.zzae = jSONObjectZzc4;
        this.zzaf = zNextBoolean15;
        this.zzag = strNextString;
        this.zzah = zNextBoolean16;
    }

    private static int zza(String str) {
        if ("banner".equals(str)) {
            return 1;
        }
        if (IronSourceConstants.AD_UNIT_IS_MEDIATION_STATE.equals(str)) {
            return 2;
        }
        if ("native_express".equals(str)) {
            return 3;
        }
        if (TapjoyConstants.TJC_PLUGIN_NATIVE.equals(str)) {
            return 4;
        }
        if ("rewarded".equals(str)) {
            return 5;
        }
        if ("app_open_ad".equals(str)) {
            return 6;
        }
        return "rewarded_interstitial".equals(str) ? 7 : 0;
    }

    private static int zzb(int i) {
        if (i == 0 || i == 1) {
            return i;
        }
        return 0;
    }

    private static final int zzc(String str) {
        if ("landscape".equalsIgnoreCase(str)) {
            return 6;
        }
        return "portrait".equalsIgnoreCase(str) ? 7 : -1;
    }
}
