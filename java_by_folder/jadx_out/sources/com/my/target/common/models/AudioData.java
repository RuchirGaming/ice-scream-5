package com.my.target.common.models;

import com.my.target.bt;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class AudioData extends bt<String> {
    private int bitrate;

    private AudioData(String str) {
        super(str);
    }

    public static AudioData newAudioData(String str) {
        return new AudioData(str);
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public void setBitrate(int i) {
        this.bitrate = i;
    }
}
