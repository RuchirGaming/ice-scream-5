package com.yodo1.nohttp;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class FileBinary extends BasicBinary {
    private File mFile;

    public FileBinary(File file) {
        this(file, file.getName(), null);
    }

    public FileBinary(File file, String str) {
        this(file, str, null);
    }

    public FileBinary(File file, String str, String str2) {
        super(str, str2);
        if (file == null) {
            throw new IllegalArgumentException("File is null: " + str);
        }
        if (file.exists()) {
            this.mFile = file;
            return;
        }
        throw new IllegalArgumentException("File not found: " + str);
    }

    @Override // com.yodo1.nohttp.BasicBinary
    public long getBinaryLength() {
        return this.mFile.length();
    }

    @Override // com.yodo1.nohttp.BasicBinary
    protected InputStream getInputStream() {
        return new FileInputStream(this.mFile);
    }
}
