package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t;
import java.io.IOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class o {
    @NotNull
    public static final t.a.AbstractC0645a a(@NotNull Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        return e10 instanceof UnknownHostException ? t.a.AbstractC0645a.q.f50221a : e10 instanceof SocketException ? t.a.AbstractC0645a.i.f50213a : e10 instanceof SSLHandshakeException ? t.a.AbstractC0645a.j.f50214a : e10 instanceof IOException ? t.a.AbstractC0645a.f.f50210a : e10 instanceof SecurityException ? t.a.AbstractC0645a.g.f50211a : e10 instanceof p ? t.a.AbstractC0645a.m.f50217a : e10 instanceof NumberFormatException ? t.a.AbstractC0645a.l.f50216a : t.a.AbstractC0645a.r.f50222a;
    }
}
