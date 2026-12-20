package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C04238o {
    public static AtomicInteger A00;
    public static byte[] A01;
    public static String[] A02 = {"TEIgz1GSUxi0w6HxI", "WqDufwBE7AlvD41n6qdN4YbCXU2LtDad", "95AkSvnB6didgYS0", "q9Pm9O4XheyxpjJIaV85netzFUNpUTJ1", "laKi0sQOm1cRNFPmXQKezZzTFfBBOlTJ", "R9By8R7rHrFXxi8d0eZrOpOQKJFwFXXr", "DNKj97yZe49oXEmfRz7aINNiwqbkjDQZ", "HsAQREGxpVIGFVt11mTJ2r8ajNtMZb1h"};
    public static final Object A03;
    public static final String A04;
    public static final Map<String, Integer> A05;
    public static final Set<String> A06;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 124);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A01 = new byte[]{7, 95, 83, 55, 1, Ascii.FS, 3, 48, Ascii.FS, 6, Ascii.GS, 7, Ascii.SYN, 1, 73, 83, 63, Ascii.GS, Ascii.DC2, 91, 8, 92, Ascii.CAN, Ascii.EM, Ascii.DLE, Ascii.EM, 8, Ascii.EM, 92, Ascii.CAN, Ascii.EM, Ascii.RS, 9, Ascii.ESC, 92, Ascii.EM, 10, Ascii.EM, Ascii.DC2, 8, Ascii.SI, 92, Ascii.SUB, Ascii.NAK, Ascii.DLE, Ascii.EM, 82, Ascii.SO, 44, 35, 106, 57, 109, 41, 40, 33, 40, 57, 40, 109, 43, 36, 33, 40, 108, 119, 118, 113, 102, 116, 108, 99, 97, 118, 117, 42, Ascii.EM, 10, 1, Ascii.ESC, 44, 0, Ascii.SUB, 1, Ascii.ESC, 41, 45, 46, Ascii.SUB, Ascii.VT, 6, 10, 1, Ascii.FF, 10, 33, 10, Ascii.ESC, Ascii.CAN, 0, Ascii.GS, 4, Ascii.US, 58, 61, 40, 42, 111, 43, 42, 45, 58, 40, 111, 42, 57, 42, 33, 59, 60, 111, 41, 38, 35, 42, 97, 69, 9, 38, 35, 42, 111, 60, 38, 53, 42, 117, 111, 111, 87, 85, 76, 76, 89, 88, Ascii.FS, 89, 74, 89, 82, 72, 79, Ascii.DC2, 40, Ascii.DLE, Ascii.DC2, Ascii.VT, Ascii.VT, Ascii.DC2, Ascii.NAK, Ascii.FS, 91, Ascii.CAN, Ascii.DC4, 9, 9, Ascii.SO, Ascii.VT, Ascii.SI, Ascii.RS, Ascii.US, 91, Ascii.US, Ascii.RS, Ascii.EM, Ascii.SO, Ascii.FS, 91, Ascii.RS, Ascii.CR, Ascii.RS, Ascii.NAK, Ascii.SI, 91, Ascii.ETB, Ascii.DC2, Ascii.NAK, Ascii.RS, 85, 98, 68, 79, 95, 88, 81, Ascii.SYN, 66, 89, Ascii.SYN, 67, 70, 82, 87, 66, 83, Ascii.SYN, 67, 88, 68, 83, 85, 89, 68, 82, 83, 82, Ascii.SYN, 82, 83, 84, 67, 81, 122, 89, 81, 115, SignedBytes.MAX_POWER_OF_TWO, 83, 88, 66, Ascii.CAN, Ascii.SYN, 87, 82, 82, 95, 88, 81, Ascii.SYN, 66, 89, Ascii.SYN, 121, 88, 81, 89, 95, 88, 81, 115, SignedBytes.MAX_POWER_OF_TWO, 83, 88, 66, Ascii.CAN, 58, 17, 0, 8, Ascii.NAK, 6, 19, 19, 2, 10, Ascii.ETB, 19, 88, 93, 72, 93, 127, 126, 68, 119, 116, 124, 124, 114, 117, 124, 43, 42, 45, 58, 40, 35, 32, 40, 60, 91, 84, 83, 84, 78, 85, 88, 89, Ascii.GS, 88, 75, 88, 83, 73, Ascii.GS, 78, 85, 82, 72, 81, 89, Ascii.GS, 83, 82, 73, Ascii.GS, 95, 88, Ascii.GS, 72, 77, 89, 92, 73, 88, 89, Ascii.GS, 73, 82, Ascii.GS, 114, 83, 90, 82, 84, 83, 90, 120, 75, 88, 83, 73, 19, 107, 102, 126, 104, 126, 126, 100, 98, 99, 82, 100, 105, 72, 94, 72, 72, 82, 84, 85, 100, 79, 82, 86, 94, 105, 113, 115, 106, 106, 127, 126, 95, 108, 127, 116, 110, 105, 58, 39, 58, 49, 55, 32, 54, 59, 50, 39, 75, 77, 90, 76, 65, 72, 93, 103, 91, 87, 92, 93, 119, 106, 110, 102, 85, 88, 81, 68};
    }

    static {
        A06();
        A04 = C04238o.class.getName();
        A03 = new Object();
        A06 = Collections.synchronizedSet(new HashSet());
        A05 = Collections.synchronizedMap(new HashMap());
        A00 = new AtomicInteger();
    }

    public static int A00(Context context) {
        return context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), context), 0).getInt(A02(75, 10, 19), 0) - A06.size();
    }

    public static C04258q A01(String str, C8J c8j, Map<String, String> map) {
        C04258q c04258q = null;
        try {
            c04258q = new C04258q(c8j.A07().A01(), c8j.A07().A02(), new C04118a(str, map, true).A02());
            A0B(c04258q, c8j);
            return c04258q;
        } catch (Exception unused) {
            return c04258q;
        }
    }

    public static JSONArray A03(C8J c8j) {
        return A04(c8j, -1);
    }

    public static JSONArray A04(C8J c8j, int i) {
        InterfaceC04208l interfaceC04208lA06;
        JSONArray jSONArray = new JSONArray();
        synchronized (A03) {
            FileInputStream fileInputStreamOpenFileInput = null;
            InputStreamReader inputStreamReader = null;
            BufferedReader bufferedReader = null;
            try {
                try {
                    if (new File(c8j.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c8j)).exists()) {
                        fileInputStreamOpenFileInput = c8j.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c8j));
                        inputStreamReader = new InputStreamReader(fileInputStreamOpenFileInput);
                        bufferedReader = new BufferedReader(inputStreamReader);
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null || i == 0) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(line);
                            if (!jSONObject.has(A02(260, 7, 27))) {
                                jSONObject.put(A02(260, 7, 27), String.valueOf(0));
                            }
                            String string = jSONObject.getString(A02(343, 2, 126));
                            if (!A06.contains(string)) {
                                int attempt = jSONObject.getInt(A02(260, 7, 27));
                                if (A05.containsKey(string)) {
                                    jSONObject.put(A02(260, 7, 27), String.valueOf(A05.get(string)));
                                } else {
                                    A0E(string, attempt);
                                }
                                jSONArray.put(jSONObject);
                                if (i > 0) {
                                    i--;
                                }
                            }
                        }
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e) {
                            e = e;
                            interfaceC04208lA06 = c8j.A06();
                            interfaceC04208lA06.A3P(e);
                        }
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                } catch (IOException | JSONException e2) {
                    c8j.A06().A3P(e2);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            e = e3;
                            interfaceC04208lA06 = c8j.A06();
                            interfaceC04208lA06.A3P(e);
                        }
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e4) {
                        c8j.A06().A3P(e4);
                        throw th;
                    }
                }
                if (0 != 0) {
                    inputStreamReader.close();
                }
                if (0 != 0) {
                    fileInputStreamOpenFileInput.close();
                }
                throw th;
            }
        }
        return jSONArray;
    }

    public static JSONObject A05(C04258q c04258q) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(A02(343, 2, 126), UUID.randomUUID().toString());
        jSONObject.put(A02(406, 4, 93), c04258q.A03());
        jSONObject.put(A02(402, 4, 127), C0749Ly.A02(c04258q.A01()));
        jSONObject.put(A02(355, 12, 71), C0749Ly.A02(c04258q.A00()));
        jSONObject.put(A02(345, 10, 113), c04258q.A02());
        jSONObject.put(A02(267, 4, 64), c04258q.A04() != null ? new JSONObject(c04258q.A04()) : new JSONObject());
        jSONObject.put(A02(260, 7, 27), String.valueOf(0));
        return jSONObject;
    }

    public static void A07(Context context) {
        synchronized (A03) {
            File file = new File(context.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), context));
            if (file.exists()) {
                file.delete();
            }
            A09(context, 0);
            A06.clear();
            A05.clear();
        }
    }

    public static void A08(Context context) {
        A09(context, context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), context), 0).getInt(A02(75, 10, 19), 0) + 1);
    }

    public static void A09(Context context, int i) {
        int i2 = 0;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), context), 0).edit();
        if (i >= 0) {
            i2 = i;
        }
        editorEdit.putInt(A02(75, 10, 19), i2).apply();
    }

    public static void A0A(C8J c8j, String str) {
        File file = new File(c8j.getFilesDir(), str);
        if (file.exists() && !file.delete()) {
            c8j.A06().A3P(new RuntimeException(A02(47, 18, 49)));
        }
    }

    public static void A0B(C04258q c04258q, C8J c8j) {
        if (c04258q != null && c8j != null) {
            synchronized (A03) {
                try {
                    String processSpecificName = ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c8j);
                    File file = new File(c8j.getFilesDir(), processSpecificName);
                    if (file.exists()) {
                        int iA07 = JF.A07(c8j);
                        long fileSize = file.length();
                        if (iA07 > 0 && fileSize > iA07) {
                            boolean zDelete = file.delete();
                            A09(c8j, 0);
                            A06.clear();
                            A05.clear();
                            if (zDelete) {
                                Map<String, String> mapA4R = c8j.A02().A4R();
                                mapA4R.put(A02(383, 7, 62), A02(271, 10, 103));
                                mapA4R.put(A02(390, 12, 68), String.valueOf(IronSourceConstants.IS_CAP_SESSION));
                                A01(A02(102, 36, 51) + fileSize + A02(1, 15, 15) + A00.getAndIncrement(), c8j, mapA4R);
                                return;
                            }
                            Log.e(A02(85, 17, 19), A02(16, 31, 0));
                        }
                    }
                    JSONObject jSONObjectA05 = A05(c04258q);
                    FileOutputStream fileOutputStreamOpenFileOutput = c8j.openFileOutput(processSpecificName, 32768);
                    String line = jSONObjectA05.toString() + A02(0, 1, 113);
                    fileOutputStreamOpenFileOutput.write(line.getBytes());
                    fileOutputStreamOpenFileOutput.close();
                    A08(c8j);
                } catch (Exception e) {
                    c8j.A06().A3P(e);
                }
            }
        }
    }

    public static void A0C(String str) {
        A05.remove(str);
        A06.add(str);
    }

    public static void A0D(String str) {
        Integer num = A05.get(str);
        if (num == null) {
            if (BuildConfigApi.isDebug()) {
                Log.e(A04, A02(PsExtractor.PRIVATE_STREAM_1, 66, 74));
            }
            num = 0;
        } else {
            A05.remove(str);
        }
        A05.put(str, Integer.valueOf(num.intValue() + 1));
    }

    public static void A0E(String str, int i) {
        if (!A06.contains(str)) {
            boolean zContainsKey = A05.containsKey(str);
            if (A02[7].charAt(23) == 'F') {
                throw new RuntimeException();
            }
            A02[6] = "rEqe91lv7lznGuMpeMm8YlOivWfc8wjs";
            if (zContainsKey) {
                A05.remove(str);
            }
            A05.put(str, Integer.valueOf(i));
            return;
        }
        throw new RuntimeException(A02(290, 53, 65));
    }

    public static boolean A0F(C8J c8j) {
        if (JF.A0O(c8j)) {
            return A0H(c8j);
        }
        boolean zA0G = A0G(c8j);
        String[] strArr = A02;
        if (strArr[0].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[3] = "3ABJ1YchwKShiC4YrWnTlA0erUDCQvCN";
        strArr2[1] = "wuaZskSkctYpKQ1vHIoiu3NDqUJM9HRQ";
        return zA0G;
    }

    public static boolean A0G(C8J c8j) {
        JSONArray debugLogEvents = new JSONArray();
        synchronized (A03) {
            int i = 0;
            FileInputStream fileInputStreamOpenFileInput = null;
            InputStreamReader inputStreamReader = null;
            BufferedReader bufferedReader = null;
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    try {
                        if (new File(c8j.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c8j)).exists()) {
                            fileInputStreamOpenFileInput = c8j.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c8j));
                            inputStreamReader = new InputStreamReader(fileInputStreamOpenFileInput);
                            bufferedReader = new BufferedReader(inputStreamReader);
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (A02[4].charAt(1) != 'a') {
                                    throw new RuntimeException();
                                }
                                A02[2] = "N2MSSJLvxCxpns9Z";
                                if (line != null) {
                                    JSONObject jSONObject = new JSONObject(line);
                                    String string = jSONObject.getString(A02(343, 2, 126));
                                    if (!A06.contains(string)) {
                                        if (A05.containsKey(string)) {
                                            Integer attempt = A05.get(string);
                                            int retryLimit = attempt != null ? attempt.intValue() : 0;
                                            Integer numValueOf = Integer.valueOf(retryLimit);
                                            int iA02 = JF.A02(c8j);
                                            if (iA02 > -1) {
                                                int retryLimit2 = iA02 - 1;
                                                if (numValueOf.intValue() > retryLimit2) {
                                                    A0C(string);
                                                    i++;
                                                }
                                            }
                                            String eventId = A02(260, 7, 27);
                                            jSONObject.put(eventId, String.valueOf(numValueOf));
                                            debugLogEvents.put(jSONObject);
                                        } else {
                                            debugLogEvents.put(jSONObject);
                                        }
                                    }
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    int length = debugLogEvents.length();
                                    for (int i2 = 0; i2 < length; i2++) {
                                        JSONObject debugLog = debugLogEvents.getJSONObject(i2);
                                        sb.append(debugLog.toString());
                                        sb.append('\n');
                                    }
                                    fileOutputStreamOpenFileOutput = c8j.openFileOutput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c8j), 0);
                                    fileOutputStreamOpenFileOutput.write(sb.toString().getBytes());
                                    break;
                                }
                            }
                        }
                        A09(c8j, A00(c8j));
                        if (i > 0) {
                            c8j.A06().A8q(A02(271, 10, 103), C04218m.A2J, new C04228n(A02(TsExtractor.TS_STREAM_TYPE_DTS, 15, 64), A02(367, 16, 102) + i));
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e) {
                                c8j.A06().A3P(e);
                            }
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                        if (fileOutputStreamOpenFileOutput != null) {
                            fileOutputStreamOpenFileOutput.close();
                        }
                        A06.clear();
                        A05.clear();
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (IOException | JSONException e2) {
                    c8j.A06().A3P(e2);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            c8j.A06().A3P(e3);
                            A06.clear();
                            A05.clear();
                            return false;
                        }
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                    A06.clear();
                    A05.clear();
                    return false;
                }
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e4) {
                        c8j.A06().A3P(e4);
                        A06.clear();
                        A05.clear();
                        throw th2;
                    }
                }
                if (0 != 0) {
                    inputStreamReader.close();
                }
                if (0 != 0) {
                    fileInputStreamOpenFileInput.close();
                }
                if (0 != 0) {
                    fileOutputStreamOpenFileOutput.close();
                }
                A06.clear();
                A05.clear();
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0256 A[Catch: IOException -> 0x026e, all -> 0x0281, TryCatch #1 {IOException -> 0x026e, blocks: (B:124:0x0251, B:126:0x0256, B:128:0x025b, B:130:0x0260, B:132:0x0265, B:134:0x026a), top: B:144:0x0251, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x025b A[Catch: IOException -> 0x026e, all -> 0x0281, TryCatch #1 {IOException -> 0x026e, blocks: (B:124:0x0251, B:126:0x0256, B:128:0x025b, B:130:0x0260, B:132:0x0265, B:134:0x026a), top: B:144:0x0251, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0260 A[Catch: IOException -> 0x026e, all -> 0x0281, TryCatch #1 {IOException -> 0x026e, blocks: (B:124:0x0251, B:126:0x0256, B:128:0x025b, B:130:0x0260, B:132:0x0265, B:134:0x026a), top: B:144:0x0251, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0265 A[Catch: IOException -> 0x026e, all -> 0x0281, TryCatch #1 {IOException -> 0x026e, blocks: (B:124:0x0251, B:126:0x0256, B:128:0x025b, B:130:0x0260, B:132:0x0265, B:134:0x026a), top: B:144:0x0251, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x026a A[Catch: IOException -> 0x026e, all -> 0x0281, TRY_LEAVE, TryCatch #1 {IOException -> 0x026e, blocks: (B:124:0x0251, B:126:0x0256, B:128:0x025b, B:130:0x0260, B:132:0x0265, B:134:0x026a), top: B:144:0x0251, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0251 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x005b A[SYNTHETIC] */
    public static boolean A0H(C8J c8j) {
        int iIntValue;
        synchronized (A03) {
            int skippedEvents = 0;
            FileInputStream inputStream = null;
            InputStreamReader inputStreamReader = null;
            BufferedReader bufferedReader = null;
            FileOutputStream debugFileOutputStream = null;
            FileInputStream tempFileInputStream = null;
            FileOutputStream tempFileOutputStream = null;
            try {
                try {
                    String processSpecificName = ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c8j);
                    File file = new File(c8j.getFilesDir(), processSpecificName);
                    String str = processSpecificName + A02(255, 5, 25);
                    A0A(c8j, str);
                    if (file.exists()) {
                        tempFileOutputStream = c8j.openFileOutput(str, 32768);
                        inputStream = c8j.openFileInput(processSpecificName);
                        try {
                            inputStreamReader = new InputStreamReader(inputStream);
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                                while (true) {
                                    try {
                                        String tempFileName = bufferedReader.readLine();
                                        if (tempFileName != null) {
                                            try {
                                                JSONObject jSONObject = new JSONObject(tempFileName);
                                                String string = jSONObject.getString(A02(343, 2, 126));
                                                if (A06.contains(string)) {
                                                    continue;
                                                } else if (A05.containsKey(string)) {
                                                    try {
                                                        Integer num = A05.get(string);
                                                        if (num == null) {
                                                            iIntValue = 0;
                                                        } else {
                                                            try {
                                                                iIntValue = num.intValue();
                                                            } catch (IOException e) {
                                                                e = e;
                                                            } catch (JSONException e2) {
                                                                e = e2;
                                                                if (BuildConfigApi.isDebug()) {
                                                                    Log.e(A04, A02(153, 36, 7), e);
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                if (bufferedReader != null) {
                                                                    try {
                                                                        bufferedReader.close();
                                                                    } catch (IOException e3) {
                                                                        c8j.A06().A3P(e3);
                                                                        A06.clear();
                                                                        A05.clear();
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (inputStreamReader != null) {
                                                                    inputStreamReader.close();
                                                                }
                                                                if (inputStream != null) {
                                                                    inputStream.close();
                                                                }
                                                                if (debugFileOutputStream != null) {
                                                                    debugFileOutputStream.close();
                                                                }
                                                                if (tempFileInputStream != null) {
                                                                    tempFileInputStream.close();
                                                                }
                                                                if (tempFileOutputStream != null) {
                                                                    tempFileOutputStream.close();
                                                                }
                                                                A06.clear();
                                                                A05.clear();
                                                                throw th;
                                                            }
                                                        }
                                                        Integer numValueOf = Integer.valueOf(iIntValue);
                                                        int retryLimit = JF.A02(c8j);
                                                        if (retryLimit > -1) {
                                                            try {
                                                                if (numValueOf.intValue() > retryLimit - 1) {
                                                                    try {
                                                                        try {
                                                                            A0C(string);
                                                                            skippedEvents++;
                                                                        } catch (JSONException e4) {
                                                                            e = e4;
                                                                            if (BuildConfigApi.isDebug()) {
                                                                                Log.e(A04, A02(153, 36, 7), e);
                                                                            }
                                                                        }
                                                                    } catch (IOException e5) {
                                                                        e = e5;
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        if (bufferedReader != null) {
                                                                            bufferedReader.close();
                                                                        }
                                                                        if (inputStreamReader != null) {
                                                                            inputStreamReader.close();
                                                                        }
                                                                        if (inputStream != null) {
                                                                            inputStream.close();
                                                                        }
                                                                        if (debugFileOutputStream != null) {
                                                                            debugFileOutputStream.close();
                                                                        }
                                                                        if (tempFileInputStream != null) {
                                                                            tempFileInputStream.close();
                                                                        }
                                                                        if (tempFileOutputStream != null) {
                                                                            tempFileOutputStream.close();
                                                                        }
                                                                        A06.clear();
                                                                        A05.clear();
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (IOException e6) {
                                                                e = e6;
                                                            } catch (JSONException e7) {
                                                                e = e7;
                                                                String[] strArr = A02;
                                                                String processSpecificDebugFileName = strArr[0];
                                                                if (processSpecificDebugFileName.length() == strArr[5].length()) {
                                                                    throw new RuntimeException();
                                                                }
                                                                A02[4] = "PaJ69Xgk2FO5ZkKDoxQsNWOe25Zt4Hgu";
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                if (bufferedReader != null) {
                                                                    bufferedReader.close();
                                                                }
                                                                if (inputStreamReader != null) {
                                                                    inputStreamReader.close();
                                                                }
                                                                if (inputStream != null) {
                                                                    inputStream.close();
                                                                }
                                                                if (debugFileOutputStream != null) {
                                                                    debugFileOutputStream.close();
                                                                }
                                                                if (tempFileInputStream != null) {
                                                                    tempFileInputStream.close();
                                                                }
                                                                if (tempFileOutputStream != null) {
                                                                    tempFileOutputStream.close();
                                                                }
                                                                A06.clear();
                                                                A05.clear();
                                                                throw th;
                                                            }
                                                        }
                                                        String processSpecificDebugFileName2 = A02(260, 7, 27);
                                                        jSONObject.put(processSpecificDebugFileName2, String.valueOf(numValueOf));
                                                        tempFileOutputStream.write((jSONObject.toString() + '\n').getBytes());
                                                    } catch (IOException e8) {
                                                        e = e8;
                                                    } catch (JSONException e9) {
                                                        e = e9;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                    }
                                                } else {
                                                    tempFileOutputStream.write((jSONObject.toString() + '\n').getBytes());
                                                }
                                            } catch (JSONException e10) {
                                                e = e10;
                                                String processSpecificDebugFileName3 = A02[6];
                                                if (processSpecificDebugFileName3.charAt(4) != '9') {
                                                    throw new RuntimeException();
                                                }
                                                A02[2] = "CXUo6jkI5Gt7UUmN";
                                            }
                                        } else {
                                            tempFileInputStream = c8j.openFileInput(str);
                                            debugFileOutputStream = c8j.openFileOutput(processSpecificName, 0);
                                            byte[] bArr = new byte[1024];
                                            while (true) {
                                                int i = tempFileInputStream.read(bArr);
                                                if (i <= 0) {
                                                    break;
                                                }
                                                debugFileOutputStream.write(bArr, 0, i);
                                            }
                                            tempFileInputStream.close();
                                            tempFileOutputStream.close();
                                            A0A(c8j, str);
                                            break;
                                        }
                                    } catch (IOException e11) {
                                        e = e11;
                                    } catch (Throwable th5) {
                                        th = th5;
                                    }
                                    c8j.A06().A3P(e);
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException e12) {
                                            c8j.A06().A3P(e12);
                                        }
                                    }
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (debugFileOutputStream != null) {
                                        debugFileOutputStream.close();
                                    }
                                    if (tempFileInputStream != null) {
                                        tempFileInputStream.close();
                                    }
                                    if (tempFileOutputStream != null) {
                                        tempFileOutputStream.close();
                                    }
                                    A06.clear();
                                    A05.clear();
                                    return false;
                                }
                            } catch (IOException e13) {
                                e = e13;
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (IOException e14) {
                            e = e14;
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    }
                    A09(c8j, A00(c8j));
                    if (skippedEvents > 0) {
                        c8j.A06().A8q(A02(271, 10, 103), C04218m.A2J, new C04228n(A02(TsExtractor.TS_STREAM_TYPE_DTS, 15, 64), A02(367, 16, 102) + skippedEvents));
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e15) {
                            c8j.A06().A3P(e15);
                        }
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (debugFileOutputStream != null) {
                        debugFileOutputStream.close();
                    }
                    if (tempFileInputStream != null) {
                        tempFileInputStream.close();
                    }
                    if (tempFileOutputStream != null) {
                        tempFileOutputStream.close();
                    }
                    A06.clear();
                    A05.clear();
                    return true;
                } catch (IOException e16) {
                    e = e16;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        }
    }

    public static boolean A0I(String str) {
        return A06.contains(str) || A05.containsKey(str);
    }
}
