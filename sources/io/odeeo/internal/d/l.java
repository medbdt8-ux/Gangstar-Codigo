package io.odeeo.internal.d;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import io.odeeo.internal.f.n;
import io.odeeo.internal.t.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class l implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f71064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.t.f f71065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f71066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f71067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f71068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.odeeo.internal.t.l f71069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f71070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f71071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f71072i;

    public l(Context context) {
        this.f71064a = context;
        this.f71065b = new io.odeeo.internal.t.f();
        this.f71066c = 0;
        this.f71067d = 5000L;
        this.f71069f = io.odeeo.internal.t.l.f75121a;
    }

    public void a(Context context, Handler handler, int i10, ArrayList<p0> arrayList) {
    }

    @Override // io.odeeo.internal.d.s0
    public p0[] createRenderers(Handler handler, io.odeeo.internal.t0.l lVar, io.odeeo.internal.f.g gVar, io.odeeo.internal.f0.m mVar, io.odeeo.internal.u.e eVar) {
        ArrayList<p0> arrayList = new ArrayList<>();
        a(this.f71064a, this.f71066c, this.f71069f, this.f71068e, handler, lVar, this.f71067d, arrayList);
        io.odeeo.internal.f.h hVarA = a(this.f71064a, this.f71070g, this.f71071h, this.f71072i);
        if (hVarA != null) {
            a(this.f71064a, this.f71066c, this.f71069f, this.f71068e, hVarA, handler, gVar, arrayList);
        }
        a(this.f71064a, mVar, handler.getLooper(), this.f71066c, arrayList);
        a(this.f71064a, eVar, handler.getLooper(), this.f71066c, arrayList);
        a(this.f71064a, this.f71066c, arrayList);
        a(this.f71064a, handler, this.f71066c, arrayList);
        return (p0[]) arrayList.toArray(new p0[0]);
    }

    public l experimentalSetImmediateCodecStartAfterFlushEnabled(boolean z10) {
        this.f71065b.experimentalSetImmediateCodecStartAfterFlushEnabled(z10);
        return this;
    }

    public l experimentalSetSynchronizeCodecInteractionsWithQueueingEnabled(boolean z10) {
        this.f71065b.experimentalSetSynchronizeCodecInteractionsWithQueueingEnabled(z10);
        return this;
    }

    public l forceDisableMediaCodecAsynchronousQueueing() {
        this.f71065b.forceDisableAsynchronous();
        return this;
    }

    public l forceEnableMediaCodecAsynchronousQueueing() {
        this.f71065b.forceEnableAsynchronous();
        return this;
    }

    public l setAllowedVideoJoiningTimeMs(long j10) {
        this.f71067d = j10;
        return this;
    }

    public l setEnableAudioFloatOutput(boolean z10) {
        this.f71070g = z10;
        return this;
    }

    public l setEnableAudioOffload(boolean z10) {
        this.f71072i = z10;
        return this;
    }

    public l setEnableAudioTrackPlaybackParams(boolean z10) {
        this.f71071h = z10;
        return this;
    }

    public l setEnableDecoderFallback(boolean z10) {
        this.f71068e = z10;
        return this;
    }

    public l setExtensionRendererMode(int i10) {
        this.f71066c = i10;
        return this;
    }

    public l setMediaCodecSelector(io.odeeo.internal.t.l lVar) {
        this.f71069f = lVar;
        return this;
    }

    public void a(Context context, int i10, io.odeeo.internal.t.l lVar, boolean z10, Handler handler, io.odeeo.internal.t0.l lVar2, long j10, ArrayList<p0> arrayList) {
        Handler handler2;
        Class cls;
        String str;
        int i11;
        arrayList.add(new io.odeeo.internal.t0.h(context, a(), lVar, j10, z10, handler, lVar2, 50));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                handler2 = handler;
                cls = Handler.class;
                try {
                    i11 = size + 1;
                    try {
                        arrayList.add(size, (p0) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, io.odeeo.internal.t0.l.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler2, lVar2, 50));
                        str = "DefaultRenderersFactory";
                    } catch (ClassNotFoundException unused) {
                        str = "DefaultRenderersFactory";
                    }
                } catch (ClassNotFoundException unused2) {
                    str = "DefaultRenderersFactory";
                    i11 = size;
                    arrayList.add(i11, (p0) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, cls, io.odeeo.internal.t0.l.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler2, lVar2, 50));
                    io.odeeo.internal.s0.p.i(str, "Loaded Libgav1VideoRenderer.");
                }
                try {
                    io.odeeo.internal.s0.p.i(str, "Loaded LibvpxVideoRenderer.");
                } catch (ClassNotFoundException unused3) {
                    size = i11;
                    i11 = size;
                }
            } catch (ClassNotFoundException unused4) {
                handler2 = handler;
                cls = Handler.class;
            }
            try {
                arrayList.add(i11, (p0) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, cls, io.odeeo.internal.t0.l.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler2, lVar2, 50));
                io.odeeo.internal.s0.p.i(str, "Loaded Libgav1VideoRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating AV1 extension", e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException("Error instantiating VP9 extension", e11);
        }
    }

    @Deprecated
    public l(Context context, int i10) {
        this(context, i10, 5000L);
    }

    @Deprecated
    public l(Context context, int i10, long j10) {
        this.f71064a = context;
        this.f71066c = i10;
        this.f71067d = j10;
        this.f71069f = io.odeeo.internal.t.l.f75121a;
        this.f71065b = new io.odeeo.internal.t.f();
    }

    public void a(Context context, int i10, io.odeeo.internal.t.l lVar, boolean z10, io.odeeo.internal.f.h hVar, Handler handler, io.odeeo.internal.f.g gVar, ArrayList<p0> arrayList) {
        io.odeeo.internal.f.h hVar2;
        Class cls;
        String str;
        int i11;
        int i12;
        arrayList.add(new io.odeeo.internal.f.q(context, a(), lVar, z10, handler, gVar, hVar));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                hVar2 = hVar;
                cls = Handler.class;
                try {
                    i11 = size + 1;
                    try {
                        arrayList.add(size, (p0) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, io.odeeo.internal.f.g.class, io.odeeo.internal.f.h.class).newInstance(handler, gVar, hVar2));
                        str = "DefaultRenderersFactory";
                        try {
                            io.odeeo.internal.s0.p.i(str, "Loaded LibopusAudioRenderer.");
                        } catch (ClassNotFoundException unused) {
                            size = i11;
                            i11 = size;
                        }
                    } catch (ClassNotFoundException unused2) {
                        str = "DefaultRenderersFactory";
                    }
                } catch (ClassNotFoundException unused3) {
                    str = "DefaultRenderersFactory";
                    i11 = size;
                    try {
                        i12 = i11 + 1;
                        arrayList.add(i11, (p0) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(cls, io.odeeo.internal.f.g.class, io.odeeo.internal.f.h.class).newInstance(handler, gVar, hVar2));
                        io.odeeo.internal.s0.p.i(str, "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused4) {
                    }
                    arrayList.add(i12, (p0) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(cls, io.odeeo.internal.f.g.class, io.odeeo.internal.f.h.class).newInstance(handler, gVar, hVar2));
                    io.odeeo.internal.s0.p.i(str, "Loaded FfmpegAudioRenderer.");
                }
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating Opus extension", e10);
            }
        } catch (ClassNotFoundException unused5) {
            hVar2 = hVar;
            cls = Handler.class;
        }
        try {
            i12 = i11 + 1;
            try {
                arrayList.add(i11, (p0) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(cls, io.odeeo.internal.f.g.class, io.odeeo.internal.f.h.class).newInstance(handler, gVar, hVar2));
                io.odeeo.internal.s0.p.i(str, "Loaded LibflacAudioRenderer.");
            } catch (ClassNotFoundException unused6) {
                i11 = i12;
                i12 = i11;
            }
            try {
                arrayList.add(i12, (p0) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(cls, io.odeeo.internal.f.g.class, io.odeeo.internal.f.h.class).newInstance(handler, gVar, hVar2));
                io.odeeo.internal.s0.p.i(str, "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused7) {
            } catch (Exception e11) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e11);
            }
        } catch (Exception e12) {
            throw new RuntimeException("Error instantiating FLAC extension", e12);
        }
    }

    public void a(Context context, io.odeeo.internal.f0.m mVar, Looper looper, int i10, ArrayList<p0> arrayList) {
        arrayList.add(new io.odeeo.internal.f0.n(mVar, looper));
    }

    public void a(Context context, io.odeeo.internal.u.e eVar, Looper looper, int i10, ArrayList<p0> arrayList) {
        arrayList.add(new io.odeeo.internal.u.f(eVar, looper));
    }

    public void a(Context context, int i10, ArrayList<p0> arrayList) {
        arrayList.add(new io.odeeo.internal.u0.b());
    }

    @Nullable
    public io.odeeo.internal.f.h a(Context context, boolean z10, boolean z11, boolean z12) {
        return new io.odeeo.internal.f.n(io.odeeo.internal.f.e.getCapabilities(context), new n.d(new io.odeeo.internal.f.f[0]), z10, z11, z12 ? 1 : 0);
    }

    public h.b a() {
        return this.f71065b;
    }
}
