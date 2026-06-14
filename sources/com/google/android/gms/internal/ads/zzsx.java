package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class zzsx extends zzhf {
    public final int zza;

    public zzsx(Throwable th, @Nullable zzsy zzsyVar) {
        int errorCode;
        super("Decoder failed: ".concat(String.valueOf(zzsyVar == null ? null : zzsyVar.zza)), th);
        if (th instanceof MediaCodec.CodecException) {
            MediaCodec.CodecException codecException = (MediaCodec.CodecException) th;
            codecException.getDiagnosticInfo();
            errorCode = codecException.getErrorCode();
        } else {
            errorCode = 0;
        }
        this.zza = errorCode;
    }
}
