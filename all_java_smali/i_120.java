package com.fyber.inneractive.sdk.player.c.j.a;

import android.util.Log;
import android.util.SparseArray;
import com.fyber.inneractive.sdk.player.c.k.o;
import com.fyber.inneractive.sdk.player.c.k.t;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class i {
    final com.fyber.inneractive.sdk.player.c.k.b c;
    boolean d;
    private o g;
    private final Cipher e = null;
    private final SecretKeySpec f = null;
    final HashMap<String, h> a = new HashMap<>();
    final SparseArray<String> b = new SparseArray<>();

    public i(File file) {
        this.c = new com.fyber.inneractive.sdk.player.c.k.b(new File(file, "cached_content_index.exi"));
    }

    public final void a() throws Throwable {
        if (!this.d) {
            return;
        }
        DataOutputStream dataOutputStream = null;
        try {
            try {
                OutputStream outputStreamA = this.c.a();
                if (this.g == null) {
                    this.g = new o(outputStreamA);
                } else {
                    this.g.a(outputStreamA);
                }
                DataOutputStream dataOutputStream2 = new DataOutputStream(this.g);
                try {
                    dataOutputStream2.writeInt(1);
                    dataOutputStream2.writeInt(this.e != null ? 1 : 0);
                    if (this.e != null) {
                        byte[] bArr = new byte[16];
                        new Random().nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            this.e.init(1, this.f, new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(this.g, this.e));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(this.a.size());
                    int iA = 0;
                    for (h hVar : this.a.values()) {
                        dataOutputStream2.writeInt(hVar.a);
                        dataOutputStream2.writeUTF(hVar.b);
                        dataOutputStream2.writeLong(hVar.d);
                        iA += hVar.a();
                    }
                    dataOutputStream2.writeInt(iA);
                    com.fyber.inneractive.sdk.player.c.k.b bVar = this.c;
                    dataOutputStream2.close();
                    bVar.b.delete();
                    t.a((Closeable) null);
                    this.d = false;
                } catch (IOException e3) {
                    e = e3;
                    throw new a.C0111a(e);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    t.a(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            e = e4;
        }
    }

    public final h a(String str) {
        h hVar = this.a.get(str);
        return hVar == null ? a(str, -1L) : hVar;
    }

    public final h b(String str) {
        return this.a.get(str);
    }

    public final int c(String str) {
        return a(str).a;
    }

    public final void d(String str) {
        h hVarRemove = this.a.remove(str);
        if (hVarRemove != null) {
            com.fyber.inneractive.sdk.player.c.k.a.b(hVarRemove.c.isEmpty());
            this.b.remove(hVarRemove.a);
            this.d = true;
        }
    }

    public final void b() {
        LinkedList linkedList = new LinkedList();
        for (h hVar : this.a.values()) {
            if (hVar.c.isEmpty()) {
                linkedList.add(hVar.b);
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            d((String) it.next());
        }
    }

    final boolean c() throws Throwable {
        DataInputStream dataInputStream = null;
        try {
            try {
                com.fyber.inneractive.sdk.player.c.k.b bVar = this.c;
                if (bVar.b.exists()) {
                    bVar.a.delete();
                    bVar.b.renameTo(bVar.a);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(bVar.a));
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    if (dataInputStream2.readInt() != 1) {
                        t.a(dataInputStream2);
                        return false;
                    }
                    if ((dataInputStream2.readInt() & 1) == 0) {
                        if (this.e != null) {
                            this.d = true;
                        }
                        dataInputStream = dataInputStream2;
                    } else {
                        if (this.e == null) {
                            t.a(dataInputStream2);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream2.readFully(bArr);
                        try {
                            this.e.init(2, this.f, new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.e));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    int i = dataInputStream.readInt();
                    int iA = 0;
                    for (int i2 = 0; i2 < i; i2++) {
                        h hVar = new h(dataInputStream);
                        a(hVar);
                        iA += hVar.a();
                    }
                    if (dataInputStream.readInt() != iA) {
                        t.a(dataInputStream);
                        return false;
                    }
                    t.a(dataInputStream);
                    return true;
                } catch (FileNotFoundException unused) {
                    dataInputStream = dataInputStream2;
                } catch (IOException e3) {
                    e = e3;
                    dataInputStream = dataInputStream2;
                    Log.e("CachedContentIndex", "Error reading cache content index file.", e);
                    if (dataInputStream != null) {
                        t.a(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        t.a(dataInputStream);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused2) {
        } catch (IOException e4) {
            e = e4;
        }
        if (dataInputStream != null) {
            t.a(dataInputStream);
        }
        return false;
    }

    private void a(h hVar) {
        this.a.put(hVar.b, hVar);
        this.b.put(hVar.a, hVar.b);
    }

    final h a(String str, long j) {
        SparseArray<String> sparseArray = this.b;
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            iKeyAt = i;
        }
        h hVar = new h(iKeyAt, str, j);
        a(hVar);
        this.d = true;
        return hVar;
    }
}
