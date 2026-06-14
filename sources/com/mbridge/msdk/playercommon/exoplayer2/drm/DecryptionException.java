package com.mbridge.msdk.playercommon.exoplayer2.drm;

/* JADX INFO: loaded from: classes7.dex */
public class DecryptionException extends Exception {
    public final int errorCode;

    public DecryptionException(int i10, String str) {
        super(str);
        this.errorCode = i10;
    }
}
