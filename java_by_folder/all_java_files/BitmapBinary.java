package com.yodo1.nohttp;

import android.graphics.Bitmap;
import com.yodo1.nohttp.tools.IOUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class BitmapBinary extends BasicBinary {
    private Bitmap mBitmap;

    public BitmapBinary(Bitmap bitmap, String str) {
        this(bitmap, str, null);
    }

    public BitmapBinary(Bitmap bitmap, String str, String str2) {
        super(str, str2);
        if (bitmap == null) {
            throw new IllegalArgumentException("Bitmap is null: " + str);
        }
        if (!bitmap.isRecycled()) {
            this.mBitmap = bitmap;
            return;
        }
        throw new IllegalArgumentException("Bitmap is recycled: " + str + ", bitmap must be not recycled.");
    }

    public static byte[] bitmap2ByteArray(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        IOUtils.closeQuietly(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.yodo1.nohttp.BasicBinary
    public long getBinaryLength() {
        if (this.mBitmap.isRecycled()) {
            return 0L;
        }
        return bitmap2ByteArray(this.mBitmap).length;
    }

    @Override // com.yodo1.nohttp.BasicBinary
    protected InputStream getInputStream() {
        if (this.mBitmap.isRecycled()) {
            return null;
        }
        return new ByteArrayInputStream(bitmap2ByteArray(this.mBitmap));
    }
}
