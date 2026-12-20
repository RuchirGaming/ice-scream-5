package com.yandex.mobile.ads.impl;

import java.util.Comparator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class adn {
    adn() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class a implements Comparator<com.yandex.mobile.ads.instream.model.b> {
        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(com.yandex.mobile.ads.instream.model.b bVar, com.yandex.mobile.ads.instream.model.b bVar2) {
            long value = bVar.getAdBreakPosition().getValue() - bVar2.getAdBreakPosition().getValue();
            if (value < 0) {
                return -1;
            }
            return value > 0 ? 1 : 0;
        }
    }
}
