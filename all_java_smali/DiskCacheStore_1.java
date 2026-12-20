package com.yodo1.nohttp.cache;

import android.content.Context;
import android.text.TextUtils;
import com.yodo1.nohttp.Logger;
import com.yodo1.nohttp.tools.Encryption;
import com.yodo1.nohttp.tools.IOUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class DiskCacheStore extends BasicCacheStore {
    private String mCacheDirectory;
    private Encryption mEncryption;
    private Lock mLock;

    public DiskCacheStore(Context context) {
        this(context, context.getCacheDir().getAbsolutePath());
    }

    public DiskCacheStore(Context context, String str) {
        super(context);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("The cacheDirectory can't be null.");
        }
        this.mLock = new ReentrantLock();
        this.mEncryption = new Encryption(DiskCacheStore.class.getSimpleName());
        this.mCacheDirectory = str;
    }

    private String decrypt(String str) {
        return this.mEncryption.decrypt(str);
    }

    private String encrypt(String str) {
        return this.mEncryption.encrypt(str);
    }

    private boolean initialize() {
        return IOUtils.createFolder(this.mCacheDirectory);
    }

    @Override // com.yodo1.nohttp.tools.CacheStore
    public boolean clear() {
        this.mLock.lock();
        try {
            return IOUtils.delFileOrFolder(this.mCacheDirectory);
        } finally {
            this.mLock.unlock();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.yodo1.nohttp.tools.CacheStore
    public CacheEntity get(String str) throws Throwable {
        BufferedReader bufferedReader;
        this.mLock.lock();
        String strUniqueKey = uniqueKey(str);
        BufferedReader bufferedReader2 = null;
        try {
            if (!TextUtils.isEmpty(strUniqueKey)) {
                File file = new File(this.mCacheDirectory, strUniqueKey);
                if (file.exists() && !file.isDirectory()) {
                    CacheEntity cacheEntity = new CacheEntity();
                    bufferedReader = new BufferedReader(new FileReader(file));
                    try {
                        try {
                            cacheEntity.setResponseHeadersJson(decrypt(bufferedReader.readLine()));
                            cacheEntity.setDataBase64(decrypt(bufferedReader.readLine()));
                            cacheEntity.setLocalExpireString(decrypt(bufferedReader.readLine()));
                            IOUtils.closeQuietly(bufferedReader);
                            this.mLock.unlock();
                            return cacheEntity;
                        } catch (Exception e) {
                            e = e;
                            IOUtils.delFileOrFolder(new File(this.mCacheDirectory, strUniqueKey));
                            Logger.e((Throwable) e);
                            IOUtils.closeQuietly(bufferedReader);
                            this.mLock.unlock();
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        IOUtils.closeQuietly(bufferedReader2);
                        this.mLock.unlock();
                        throw th;
                    }
                }
            }
            IOUtils.closeQuietly((Closeable) null);
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.closeQuietly(bufferedReader2);
            this.mLock.unlock();
            throw th;
        }
        this.mLock.unlock();
        return null;
    }

    @Override // com.yodo1.nohttp.tools.CacheStore
    public boolean remove(String str) {
        this.mLock.lock();
        try {
            return IOUtils.delFileOrFolder(new File(this.mCacheDirectory, uniqueKey(str)));
        } finally {
            this.mLock.unlock();
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0081: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:23:0x0081 */
    @Override // com.yodo1.nohttp.tools.CacheStore
    public CacheEntity replace(String str, CacheEntity cacheEntity) throws Throwable {
        BufferedWriter bufferedWriter;
        Closeable closeable;
        this.mLock.lock();
        String strUniqueKey = uniqueKey(str);
        Closeable closeable2 = null;
        try {
            try {
                if (TextUtils.isEmpty(strUniqueKey) || cacheEntity == null) {
                    IOUtils.closeQuietly((Closeable) null);
                } else {
                    initialize();
                    File file = new File(this.mCacheDirectory, strUniqueKey);
                    IOUtils.createNewFile(file);
                    bufferedWriter = new BufferedWriter(new FileWriter(file));
                    try {
                        bufferedWriter.write(encrypt(cacheEntity.getResponseHeadersJson()));
                        bufferedWriter.newLine();
                        bufferedWriter.write(encrypt(cacheEntity.getDataBase64()));
                        bufferedWriter.newLine();
                        bufferedWriter.write(encrypt(cacheEntity.getLocalExpireString()));
                        bufferedWriter.flush();
                        bufferedWriter.close();
                        IOUtils.closeQuietly(bufferedWriter);
                    } catch (Exception e) {
                        e = e;
                        IOUtils.delFileOrFolder(new File(this.mCacheDirectory, strUniqueKey));
                        Logger.e((Throwable) e);
                        IOUtils.closeQuietly(bufferedWriter);
                        this.mLock.unlock();
                        return null;
                    }
                }
                this.mLock.unlock();
                return cacheEntity;
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                IOUtils.closeQuietly(closeable2);
                this.mLock.unlock();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedWriter = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.closeQuietly(closeable2);
            this.mLock.unlock();
            throw th;
        }
    }
}
