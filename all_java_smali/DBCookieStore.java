package com.yodo1.nohttp.cookie;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import com.yodo1.nohttp.Logger;
import com.yodo1.nohttp.db.BaseDao;
import com.yodo1.nohttp.db.Where;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class DBCookieStore extends BasicStore<DBCookieStore> {
    private static final int MAX_COOKIE_SIZE = 8888;
    private Context mContext;
    private BaseDao<CookieEntity> mCookieEntityDao;
    private CookieStoreListener mCookieStoreListener;
    private Lock mLock = new ReentrantLock();

    public interface CookieStoreListener {
        void onRemoveCookie(URI uri, HttpCookie httpCookie);

        void onSaveCookie(URI uri, HttpCookie httpCookie);
    }

    public DBCookieStore(Context context) {
        this.mContext = context;
    }

    private void checkInitialization() {
        this.mLock.lock();
        if (isEnable() && this.mCookieEntityDao == null) {
            this.mCookieEntityDao = new CookieEntityDao(this.mContext);
            this.mCookieEntityDao.delete(new Where("expiry", Where.Options.EQUAL, -1L).get());
        }
        this.mLock.unlock();
    }

    private URI getEffectiveURI(URI uri) {
        try {
            return new URI("http", uri.getHost(), uri.getPath(), null, null);
        } catch (URISyntaxException unused) {
            return uri;
        }
    }

    private void trimSize() {
        List<T> list;
        int iCount = this.mCookieEntityDao.count();
        if (iCount <= 8898 || (list = this.mCookieEntityDao.getList(null, null, Integer.toString(iCount - 8888), null)) == 0) {
            return;
        }
        this.mCookieEntityDao.delete(list);
    }

    @Override // java.net.CookieStore
    public void add(URI uri, HttpCookie httpCookie) {
        checkInitialization();
        this.mLock.lock();
        try {
            if (isEnable() && uri != null && httpCookie != null) {
                URI effectiveURI = getEffectiveURI(uri);
                if (this.mCookieStoreListener != null) {
                    this.mCookieStoreListener.onSaveCookie(effectiveURI, httpCookie);
                }
                this.mCookieEntityDao.replace(new CookieEntity(effectiveURI, httpCookie));
                trimSize();
            }
        } finally {
            this.mLock.unlock();
        }
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> get(URI uri) {
        checkInitialization();
        this.mLock.lock();
        if (uri != null) {
            try {
                if (isEnable()) {
                    URI effectiveURI = getEffectiveURI(uri);
                    Where where = new Where();
                    String host = effectiveURI.getHost();
                    if (!TextUtils.isEmpty(host)) {
                        Where whereOr = new Where(Constants.RequestParameters.DOMAIN, Where.Options.EQUAL, host).or(Constants.RequestParameters.DOMAIN, Where.Options.EQUAL, "." + host);
                        int iIndexOf = host.indexOf(".");
                        int iLastIndexOf = host.lastIndexOf(".");
                        if (iIndexOf > 0 && iLastIndexOf > iIndexOf) {
                            String strSubstring = host.substring(iIndexOf, host.length());
                            if (!TextUtils.isEmpty(strSubstring)) {
                                whereOr.or(Constants.RequestParameters.DOMAIN, Where.Options.EQUAL, strSubstring);
                            }
                        }
                        where.set(whereOr.get());
                    }
                    String path = effectiveURI.getPath();
                    if (!TextUtils.isEmpty(path)) {
                        Where whereOrNull = new Where("path", Where.Options.EQUAL, path).or("path", Where.Options.EQUAL, "/").orNull("path");
                        while (true) {
                            int iLastIndexOf2 = path.lastIndexOf("/");
                            if (iLastIndexOf2 <= 0) {
                                break;
                            }
                            path = path.substring(0, iLastIndexOf2);
                            whereOrNull.or("path", Where.Options.EQUAL, path);
                        }
                        whereOrNull.bracket();
                        where.and(whereOrNull);
                    }
                    where.or("uri", Where.Options.EQUAL, effectiveURI.toString());
                    List<T> list = this.mCookieEntityDao.getList(where.get(), null, null, null);
                    ArrayList arrayList = new ArrayList();
                    for (T t : list) {
                        if (!t.isExpired()) {
                            arrayList.add(t.toHttpCookie());
                        }
                    }
                    this.mLock.unlock();
                    return arrayList;
                }
            } catch (Throwable th) {
                this.mLock.unlock();
                throw th;
            }
        }
        List<HttpCookie> listEmptyList = Collections.emptyList();
        this.mLock.unlock();
        return listEmptyList;
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> getCookies() {
        List<HttpCookie> arrayList;
        checkInitialization();
        this.mLock.lock();
        try {
            if (isEnable()) {
                arrayList = new ArrayList<>();
                for (T t : this.mCookieEntityDao.getAll()) {
                    if (!t.isExpired()) {
                        arrayList.add(t.toHttpCookie());
                    }
                }
            } else {
                arrayList = Collections.emptyList();
            }
            this.mLock.unlock();
            return arrayList;
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    @Override // java.net.CookieStore
    public List<URI> getURIs() {
        List<URI> arrayList;
        checkInitialization();
        this.mLock.lock();
        try {
            if (isEnable()) {
                arrayList = new ArrayList<>();
                Iterator it = this.mCookieEntityDao.getAll().iterator();
                while (it.hasNext()) {
                    String uri = ((CookieEntity) it.next()).getUri();
                    if (!TextUtils.isEmpty(uri)) {
                        try {
                            arrayList.add(new URI(uri));
                        } catch (Throwable th) {
                            Logger.w(th);
                            this.mCookieEntityDao.delete("uri=" + uri);
                        }
                    }
                }
            } else {
                arrayList = Collections.emptyList();
            }
            this.mLock.unlock();
            return arrayList;
        } catch (Throwable th2) {
            this.mLock.unlock();
            throw th2;
        }
    }

    @Override // java.net.CookieStore
    public boolean remove(URI uri, HttpCookie httpCookie) {
        checkInitialization();
        this.mLock.lock();
        if (httpCookie != null) {
            try {
                if (isEnable()) {
                    if (this.mCookieStoreListener != null) {
                        this.mCookieStoreListener.onRemoveCookie(uri, httpCookie);
                    }
                    Where where = new Where("name", Where.Options.EQUAL, httpCookie.getName());
                    String domain = httpCookie.getDomain();
                    if (!TextUtils.isEmpty(domain)) {
                        where.and(Constants.RequestParameters.DOMAIN, Where.Options.EQUAL, domain);
                    }
                    String path = httpCookie.getPath();
                    if (!TextUtils.isEmpty(path)) {
                        if (path.length() > 1 && path.endsWith("/")) {
                            path = path.substring(0, path.length() - 1);
                        }
                        where.and("path", Where.Options.EQUAL, path);
                    }
                    return this.mCookieEntityDao.delete(where.toString());
                }
            } finally {
                this.mLock.unlock();
            }
        }
        return true;
    }

    @Override // java.net.CookieStore
    public boolean removeAll() {
        checkInitialization();
        this.mLock.lock();
        try {
            if (isEnable()) {
                return this.mCookieEntityDao.deleteAll();
            }
            return true;
        } finally {
            this.mLock.unlock();
        }
    }

    public CookieStore setCookieStoreListener(CookieStoreListener cookieStoreListener) {
        this.mCookieStoreListener = cookieStoreListener;
        return this;
    }
}
