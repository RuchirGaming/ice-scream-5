package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class SQ extends AbstractRunnableC0722Kv {
    public static String[] A01 = {"ZvDtHAz5m48M18w3xVBvW9UUvAxUfTco", "Su9zcdtZ9ImnInrf0ILgVeApSeGsgvZI", "xXqvKIRF0PBjEGaR7TZ18ROMB", "m2Hewa3Z6gbURtNYV3SWt7DVdluwrYvz", "mWXUFmbAmKViJClAM9LXlAC", "0Y7AahKvzPLarINwhoocY8ezozCmsz", "5fBoxvqmYpNfoXwOAmWasRGE3QCsQXLn", "O4RwXCXfxOQMJWQD0Tqe5fA"};
    public final /* synthetic */ SK A00;

    public SQ(SK sk) {
        this.A00 = sk;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        if (!this.A00.A0L) {
            M5.A0F(1000, this.A00.A0F);
        }
        this.A00.postDelayed(this, 2000L);
        if (A01[2].length() == 24) {
            throw new RuntimeException();
        }
        A01[2] = "V75DU12eQT8nm";
    }
}
