package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class p {
    private final k b;
    private final r c;
    private final String a = "FileManager";
    private final Object d = new Object();

    p(k kVar) {
        this.b = kVar;
        this.c = kVar.z();
    }

    private long a() {
        long jLongValue = ((Long) this.b.a(com.applovin.impl.sdk.c.b.bf)).longValue();
        if (jLongValue < 0 || !b()) {
            return -1L;
        }
        return jLongValue;
    }

    private long a(long j) {
        return j / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    private void a(long j, Context context) {
        r rVar;
        String str;
        if (b()) {
            long jIntValue = ((Integer) this.b.a(com.applovin.impl.sdk.c.b.bg)).intValue();
            if (jIntValue == -1) {
                rVar = this.c;
                str = "Cache has no maximum size set; skipping drop...";
            } else {
                long jA = a(j);
                rVar = this.c;
                if (jA > jIntValue) {
                    rVar.b("FileManager", "Cache has exceeded maximum size; dropping...");
                    Iterator<File> it = d(context).iterator();
                    while (it.hasNext()) {
                        b(it.next());
                    }
                    this.b.R().a(com.applovin.impl.sdk.d.f.f);
                    return;
                }
                str = "Cache is present but under size limit; not dropping...";
            }
            rVar.b("FileManager", str);
        }
    }

    private boolean a(File file, String str, List<String> list, boolean z, com.applovin.impl.sdk.d.e eVar) throws Throwable {
        if (file == null || !file.exists() || file.isDirectory()) {
            ByteArrayOutputStream byteArrayOutputStreamA = a(str, list, z, eVar);
            if (eVar != null && byteArrayOutputStreamA != null) {
                eVar.a(byteArrayOutputStreamA.size());
            }
            return a(byteArrayOutputStreamA, file);
        }
        this.c.b("FileManager", "File exists for " + str);
        if (eVar == null) {
            return true;
        }
        eVar.b(file.length());
        return true;
    }

    private boolean b() {
        return ((Boolean) this.b.a(com.applovin.impl.sdk.c.b.be)).booleanValue();
    }

    private boolean b(ByteArrayOutputStream byteArrayOutputStream, File file) {
        k kVar;
        boolean z;
        this.c.b("FileManager", "Writing resource to filesystem: " + file.getName());
        synchronized (this.d) {
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        byteArrayOutputStream.writeTo(fileOutputStream2);
                        z = true;
                        Utils.close(fileOutputStream2, this.b);
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        this.c.b("FileManager", "Unable to write data to file.", e);
                        kVar = this.b;
                        Utils.close(fileOutputStream, kVar);
                        z = false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        this.c.b("FileManager", "Unknown failure to write file.", th);
                        kVar = this.b;
                        Utils.close(fileOutputStream, kVar);
                        z = false;
                    }
                } catch (Throwable th2) {
                    Utils.close(fileOutputStream, this.b);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return z;
    }

    private boolean b(File file) {
        boolean zDelete;
        this.c.b("FileManager", "Removing file " + file.getName() + " from filesystem...");
        synchronized (this.d) {
            try {
                try {
                    zDelete = file.delete();
                } catch (Exception e) {
                    this.c.b("FileManager", "Failed to remove file " + file.getName() + " from filesystem!", e);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zDelete;
    }

    private long c(Context context) {
        long length;
        boolean zB;
        long jA = a();
        boolean z = jA != -1;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        synchronized (this.d) {
            List<String> listB = this.b.b(com.applovin.impl.sdk.c.b.bl);
            length = 0;
            for (File file : d(context)) {
                if (!z || listB.contains(file.getName()) || seconds - TimeUnit.MILLISECONDS.toSeconds(file.lastModified()) <= jA) {
                    zB = false;
                } else {
                    this.c.b("FileManager", "File " + file.getName() + " has expired, removing...");
                    zB = b(file);
                }
                if (zB) {
                    this.b.R().a(com.applovin.impl.sdk.d.f.e);
                } else {
                    length += file.length();
                }
            }
        }
        return length;
    }

    private List<File> d(Context context) {
        List<File> listAsList;
        File fileE = e(context);
        if (!fileE.isDirectory()) {
            return Collections.emptyList();
        }
        synchronized (this.d) {
            listAsList = Arrays.asList(fileE.listFiles());
        }
        return listAsList;
    }

    private File e(Context context) {
        return new File(context.getFilesDir(), "al");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable, java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteArrayOutputStream a(File file) {
        FileInputStream fileInputStream;
        if (file == null) {
            return null;
        }
        r rVar = this.c;
        ?? r2 = "Reading resource from filesystem: " + file.getName();
        rVar.b("FileManager", r2);
        synchronized (this.d) {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = fileInputStream.read(bArr, 0, 1024);
                            if (i < 0) {
                                Utils.close(fileInputStream, this.b);
                                return byteArrayOutputStream;
                            }
                            try {
                                byteArrayOutputStream.write(bArr, 0, i);
                            } catch (Exception unused) {
                                Utils.close(byteArrayOutputStream, this.b);
                                Utils.close(fileInputStream, this.b);
                                return null;
                            }
                        }
                    } catch (FileNotFoundException e) {
                        e = e;
                        this.c.c("FileManager", "File not found. " + e);
                        Utils.close(fileInputStream, this.b);
                        return null;
                    } catch (IOException e2) {
                        e = e2;
                        this.c.b("FileManager", "Failed to read file: " + file.getName() + e);
                        Utils.close(fileInputStream, this.b);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        this.c.b("FileManager", "Unknown failure to read file.", th);
                        Utils.close(fileInputStream, this.b);
                        return null;
                    }
                } catch (Throwable th2) {
                    Utils.close(r2, this.b);
                    throw th2;
                }
            } catch (FileNotFoundException e3) {
                e = e3;
                fileInputStream = null;
            } catch (IOException e4) {
                e = e4;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.applovin.impl.sdk.r] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteArrayOutputStream a(String str, List<String> list, boolean z, com.applovin.impl.sdk.d.e eVar) throws Throwable {
        ?? inputStream;
        ?? r1 = 0;
        r1 = 0;
        r1 = 0;
        if (z && !Utils.isDomainWhitelisted(str, list)) {
            this.c.b("FileManager", "Domain is not whitelisted, skipping precache for url: " + str);
            return null;
        }
        if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.cS)).booleanValue() && !str.contains("https://")) {
            this.c.d("FileManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
            str = str.replace("http://", "https://");
        }
        ?? byteArrayOutputStream = this.c;
        ?? r10 = "Loading " + str + "...";
        byteArrayOutputStream.b("FileManager", r10);
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    r10 = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        r10.setConnectTimeout(((Integer) this.b.a(com.applovin.impl.sdk.c.b.cQ)).intValue());
                        r10.setReadTimeout(((Integer) this.b.a(com.applovin.impl.sdk.c.b.cR)).intValue());
                        r10.setDefaultUseCaches(true);
                        r10.setUseCaches(true);
                        r10.setAllowUserInteraction(false);
                        r10.setInstanceFollowRedirects(true);
                        int responseCode = r10.getResponseCode();
                        eVar.a(responseCode);
                        if (responseCode >= 200 && responseCode < 300) {
                            inputStream = r10.getInputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = inputStream.read(bArr, 0, 1024);
                                    if (i < 0) {
                                        this.c.b("FileManager", "Loaded resource at " + str);
                                        Utils.close(inputStream, this.b);
                                        Utils.close(byteArrayOutputStream, this.b);
                                        Utils.disconnect(r10, this.b);
                                        return byteArrayOutputStream;
                                    }
                                    try {
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    } catch (Exception unused) {
                                        Utils.close(byteArrayOutputStream, this.b);
                                        Utils.close(inputStream, this.b);
                                        Utils.close(byteArrayOutputStream, this.b);
                                        Utils.disconnect(r10, this.b);
                                        return null;
                                    }
                                }
                            } catch (IOException e) {
                                e = e;
                                this.c.b("FileManager", "Error loading " + str, e);
                                eVar.a(e);
                                Utils.close(inputStream, this.b);
                                Utils.close(byteArrayOutputStream, this.b);
                                Utils.disconnect(r10, this.b);
                                return null;
                            }
                        }
                        Utils.close(null, this.b);
                        Utils.close(byteArrayOutputStream, this.b);
                        Utils.disconnect(r10, this.b);
                        return null;
                    } catch (IOException e2) {
                        e = e2;
                        inputStream = 0;
                    } catch (Throwable th) {
                        th = th;
                        Utils.close(r1, this.b);
                        Utils.close(byteArrayOutputStream, this.b);
                        Utils.disconnect(r10, this.b);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    r10 = 0;
                    byteArrayOutputStream = byteArrayOutputStream;
                    inputStream = r10;
                    this.c.b("FileManager", "Error loading " + str, e);
                    eVar.a(e);
                    Utils.close(inputStream, this.b);
                    Utils.close(byteArrayOutputStream, this.b);
                    Utils.disconnect(r10, this.b);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    r10 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                r1 = "...";
            }
        } catch (IOException e4) {
            e = e4;
            byteArrayOutputStream = 0;
            r10 = 0;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = 0;
            r10 = 0;
        }
    }

    public File a(String str, Context context) {
        File file;
        if (!StringUtils.isValidString(str)) {
            this.c.b("FileManager", "Nothing to look up, skipping...");
            return null;
        }
        this.c.b("FileManager", "Looking up cached resource: " + str);
        if (str.contains(InMobiNetworkValues.ICON)) {
            str = str.replace("/", "_").replace(".", "_");
        }
        synchronized (this.d) {
            File fileE = e(context);
            file = new File(fileE, str);
            try {
                fileE.mkdirs();
            } catch (Throwable th) {
                this.c.b("FileManager", "Unable to make cache directory at " + fileE, th);
                return null;
            }
        }
        return file;
    }

    public String a(Context context, String str, String str2, List<String> list, boolean z, com.applovin.impl.sdk.d.e eVar) {
        return a(context, str, str2, list, z, false, eVar);
    }

    public String a(Context context, String str, String str2, List<String> list, boolean z, boolean z2, com.applovin.impl.sdk.d.e eVar) {
        if (!StringUtils.isValidString(str)) {
            this.c.b("FileManager", "Nothing to cache, skipping...");
            return null;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (StringUtils.isValidString(lastPathSegment) && StringUtils.isValidString(str2)) {
            lastPathSegment = str2 + lastPathSegment;
        }
        String str3 = lastPathSegment;
        File fileA = a(str3, context);
        if (!a(fileA, str, list, z, eVar)) {
            return null;
        }
        this.c.b("FileManager", "Caching succeeded for file " + str3);
        return z2 ? Uri.fromFile(fileA).toString() : str3;
    }

    public void a(Context context) {
        if (b() && this.b.c()) {
            this.c.b("FileManager", "Compacting cache...");
            synchronized (this.d) {
                a(c(context), context);
            }
        }
    }

    public boolean a(ByteArrayOutputStream byteArrayOutputStream, File file) {
        if (file == null) {
            return false;
        }
        this.c.b("FileManager", "Caching " + file.getAbsolutePath() + "...");
        if (byteArrayOutputStream == null || byteArrayOutputStream.size() <= 0) {
            this.c.d("FileManager", "No data for " + file.getAbsolutePath());
            return false;
        }
        if (b(byteArrayOutputStream, file)) {
            this.c.b("FileManager", "Caching completed for " + file);
            return true;
        }
        this.c.e("FileManager", "Unable to cache " + file.getAbsolutePath());
        return false;
    }

    public boolean a(File file, String str, List<String> list, com.applovin.impl.sdk.d.e eVar) {
        return a(file, str, list, true, eVar);
    }

    public void b(Context context) {
        try {
            a(".nomedia", context);
            File file = new File(e(context), ".nomedia");
            if (file.exists()) {
                return;
            }
            this.c.b("FileManager", "Creating .nomedia file at " + file.getAbsolutePath());
            if (file.createNewFile()) {
                return;
            }
            this.c.e("FileManager", "Failed to create .nomedia file");
        } catch (IOException e) {
            this.c.b("FileManager", "Failed to create .nomedia file", e);
        }
    }

    public boolean b(String str, Context context) {
        boolean z;
        synchronized (this.d) {
            File fileA = a(str, context);
            z = (fileA == null || !fileA.exists() || fileA.isDirectory()) ? false : true;
        }
        return z;
    }
}
