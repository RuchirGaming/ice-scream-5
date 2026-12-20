package com.yandex.metrica;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class k implements MetricaService.c {
    final /* synthetic */ MetricaService a;

    k(MetricaService metricaService) {
        this.a = metricaService;
    }

    @Override // com.yandex.metrica.MetricaService.c
    public void a(int i) {
        this.a.stopSelfResult(i);
    }
}
