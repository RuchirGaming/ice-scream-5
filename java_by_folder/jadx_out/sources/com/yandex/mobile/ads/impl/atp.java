package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VideoAdError;
import com.yandex.mobile.ads.video.tracking.Tracker;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class atp {

    public static class b<T> implements asp.a<T> {
        private final RequestListener<T> a;

        public b(RequestListener<T> requestListener) {
            this.a = requestListener;
        }

        @Override // com.yandex.mobile.ads.impl.aro.b
        public final void a(T t) {
            RequestListener<T> requestListener = this.a;
            if (requestListener != null) {
                requestListener.onSuccess(t);
            }
        }

        @Override // com.yandex.mobile.ads.impl.aro.a
        public final void a(arz arzVar) {
            VideoAdError videoAdErrorCreateInternalError;
            if (this.a != null) {
                if (arzVar instanceof ati) {
                    videoAdErrorCreateInternalError = VideoAdError.createNoAdError((ati) arzVar);
                } else if (arzVar instanceof atj) {
                    videoAdErrorCreateInternalError = VideoAdError.createInternalError((atj) arzVar);
                } else {
                    arl arlVar = arzVar.a;
                    if (arlVar == null) {
                        videoAdErrorCreateInternalError = VideoAdError.createConnectionError(arzVar.getMessage());
                    } else if (arlVar.a >= 500) {
                        videoAdErrorCreateInternalError = VideoAdError.createRetriableError("Server temporarily unavailable. Please, try again later.");
                    } else {
                        String str = "Network Error. ";
                        if (arlVar != null) {
                            str = ("Network Error.  Code: " + arlVar.a + ".") + " Data: \n" + new String(arlVar.b);
                        }
                        videoAdErrorCreateInternalError = VideoAdError.createInternalError(str);
                    }
                }
                this.a.onFailure(videoAdErrorCreateInternalError);
            }
        }
    }

    public static class a implements asp.a<Void> {
        private final Tracker.ErrorListener a;

        @Override // com.yandex.mobile.ads.impl.aro.b
        public final /* bridge */ /* synthetic */ void a(Object obj) {
        }

        public a(Tracker.ErrorListener errorListener) {
            this.a = errorListener;
        }

        @Override // com.yandex.mobile.ads.impl.aro.a
        public final void a(arz arzVar) {
            VideoAdError videoAdErrorCreateInternalError;
            Tracker.ErrorListener errorListener = this.a;
            if (errorListener != null) {
                if (arzVar == null) {
                    errorListener.onTrackingError(VideoAdError.createInternalError("Tracking error"));
                    return;
                }
                if (arzVar.a == null) {
                    videoAdErrorCreateInternalError = VideoAdError.createConnectionError(arzVar.getMessage());
                } else {
                    videoAdErrorCreateInternalError = VideoAdError.createInternalError("Tracking error");
                }
                this.a.onTrackingError(videoAdErrorCreateInternalError);
            }
        }
    }
}
