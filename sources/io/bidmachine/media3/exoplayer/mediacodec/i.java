package io.bidmachine.media3.exoplayer.mediacodec;

import android.content.Context;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter;
import io.bidmachine.media3.exoplayer.mediacodec.b;
import io.bidmachine.media3.exoplayer.mediacodec.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements MediaCodecAdapter.Factory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f60102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.common.base.k f60103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.common.base.k f60104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f60105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f60106f;

    @Deprecated
    public i() {
        this.f60105e = 0;
        this.f60106f = false;
        this.f60102b = null;
        this.f60103c = null;
        this.f60104d = null;
    }

    private boolean a() {
        int i10 = Util.f58026a;
        if (i10 >= 31) {
            return true;
        }
        Context context = this.f60102b;
        return context != null && i10 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
    public MediaCodecAdapter createAdapter(MediaCodecAdapter.Configuration configuration) throws IOException {
        int i10;
        com.google.common.base.k kVar;
        if (Util.f58026a < 23 || !((i10 = this.f60105e) == 1 || (i10 == 0 && a()))) {
            return new v.b().createAdapter(configuration);
        }
        int trackType = MimeTypes.getTrackType(configuration.f59990c.f57309o);
        Log.i("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + Util.getTrackTypeString(trackType));
        com.google.common.base.k kVar2 = this.f60103c;
        b.C0844b c0844b = (kVar2 == null || (kVar = this.f60104d) == null) ? new b.C0844b(trackType) : new b.C0844b(kVar2, kVar);
        c0844b.experimentalSetAsyncCryptoFlagEnabled(this.f60106f);
        return c0844b.createAdapter(configuration);
    }

    public i experimentalSetAsyncCryptoFlagEnabled(boolean z10) {
        this.f60106f = z10;
        return this;
    }

    public i forceDisableAsynchronous() {
        this.f60105e = 2;
        return this;
    }

    public i forceEnableAsynchronous() {
        this.f60105e = 1;
        return this;
    }

    public i(Context context) {
        this(context, null, null);
    }

    public i(Context context, @Nullable com.google.common.base.k kVar, @Nullable com.google.common.base.k kVar2) {
        this.f60102b = context;
        this.f60105e = 0;
        this.f60106f = false;
        this.f60103c = kVar;
        this.f60104d = kVar2;
    }
}
