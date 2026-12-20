package com.adcolony.sdk;

import com.google.android.exoplayer2.C;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.controller.BannerJSAdapter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.util.LinkedList;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class u {
    private LinkedList<Runnable> a = new LinkedList<>();
    private boolean b;

    class a implements e0 {

        /* JADX INFO: renamed from: com.adcolony.sdk.u$a$a, reason: collision with other inner class name */
        class RunnableC0014a implements Runnable {
            final /* synthetic */ c0 a;

            RunnableC0014a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u.this.g(this.a);
                u.this.a();
            }
        }

        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            u.this.a(new RunnableC0014a(c0Var));
        }
    }

    class b implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u.this.a(this.a, new File(x.i(this.a.b(), "filepath")));
                u.this.a();
            }
        }

        b() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            u.this.a(new a(c0Var));
        }
    }

    class c implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u.this.d(this.a);
                u.this.a();
            }
        }

        c() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            u.this.a(new a(c0Var));
        }
    }

    class d implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u.this.e(this.a);
                u.this.a();
            }
        }

        d() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            u.this.a(new a(c0Var));
        }
    }

    class e implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u.this.f(this.a);
                u.this.a();
            }
        }

        e() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            u.this.a(new a(c0Var));
        }
    }

    class f implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u.this.b(this.a);
                u.this.a();
            }
        }

        f() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            u.this.a(new a(c0Var));
        }
    }

    class g implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u.this.c(this.a);
                u.this.a();
            }
        }

        g() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            u.this.a(new a(c0Var));
        }
    }

    class h implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u.this.h(this.a);
                u.this.a();
            }
        }

        h() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            u.this.a(new a(c0Var));
        }
    }

    class i implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u.this.a(this.a);
                u.this.a();
            }
        }

        i() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            u.this.a(new a(c0Var));
        }
    }

    u() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        String strI = x.i(jSONObjectB, "filepath");
        com.adcolony.sdk.a.c().y().g();
        JSONObject jSONObjectB2 = x.b();
        try {
            int iE = x.e(jSONObjectB, "offset");
            int iE2 = x.e(jSONObjectB, "size");
            boolean zC = x.c(jSONObjectB, "gunzip");
            String strI2 = x.i(jSONObjectB, "output_filepath");
            InputStream p0Var = new p0(new FileInputStream(strI), iE, iE2);
            if (zC) {
                p0Var = new GZIPInputStream(p0Var, 1024);
            }
            if (strI2.equals("")) {
                StringBuilder sb = new StringBuilder(p0Var.available());
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = p0Var.read(bArr, 0, 1024);
                    if (i2 < 0) {
                        break;
                    }
                    sb.append(new String(bArr, 0, i2, C.ISO88591_NAME));
                }
                x.b(jSONObjectB2, "size", sb.length());
                x.a(jSONObjectB2, "data", sb.toString());
            } else {
                FileOutputStream fileOutputStream = new FileOutputStream(strI2);
                byte[] bArr2 = new byte[1024];
                int i3 = 0;
                while (true) {
                    int i4 = p0Var.read(bArr2, 0, 1024);
                    if (i4 < 0) {
                        break;
                    }
                    fileOutputStream.write(bArr2, 0, i4);
                    i3 += i4;
                }
                fileOutputStream.close();
                x.b(jSONObjectB2, "size", i3);
            }
            p0Var.close();
            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, true);
            c0Var.a(jSONObjectB2).d();
            return true;
        } catch (IOException unused) {
            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB2).d();
            return false;
        } catch (OutOfMemoryError unused2) {
            new z.a().a("Out of memory error - disabling AdColony.").a(z.i);
            com.adcolony.sdk.a.c().b(true);
            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB2).d();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(c0 c0Var) {
        String strI = x.i(c0Var.b(), "filepath");
        com.adcolony.sdk.a.c().y().g();
        JSONObject jSONObjectB = x.b();
        String[] list = new File(strI).list();
        if (list == null) {
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
        JSONArray jSONArrayA = x.a();
        for (String str : list) {
            JSONObject jSONObjectB2 = x.b();
            x.a(jSONObjectB2, "filename", str);
            if (new File(strI + str).isDirectory()) {
                x.b(jSONObjectB2, "is_folder", true);
            } else {
                x.b(jSONObjectB2, "is_folder", false);
            }
            x.a(jSONArrayA, jSONObjectB2);
        }
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
        x.a(jSONObjectB, "entries", jSONArrayA);
        c0Var.a(jSONObjectB).d();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        String strI = x.i(jSONObjectB, "filepath");
        String strI2 = x.i(jSONObjectB, "encoding");
        boolean z = strI2 != null && strI2.equals("utf8");
        com.adcolony.sdk.a.c().y().g();
        JSONObject jSONObjectB2 = x.b();
        try {
            StringBuilder sbA = a(strI, z);
            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, true);
            x.a(jSONObjectB2, "data", sbA.toString());
            c0Var.a(jSONObjectB2).d();
            return sbA.toString();
        } catch (IOException unused) {
            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB2).d();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        String strI = x.i(jSONObjectB, "filepath");
        String strI2 = x.i(jSONObjectB, "new_filepath");
        com.adcolony.sdk.a.c().y().g();
        JSONObject jSONObjectB2 = x.b();
        try {
            if (new File(strI).renameTo(new File(strI2))) {
                x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, true);
                c0Var.a(jSONObjectB2).d();
                return true;
            }
            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB2).d();
            return false;
        } catch (Exception unused) {
            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB2).d();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        String strI = x.i(jSONObjectB, "filepath");
        String strI2 = x.i(jSONObjectB, "data");
        boolean zEquals = x.i(jSONObjectB, "encoding").equals("utf8");
        com.adcolony.sdk.a.c().y().g();
        JSONObject jSONObjectB2 = x.b();
        try {
            a(strI, strI2, zEquals);
            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, true);
            c0Var.a(jSONObjectB2).d();
            return true;
        } catch (IOException unused) {
            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB2).d();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(c0 c0Var) {
        boolean z;
        JSONObject jSONObjectB = c0Var.b();
        String strI = x.i(jSONObjectB, "filepath");
        String strI2 = x.i(jSONObjectB, "bundle_path");
        JSONArray jSONArrayB = x.b(jSONObjectB, "bundle_filenames");
        com.adcolony.sdk.a.c().y().g();
        JSONObject jSONObjectB2 = x.b();
        try {
            try {
                File file = new File(strI2);
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                byte[] bArr = new byte[32];
                randomAccessFile.readInt();
                int i2 = randomAccessFile.readInt();
                JSONArray jSONArray = new JSONArray();
                byte[] bArr2 = new byte[1024];
                int i3 = 0;
                while (i3 < i2) {
                    File file2 = file;
                    randomAccessFile.seek((i3 * 44) + 8);
                    randomAccessFile.read(bArr);
                    randomAccessFile.readInt();
                    int i4 = randomAccessFile.readInt();
                    int i5 = randomAccessFile.readInt();
                    jSONArray.put(i5);
                    try {
                        String str = strI + jSONArrayB.get(i3);
                        JSONArray jSONArray2 = jSONArrayB;
                        String str2 = strI;
                        randomAccessFile.seek(i4);
                        FileOutputStream fileOutputStream = new FileOutputStream(str);
                        int i6 = i5 % 1024;
                        int i7 = 0;
                        for (int i8 = i5 / 1024; i7 < i8; i8 = i8) {
                            randomAccessFile.read(bArr2, 0, 1024);
                            fileOutputStream.write(bArr2, 0, 1024);
                            i7++;
                        }
                        randomAccessFile.read(bArr2, 0, i6);
                        fileOutputStream.write(bArr2, 0, i6);
                        fileOutputStream.close();
                        i3++;
                        strI = str2;
                        file = file2;
                        jSONArrayB = jSONArray2;
                    } catch (JSONException unused) {
                        new z.a().a("Couldn't extract file name at index ").a(i3).a(" unpacking ad unit bundle at ").a(strI2).a(z.i);
                        z = false;
                        try {
                            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, false);
                            c0Var.a(jSONObjectB2).d();
                            return false;
                        } catch (IOException unused2) {
                            new z.a().a("Failed to find or open ad unit bundle at path: ").a(strI2).a(z.j);
                            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, z);
                            c0Var.a(jSONObjectB2).d();
                            return z;
                        }
                    }
                }
                File file3 = file;
                randomAccessFile.close();
                file3.delete();
                x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, true);
                x.a(jSONObjectB2, "file_sizes", jSONArray);
                c0Var.a(jSONObjectB2).d();
                return true;
            } catch (OutOfMemoryError unused3) {
                new z.a().a("Out of memory error - disabling AdColony.").a(z.i);
                com.adcolony.sdk.a.c().b(true);
                x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, false);
                c0Var.a(jSONObjectB2).d();
                return false;
            }
        } catch (IOException unused4) {
            z = false;
        }
    }

    void b() {
        com.adcolony.sdk.a.a("FileSystem.save", new a());
        com.adcolony.sdk.a.a("FileSystem.delete", new b());
        com.adcolony.sdk.a.a("FileSystem.listing", new c());
        com.adcolony.sdk.a.a("FileSystem.load", new d());
        com.adcolony.sdk.a.a("FileSystem.rename", new e());
        com.adcolony.sdk.a.a("FileSystem.exists", new f());
        com.adcolony.sdk.a.a("FileSystem.extract", new g());
        com.adcolony.sdk.a.a("FileSystem.unpack_bundle", new h());
        com.adcolony.sdk.a.a("FileSystem.create_directory", new i());
    }

    void a(String str, String str2, boolean z) throws IOException {
        BufferedWriter bufferedWriter = z ? new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str), C.UTF8_NAME)) : new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str)));
        bufferedWriter.write(str2);
        bufferedWriter.flush();
        bufferedWriter.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(c0 c0Var, File file) {
        com.adcolony.sdk.a.c().y().g();
        JSONObject jSONObjectB = x.b();
        if (a(file)) {
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
            c0Var.a(jSONObjectB).d();
            return true;
        }
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
        c0Var.a(jSONObjectB).d();
        return false;
    }

    boolean a(File file) {
        try {
            if (file.isDirectory()) {
                if (file.list().length == 0) {
                    return file.delete();
                }
                String[] list = file.list();
                if (list.length > 0) {
                    return a(new File(file, list[0]));
                }
                if (file.list().length == 0) {
                    return file.delete();
                }
                return false;
            }
            return file.delete();
        } catch (Exception unused) {
            return false;
        }
    }

    StringBuilder a(String str, boolean z) throws IOException {
        BufferedReader bufferedReader;
        File file = new File(str);
        StringBuilder sb = new StringBuilder((int) file.length());
        if (z) {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file.getAbsolutePath()), C.UTF8_NAME));
        } else {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file.getAbsolutePath())));
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                sb.append(line);
                sb.append("\n");
            } else {
                bufferedReader.close();
                return sb;
            }
        }
    }

    private boolean a(String str) {
        return new File(str).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(c0 c0Var) {
        String strI = x.i(c0Var.b(), "filepath");
        com.adcolony.sdk.a.c().y().g();
        JSONObject jSONObjectB = x.b();
        try {
            if (new File(strI).mkdir()) {
                x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
                c0Var.a(jSONObjectB).d();
                return true;
            }
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            return false;
        } catch (Exception unused) {
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Runnable runnable) {
        if (this.a.isEmpty() && !this.b) {
            this.b = true;
            runnable.run();
        } else {
            this.a.push(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.b = false;
        if (this.a.isEmpty()) {
            return;
        }
        this.b = true;
        this.a.removeLast().run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(c0 c0Var) {
        String strI = x.i(c0Var.b(), "filepath");
        com.adcolony.sdk.a.c().y().g();
        JSONObject jSONObjectB = x.b();
        try {
            boolean zA = a(strI);
            x.b(jSONObjectB, IronSourceConstants.EVENTS_RESULT, zA);
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
            c0Var.a(jSONObjectB).d();
            return zA;
        } catch (Exception e2) {
            x.b(jSONObjectB, IronSourceConstants.EVENTS_RESULT, false);
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
            c0Var.a(jSONObjectB).d();
            e2.printStackTrace();
            return false;
        }
    }
}
