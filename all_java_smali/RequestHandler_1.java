package com.yodo1.nohttp.rest;

import android.os.SystemClock;
import com.yodo1.nohttp.BasicRequest;
import com.yodo1.nohttp.Connection;
import com.yodo1.nohttp.Headers;
import com.yodo1.nohttp.HttpConnection;
import com.yodo1.nohttp.NetworkExecutor;
import com.yodo1.nohttp.cache.CacheEntity;
import com.yodo1.nohttp.error.NotFoundCacheError;
import com.yodo1.nohttp.tools.CacheStore;
import com.yodo1.nohttp.tools.HeaderUtils;
import com.yodo1.nohttp.tools.IOUtils;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class RequestHandler {
    private CacheStore<CacheEntity> mCacheStore;
    private HttpConnection mHttpConnection;
    private Interceptor mInterceptor;

    /* JADX INFO: renamed from: com.yodo1.nohttp.rest.RequestHandler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$yodo1$nohttp$rest$CacheMode;

        static {
            int[] iArr = new int[CacheMode.values().length];
            $SwitchMap$com$yodo1$nohttp$rest$CacheMode = iArr;
            try {
                iArr[CacheMode.ONLY_READ_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$yodo1$nohttp$rest$CacheMode[CacheMode.ONLY_REQUEST_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$yodo1$nohttp$rest$CacheMode[CacheMode.NONE_CACHE_REQUEST_NETWORK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$yodo1$nohttp$rest$CacheMode[CacheMode.REQUEST_NETWORK_FAILED_READ_CACHE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$yodo1$nohttp$rest$CacheMode[CacheMode.DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static class Protocol {
        private byte[] body;
        private Exception exception;
        private boolean fromCache;
        private Headers headers;

        private Protocol() {
        }

        /* synthetic */ Protocol(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public RequestHandler(CacheStore<CacheEntity> cacheStore, HttpConnection httpConnection) {
        this.mCacheStore = cacheStore;
        this.mHttpConnection = httpConnection;
    }

    public RequestHandler(CacheStore<CacheEntity> cacheStore, NetworkExecutor networkExecutor) {
        this(cacheStore, new HttpConnection(networkExecutor));
    }

    public RequestHandler(CacheStore<CacheEntity> cacheStore, NetworkExecutor networkExecutor, Interceptor interceptor) {
        this.mCacheStore = cacheStore;
        this.mHttpConnection = new HttpConnection(networkExecutor);
        this.mInterceptor = interceptor;
    }

    private Protocol getHttpProtocol(BasicRequest<?> basicRequest) {
        Protocol protocol = new Protocol(null);
        Connection connection = this.mHttpConnection.getConnection(basicRequest);
        protocol.headers = connection.responseHeaders();
        protocol.exception = connection.exception();
        if (protocol.exception == null && connection.serverStream() != null) {
            try {
                protocol.body = IOUtils.toByteArray(connection.serverStream());
            } catch (IOException e) {
                protocol.exception = e;
            }
        }
        IOUtils.closeQuietly(connection);
        return protocol;
    }

    private void handleCache(String str, CacheMode cacheMode, CacheEntity cacheEntity, Protocol protocol) {
        long localExpires;
        CacheEntity cacheEntity2;
        if (protocol.exception == null) {
            if (protocol.headers.getResponseCode() == 304) {
                if (cacheEntity != null) {
                    protocol.fromCache = true;
                    protocol.headers = cacheEntity.getResponseHeaders();
                    protocol.headers.set(Headers.HEAD_KEY_RESPONSE_CODE, "304");
                    protocol.body = cacheEntity.getData();
                    return;
                }
                return;
            }
            if (cacheEntity != null) {
                if (protocol.fromCache) {
                    return;
                }
                cacheEntity.setLocalExpire(HeaderUtils.getLocalExpires(protocol.headers));
                cacheEntity.getResponseHeaders().setAll(protocol.headers);
                cacheEntity.setData(protocol.body);
                this.mCacheStore.replace(str, cacheEntity);
                return;
            }
            int i = AnonymousClass1.$SwitchMap$com$yodo1$nohttp$rest$CacheMode[cacheMode.ordinal()];
            if (i == 3 || i == 4) {
                localExpires = HeaderUtils.getLocalExpires(protocol.headers);
                cacheEntity2 = new CacheEntity();
                cacheEntity2.setResponseHeaders(protocol.headers);
                cacheEntity2.setData(protocol.body);
            } else {
                if (i != 5) {
                    return;
                }
                localExpires = HeaderUtils.getLocalExpires(protocol.headers);
                long lastModified = protocol.headers.getLastModified();
                if (localExpires <= 0 && lastModified <= 0) {
                    return;
                }
                cacheEntity2 = new CacheEntity();
                cacheEntity2.setResponseHeaders(protocol.headers);
                cacheEntity2.setData(protocol.body);
            }
            cacheEntity2.setLocalExpire(localExpires);
            this.mCacheStore.replace(str, cacheEntity2);
        }
    }

    private Protocol requestCacheOrNetwork(CacheMode cacheMode, CacheEntity cacheEntity, Request<?> request) {
        Protocol protocol;
        int i = AnonymousClass1.$SwitchMap$com$yodo1$nohttp$rest$CacheMode[cacheMode.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        setRequestCacheHeader(request, cacheEntity);
                        protocol = getHttpProtocol(request);
                        if (protocol.exception != null && cacheEntity != null) {
                            protocol.headers = cacheEntity.getResponseHeaders();
                            protocol.body = cacheEntity.getData();
                            protocol.fromCache = true;
                            protocol.exception = null;
                        }
                    } else {
                        if (i != 5) {
                            return null;
                        }
                        if (cacheEntity == null || cacheEntity.getLocalExpire() <= System.currentTimeMillis()) {
                            setRequestCacheHeader(request, cacheEntity);
                        } else {
                            protocol = new Protocol(anonymousClass1);
                            protocol.headers = cacheEntity.getResponseHeaders();
                            protocol.body = cacheEntity.getData();
                            protocol.fromCache = true;
                        }
                    }
                } else if (cacheEntity != null) {
                    protocol = new Protocol(anonymousClass1);
                    protocol.headers = cacheEntity.getResponseHeaders();
                    protocol.body = cacheEntity.getData();
                    protocol.fromCache = true;
                }
            }
            return getHttpProtocol(request);
        }
        protocol = new Protocol(anonymousClass1);
        if (cacheEntity == null) {
            protocol.exception = new NotFoundCacheError("The cache mode is ONLY_READ_CACHE, but did not find the cache.");
        } else {
            protocol.headers = cacheEntity.getResponseHeaders();
            protocol.body = cacheEntity.getData();
            protocol.fromCache = true;
        }
        return protocol;
    }

    private void setRequestCacheHeader(BasicRequest<?> basicRequest, CacheEntity cacheEntity) {
        if (cacheEntity == null) {
            basicRequest.getHeaders().remove("If-None-Match");
            basicRequest.getHeaders().remove("If-Modified-Since");
            return;
        }
        Headers responseHeaders = cacheEntity.getResponseHeaders();
        String eTag = responseHeaders.getETag();
        if (eTag != null) {
            basicRequest.getHeaders().set("If-None-Match", eTag);
        }
        long lastModified = responseHeaders.getLastModified();
        if (lastModified > 0) {
            basicRequest.getHeaders().set("If-Modified-Since", HeaderUtils.formatMillisToGMT(lastModified));
        }
    }

    public <T> Response<T> handle(Request<T> request) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.mInterceptor != null) {
            return this.mInterceptor.intercept(new RequestHandler(this.mCacheStore, this.mHttpConnection), request);
        }
        String cacheKey = request.getCacheKey();
        CacheMode cacheMode = request.getCacheMode();
        CacheEntity cacheEntity = this.mCacheStore.get(cacheKey);
        Protocol protocolRequestCacheOrNetwork = requestCacheOrNetwork(cacheMode, cacheEntity, request);
        handleCache(cacheKey, cacheMode, cacheEntity, protocolRequestCacheOrNetwork);
        T response = null;
        if (protocolRequestCacheOrNetwork.exception == null) {
            try {
                response = request.parseResponse(protocolRequestCacheOrNetwork.headers, protocolRequestCacheOrNetwork.body);
            } catch (Exception e) {
                protocolRequestCacheOrNetwork.exception = e;
            }
        }
        return new RestResponse(request, protocolRequestCacheOrNetwork.fromCache, protocolRequestCacheOrNetwork.headers, response, SystemClock.elapsedRealtime() - jElapsedRealtime, protocolRequestCacheOrNetwork.exception);
    }
}
