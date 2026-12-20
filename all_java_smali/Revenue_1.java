package com.yandex.metrica;

import com.yandex.metrica.impl.ob.Dz;
import com.yandex.metrica.impl.ob.Ez;
import com.yandex.metrica.impl.ob.Iz;
import java.util.Currency;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Revenue {
    public final Currency currency;
    public final String payload;

    @Deprecated
    public final Double price;
    public final Long priceMicros;
    public final String productID;
    public final Integer quantity;
    public final Receipt receipt;

    public static class Receipt {
        public final String data;
        public final String signature;

        public static class Builder {
            private String a;
            private String b;

            Builder() {
            }

            public Receipt build() {
                return new Receipt(this);
            }

            public Builder withData(String str) {
                this.a = str;
                return this;
            }

            public Builder withSignature(String str) {
                this.b = str;
                return this;
            }
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        private Receipt(Builder builder) {
            this.data = builder.a;
            this.signature = builder.b;
        }
    }

    @Deprecated
    public static Builder newBuilder(double d, Currency currency) {
        return new Builder(d, currency);
    }

    public static Builder newBuilderWithMicros(long j, Currency currency) {
        return new Builder(j, currency);
    }

    private Revenue(Builder builder) {
        this.price = builder.b;
        this.priceMicros = builder.c;
        this.currency = builder.d;
        this.quantity = builder.e;
        this.productID = builder.f;
        this.payload = builder.g;
        this.receipt = builder.h;
    }

    public static class Builder {
        private static final Iz<Currency> a = new Ez(new Dz("revenue currency"));
        Double b;
        Long c;
        Currency d;
        Integer e;
        String f;
        String g;
        Receipt h;

        Builder(double d, Currency currency) {
            a.a(currency);
            this.b = Double.valueOf(d);
            this.d = currency;
        }

        public Revenue build() {
            return new Revenue(this);
        }

        public Builder withPayload(String str) {
            this.g = str;
            return this;
        }

        public Builder withProductID(String str) {
            this.f = str;
            return this;
        }

        public Builder withQuantity(Integer num) {
            this.e = num;
            return this;
        }

        public Builder withReceipt(Receipt receipt) {
            this.h = receipt;
            return this;
        }

        Builder(long j, Currency currency) {
            a.a(currency);
            this.c = Long.valueOf(j);
            this.d = currency;
        }
    }
}
