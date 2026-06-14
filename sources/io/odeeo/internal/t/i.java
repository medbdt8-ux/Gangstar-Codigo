package io.odeeo.internal.t;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public class i extends io.odeeo.internal.g.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final j f75064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f75065b;

    public i(Throwable th, @Nullable j jVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Decoder failed: ");
        sb2.append(jVar == null ? null : jVar.f75066a);
        super(sb2.toString(), th);
        this.f75064a = jVar;
        this.f75065b = g0.f74881a >= 21 ? a(th) : null;
    }

    @Nullable
    @RequiresApi(21)
    public static String a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
