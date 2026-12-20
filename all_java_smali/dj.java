package com.my.target;

import android.content.Context;
import android.content.SharedPreferences;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class dj implements CookieStore {
    private final SharedPreferences fg;
    private final Map<URI, Set<HttpCookie>> fh = new HashMap();

    dj(Context context) {
        this.fg = context.getSharedPreferences("mytarget_httpcookie_prefs", 0);
        cP();
    }

    private static URI a(URI uri, HttpCookie httpCookie) {
        if (httpCookie.getDomain() == null) {
            return uri;
        }
        String domain = httpCookie.getDomain();
        if (domain.charAt(0) == '.') {
            domain = domain.substring(1);
        }
        try {
            return new URI(uri.getScheme() == null ? "http" : uri.getScheme(), domain, httpCookie.getPath() == null ? "/" : httpCookie.getPath(), null);
        } catch (Throwable th) {
            ae.a(th.getMessage());
            return uri;
        }
    }

    private List<HttpCookie> a(URI uri) {
        HashSet hashSet = new HashSet();
        for (Map.Entry<URI, Set<HttpCookie>> entry : this.fh.entrySet()) {
            URI key = entry.getKey();
            if (d(key.getHost(), uri.getHost()) && e(key.getPath(), uri.getPath())) {
                hashSet.addAll(entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            HttpCookie httpCookie = (HttpCookie) it.next();
            if (httpCookie.hasExpired()) {
                arrayList.add(httpCookie);
                it.remove();
            }
        }
        if (!arrayList.isEmpty()) {
            a(uri, arrayList);
        }
        return new ArrayList(hashSet);
    }

    private void a(URI uri, List<HttpCookie> list) {
        SharedPreferences.Editor editorEdit = this.fg.edit();
        Iterator<HttpCookie> it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove(uri.toString() + "|" + it.next().getName());
        }
        editorEdit.apply();
    }

    private void b(URI uri, HttpCookie httpCookie) {
        SharedPreferences.Editor editorEdit = this.fg.edit();
        editorEdit.putString(uri.toString() + "|" + httpCookie.getName(), new dk().a(httpCookie));
        editorEdit.apply();
    }

    private void c(URI uri, HttpCookie httpCookie) {
        SharedPreferences.Editor editorEdit = this.fg.edit();
        editorEdit.remove(uri.toString() + "|" + httpCookie.getName());
        editorEdit.apply();
    }

    private void cP() {
        for (Map.Entry<String, ?> entry : this.fg.getAll().entrySet()) {
            try {
                URI uri = new URI(entry.getKey().split("\\|", 2)[0]);
                HttpCookie httpCookieQ = new dk().Q((String) entry.getValue());
                Set<HttpCookie> hashSet = this.fh.get(uri);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                    this.fh.put(uri, hashSet);
                }
                hashSet.add(httpCookieQ);
            } catch (Throwable th) {
                ae.a(th.getMessage());
            }
        }
    }

    private void cQ() {
        this.fg.edit().clear().apply();
    }

    private boolean d(String str, String str2) {
        if (!str2.equals(str)) {
            if (!str2.endsWith("." + str)) {
                return false;
            }
        }
        return true;
    }

    private boolean e(String str, String str2) {
        return str2.equals(str) || (str2.startsWith(str) && str.charAt(str.length() - 1) == '/') || (str2.startsWith(str) && str2.substring(str.length()).charAt(0) == '/');
    }

    @Override // java.net.CookieStore
    public synchronized void add(URI uri, HttpCookie httpCookie) {
        URI uriA = a(uri, httpCookie);
        Set<HttpCookie> hashSet = this.fh.get(uriA);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.fh.put(uriA, hashSet);
        }
        hashSet.remove(httpCookie);
        hashSet.add(httpCookie);
        b(uriA, httpCookie);
    }

    @Override // java.net.CookieStore
    public synchronized List<HttpCookie> get(URI uri) {
        return a(uri);
    }

    @Override // java.net.CookieStore
    public synchronized List<HttpCookie> getCookies() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<URI> it = this.fh.keySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(a(it.next()));
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    public synchronized List<URI> getURIs() {
        return new ArrayList(this.fh.keySet());
    }

    @Override // java.net.CookieStore
    public synchronized boolean remove(URI uri, HttpCookie httpCookie) {
        boolean z;
        Set<HttpCookie> set = this.fh.get(uri);
        z = set != null && set.remove(httpCookie);
        if (z) {
            c(uri, httpCookie);
        }
        return z;
    }

    @Override // java.net.CookieStore
    public synchronized boolean removeAll() {
        this.fh.clear();
        cQ();
        return true;
    }
}
