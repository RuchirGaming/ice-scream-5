package com.yodo1.nohttp.cache;

import android.content.Context;
import com.ironsource.sdk.constants.Constants;
import com.yodo1.nohttp.db.BaseDao;
import com.yodo1.nohttp.db.Where;
import com.yodo1.nohttp.tools.CacheStore;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class DBCacheStore extends BasicCacheStore {
    private boolean mEnable;
    private Lock mLock;
    private BaseDao<CacheEntity> mManager;

    public DBCacheStore(Context context) {
        super(context);
        this.mEnable = true;
        this.mLock = new ReentrantLock();
        this.mManager = new CacheEntityDao(context);
    }

    @Override // com.yodo1.nohttp.tools.CacheStore
    public boolean clear() {
        this.mLock.lock();
        try {
            return this.mEnable && this.mManager.deleteAll();
        } finally {
            this.mLock.unlock();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.yodo1.nohttp.tools.CacheStore
    public CacheEntity get(String str) {
        this.mLock.lock();
        String strUniqueKey = uniqueKey(str);
        try {
            CacheEntity cacheEntity = null;
            if (this.mEnable) {
                List<T> list = this.mManager.getList(new Where(Constants.ParametersKeys.KEY, Where.Options.EQUAL, strUniqueKey).get(), null, null, null);
                if (list.size() > 0) {
                    cacheEntity = (CacheEntity) list.get(0);
                }
            }
            return cacheEntity;
        } finally {
            this.mLock.unlock();
        }
    }

    @Override // com.yodo1.nohttp.tools.CacheStore
    public boolean remove(String str) {
        this.mLock.lock();
        String strUniqueKey = uniqueKey(str);
        try {
            if (!this.mEnable) {
                return false;
            }
            return this.mManager.delete(new Where(Constants.ParametersKeys.KEY, Where.Options.EQUAL, strUniqueKey).toString());
        } finally {
            this.mLock.unlock();
        }
    }

    @Override // com.yodo1.nohttp.tools.CacheStore
    public CacheEntity replace(String str, CacheEntity cacheEntity) {
        this.mLock.lock();
        String strUniqueKey = uniqueKey(str);
        try {
            if (this.mEnable) {
                cacheEntity.setKey(strUniqueKey);
                this.mManager.replace(cacheEntity);
            }
            return cacheEntity;
        } finally {
            this.mLock.unlock();
        }
    }

    public CacheStore<CacheEntity> setEnable(boolean z) {
        this.mEnable = z;
        return this;
    }
}
