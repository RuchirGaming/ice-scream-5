package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class si implements ry {
    private static final Pattern a = Pattern.compile("(.+?)='(.*?)';", 32);
    private final CharsetDecoder b = Charset.forName(C.UTF8_NAME).newDecoder();
    private final CharsetDecoder c = Charset.forName(C.ISO88591_NAME).newDecoder();

    @Override // com.yandex.mobile.ads.impl.ry
    public final rx a(sa saVar) {
        ByteBuffer byteBuffer = (ByteBuffer) xu.b(saVar.b);
        String strA = a(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strA == null) {
            return new rx(new sk(bArr, null, null));
        }
        Matcher matcher = a.matcher(strA);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strD = yw.d(matcher.group(1));
            String strGroup = matcher.group(2);
            byte b = -1;
            int iHashCode = strD.hashCode();
            if (iHashCode != -315603473) {
                if (iHashCode == 1646559960 && strD.equals("streamtitle")) {
                    b = 0;
                }
            } else if (strD.equals("streamurl")) {
                b = 1;
            }
            if (b == 0) {
                str = strGroup;
            } else if (b == 1) {
                str2 = strGroup;
            }
        }
        return new rx(new sk(bArr, str, str2));
    }

    private String a(ByteBuffer byteBuffer) {
        try {
            String string = this.b.decode(byteBuffer).toString();
            this.b.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.b.reset();
            byteBuffer.rewind();
            try {
                return this.c.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.c.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.b.reset();
            byteBuffer.rewind();
            throw th;
        }
    }
}
