package com.yodo1.nohttp;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class ByteArrayBinary extends BasicBinary {
    private byte[] byteArray;

    public ByteArrayBinary(byte[] bArr, String str) {
        this(bArr, str, null);
    }

    public ByteArrayBinary(byte[] bArr, String str, String str2) {
        super(str, str2);
        if (bArr != null) {
            this.byteArray = bArr;
            return;
        }
        throw new IllegalArgumentException("ByteArray is null: " + str);
    }

    @Override // com.yodo1.nohttp.BasicBinary
    public long getBinaryLength() {
        return this.byteArray.length;
    }

    @Override // com.yodo1.nohttp.BasicBinary
    protected InputStream getInputStream() {
        return new ByteArrayInputStream(this.byteArray);
    }
}
