package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.b;
import com.google.android.exoplayer2.mediacodec.s;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements MediaCodecAdapter.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23112b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23113c;

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.a
    public MediaCodecAdapter createAdapter(MediaCodecAdapter.Configuration configuration) throws IOException {
        int i10;
        int i11 = Util.f25287a;
        if (i11 < 23 || ((i10 = this.f23112b) != 1 && (i10 != 0 || i11 < 31))) {
            return new s.b().createAdapter(configuration);
        }
        int trackType = MimeTypes.getTrackType(configuration.f23002c.f21098m);
        Log.i("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + Util.getTrackTypeString(trackType));
        return new b.C0308b(trackType, this.f23113c).createAdapter(configuration);
    }

    public void experimentalSetSynchronizeCodecInteractionsWithQueueingEnabled(boolean z10) {
        this.f23113c = z10;
    }

    public j forceDisableAsynchronous() {
        this.f23112b = 2;
        return this;
    }

    public j forceEnableAsynchronous() {
        this.f23112b = 1;
        return this;
    }
}
