package io.bidmachine.media3.exoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.audio.DefaultAudioSink;
import io.bidmachine.media3.exoplayer.audio.MediaCodecAudioRenderer;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter;
import io.bidmachine.media3.exoplayer.video.MediaCodecVideoRenderer;
import java.util.ArrayList;
import w7.c;

/* JADX INFO: loaded from: classes9.dex */
public class q implements n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f60356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.mediacodec.i f60357b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f60360e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f60362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f60363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f60364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f60365j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60358c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f60359d = 5000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.mediacodec.o f60361f = io.bidmachine.media3.exoplayer.mediacodec.o.f60112a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f60366k = -9223372036854775807L;

    public q(Context context) {
        this.f60356a = context;
        this.f60357b = new io.bidmachine.media3.exoplayer.mediacodec.i(context);
    }

    protected void a(Context context, int i10, io.bidmachine.media3.exoplayer.mediacodec.o oVar, boolean z10, AudioSink audioSink, Handler handler, io.bidmachine.media3.exoplayer.audio.o oVar2, ArrayList arrayList) {
        AudioSink audioSink2;
        Handler handler2;
        Class cls;
        Class cls2;
        Class cls3;
        String str;
        Context context2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        arrayList.add(new MediaCodecAudioRenderer(context, j(), oVar, z10, handler, oVar2, audioSink));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                audioSink2 = audioSink;
                handler2 = handler;
                cls = Handler.class;
                cls2 = io.bidmachine.media3.exoplayer.audio.o.class;
                cls3 = AudioSink.class;
                context2 = context;
                try {
                    i11 = size + 1;
                    try {
                        arrayList.add(size, (j4) Class.forName("io.bidmachine.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, io.bidmachine.media3.exoplayer.audio.o.class, AudioSink.class).newInstance(context2, handler2, oVar2, audioSink2));
                        str = "DefaultRenderersFactory";
                    } catch (ClassNotFoundException unused) {
                        str = "DefaultRenderersFactory";
                    }
                } catch (ClassNotFoundException unused2) {
                    str = "DefaultRenderersFactory";
                }
            } catch (Exception e10) {
                throw new IllegalStateException("Error instantiating MIDI extension", e10);
            }
        } catch (ClassNotFoundException unused3) {
            audioSink2 = audioSink;
            handler2 = handler;
            cls = Handler.class;
            cls2 = io.bidmachine.media3.exoplayer.audio.o.class;
            cls3 = AudioSink.class;
            str = "DefaultRenderersFactory";
            context2 = context;
        }
        try {
            Log.i(str, "Loaded MidiRenderer.");
        } catch (ClassNotFoundException unused4) {
            size = i11;
            i11 = size;
        }
        try {
            try {
                i12 = i11 + 1;
            } catch (ClassNotFoundException unused5) {
            }
            try {
                arrayList.add(i11, (j4) Class.forName("io.bidmachine.media3.decoder.opus.LibopusAudioRenderer").getConstructor(cls, cls2, cls3).newInstance(handler2, oVar2, audioSink2));
                Log.i(str, "Loaded LibopusAudioRenderer.");
            } catch (ClassNotFoundException unused6) {
                i11 = i12;
                i12 = i11;
            }
            try {
                try {
                    i13 = i12 + 1;
                    try {
                        arrayList.add(i12, (j4) Class.forName("io.bidmachine.media3.decoder.flac.LibflacAudioRenderer").getConstructor(cls, cls2, cls3).newInstance(handler2, oVar2, audioSink2));
                        Log.i(str, "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused7) {
                        i12 = i13;
                        i13 = i12;
                    }
                } catch (ClassNotFoundException unused8) {
                }
                try {
                    try {
                        i14 = i13 + 1;
                    } catch (ClassNotFoundException unused9) {
                    }
                    try {
                        arrayList.add(i13, (j4) Class.forName("io.bidmachine.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(cls, cls2, cls3).newInstance(handler2, oVar2, audioSink2));
                        Log.i(str, "Loaded FfmpegAudioRenderer.");
                    } catch (ClassNotFoundException unused10) {
                        i13 = i14;
                        i14 = i13;
                    }
                    try {
                        try {
                            i15 = i14 + 1;
                            try {
                                arrayList.add(i14, (j4) Class.forName("io.bidmachine.media3.decoder.iamf.LibiamfAudioRenderer").getConstructor(Context.class, cls, cls2, cls3).newInstance(context2, handler2, oVar2, audioSink2));
                                Log.i(str, "Loaded LibiamfAudioRenderer.");
                            } catch (ClassNotFoundException unused11) {
                                i14 = i15;
                                i15 = i14;
                            }
                        } catch (ClassNotFoundException unused12) {
                        }
                        try {
                            arrayList.add(i15, (j4) Class.forName("io.bidmachine.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(cls, cls2, cls3).newInstance(handler2, oVar2, audioSink2));
                            Log.i(str, "Loaded MpeghAudioRenderer.");
                        } catch (ClassNotFoundException unused13) {
                        } catch (Exception e11) {
                            throw new IllegalStateException("Error instantiating MPEG-H extension", e11);
                        }
                    } catch (Exception e12) {
                        throw new IllegalStateException("Error instantiating IAMF extension", e12);
                    }
                } catch (Exception e13) {
                    throw new IllegalStateException("Error instantiating FFmpeg extension", e13);
                }
            } catch (Exception e14) {
                throw new IllegalStateException("Error instantiating FLAC extension", e14);
            }
        } catch (Exception e15) {
            throw new IllegalStateException("Error instantiating Opus extension", e15);
        }
    }

    protected AudioSink b(Context context, boolean z10, boolean z11) {
        return new DefaultAudioSink.f(context).setEnableFloatOutput(z10).setEnableAudioTrackPlaybackParams(z11).build();
    }

    protected void c(Context context, int i10, ArrayList arrayList) {
        arrayList.add(new io.bidmachine.media3.exoplayer.video.spherical.b());
    }

    @Override // io.bidmachine.media3.exoplayer.n4
    public j4[] createRenderers(Handler handler, io.bidmachine.media3.exoplayer.video.f0 f0Var, io.bidmachine.media3.exoplayer.audio.o oVar, b8.h hVar, x7.b bVar) {
        ArrayList arrayList = new ArrayList();
        i(this.f60356a, this.f60358c, this.f60361f, this.f60360e, handler, f0Var, this.f60359d, arrayList);
        AudioSink audioSinkB = b(this.f60356a, this.f60362g, this.f60363h);
        if (audioSinkB != null) {
            a(this.f60356a, this.f60358c, this.f60361f, this.f60360e, audioSinkB, handler, oVar, arrayList);
        }
        h(this.f60356a, hVar, handler.getLooper(), this.f60358c, arrayList);
        e(this.f60356a, bVar, handler.getLooper(), this.f60358c, arrayList);
        c(this.f60356a, this.f60358c, arrayList);
        d(arrayList);
        f(this.f60356a, handler, this.f60358c, arrayList);
        return (j4[]) arrayList.toArray(new j4[0]);
    }

    @Override // io.bidmachine.media3.exoplayer.n4
    @Nullable
    public j4 createSecondaryRenderer(j4 j4Var, Handler handler, io.bidmachine.media3.exoplayer.video.f0 f0Var, io.bidmachine.media3.exoplayer.audio.o oVar, b8.h hVar, x7.b bVar) {
        if (j4Var.getTrackType() == 2) {
            return g(j4Var, this.f60356a, this.f60358c, this.f60361f, this.f60360e, handler, f0Var, this.f60359d);
        }
        return null;
    }

    protected void d(ArrayList arrayList) {
        arrayList.add(new w7.e(k(), null));
    }

    protected void e(Context context, x7.b bVar, Looper looper, int i10, ArrayList arrayList) {
        arrayList.add(new x7.c(bVar, looper));
        arrayList.add(new x7.c(bVar, looper));
    }

    public final q experimentalSetEnableMediaCodecVideoRendererPrewarming(boolean z10) {
        this.f60364i = z10;
        return this;
    }

    public final q experimentalSetLateThresholdToDropDecoderInputUs(long j10) {
        this.f60366k = j10;
        return this;
    }

    public final q experimentalSetMediaCodecAsyncCryptoFlagEnabled(boolean z10) {
        this.f60357b.experimentalSetAsyncCryptoFlagEnabled(z10);
        return this;
    }

    public final q experimentalSetParseAv1SampleDependencies(boolean z10) {
        this.f60365j = z10;
        return this;
    }

    protected void f(Context context, Handler handler, int i10, ArrayList arrayList) {
    }

    public final q forceDisableMediaCodecAsynchronousQueueing() {
        this.f60357b.forceDisableAsynchronous();
        return this;
    }

    public final q forceEnableMediaCodecAsynchronousQueueing() {
        this.f60357b.forceEnableAsynchronous();
        return this;
    }

    protected j4 g(j4 j4Var, Context context, int i10, io.bidmachine.media3.exoplayer.mediacodec.o oVar, boolean z10, Handler handler, io.bidmachine.media3.exoplayer.video.f0 f0Var, long j10) {
        if (this.f60364i && j4Var.getClass() == MediaCodecVideoRenderer.class) {
            return new MediaCodecVideoRenderer.c(context).setCodecAdapterFactory(j()).setMediaCodecSelector(oVar).setAllowedJoiningTimeMs(j10).setEnableDecoderFallback(z10).setEventHandler(handler).setEventListener(f0Var).setMaxDroppedFramesToNotify(50).experimentalSetParseAv1SampleDependencies(this.f60365j).experimentalSetLateThresholdToDropDecoderInputUs(this.f60366k).build();
        }
        return null;
    }

    protected void h(Context context, b8.h hVar, Looper looper, int i10, ArrayList arrayList) {
        arrayList.add(new b8.i(hVar, looper));
    }

    protected void i(Context context, int i10, io.bidmachine.media3.exoplayer.mediacodec.o oVar, boolean z10, Handler handler, io.bidmachine.media3.exoplayer.video.f0 f0Var, long j10, ArrayList arrayList) {
        int i11;
        int i12;
        arrayList.add(new MediaCodecVideoRenderer.c(context).setCodecAdapterFactory(j()).setMediaCodecSelector(oVar).setAllowedJoiningTimeMs(j10).setEnableDecoderFallback(z10).setEventHandler(handler).setEventListener(f0Var).setMaxDroppedFramesToNotify(50).experimentalSetParseAv1SampleDependencies(this.f60365j).experimentalSetLateThresholdToDropDecoderInputUs(this.f60366k).build());
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
            } catch (ClassNotFoundException unused) {
            }
            try {
                arrayList.add(size, (j4) Class.forName("io.bidmachine.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, io.bidmachine.media3.exoplayer.video.f0.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler, f0Var, 50));
                Log.i("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
            } catch (ClassNotFoundException unused2) {
                size = i11;
                i11 = size;
            }
            try {
                try {
                    i12 = i11 + 1;
                    try {
                        arrayList.add(i11, (j4) Class.forName("io.bidmachine.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, io.bidmachine.media3.exoplayer.video.f0.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler, f0Var, 50));
                        Log.i("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i11 = i12;
                        i12 = i11;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    arrayList.add(i12, (j4) Class.forName("io.bidmachine.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(Long.TYPE, Handler.class, io.bidmachine.media3.exoplayer.video.f0.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler, f0Var, 50));
                    Log.i("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused5) {
                } catch (Exception e10) {
                    throw new IllegalStateException("Error instantiating FFmpeg extension", e10);
                }
            } catch (Exception e11) {
                throw new IllegalStateException("Error instantiating AV1 extension", e11);
            }
        } catch (Exception e12) {
            throw new IllegalStateException("Error instantiating VP9 extension", e12);
        }
    }

    protected MediaCodecAdapter.Factory j() {
        return this.f60357b;
    }

    protected c.a k() {
        return c.a.f83089a;
    }

    public final q setAllowedVideoJoiningTimeMs(long j10) {
        this.f60359d = j10;
        return this;
    }

    public final q setEnableAudioFloatOutput(boolean z10) {
        this.f60362g = z10;
        return this;
    }

    public final q setEnableAudioTrackPlaybackParams(boolean z10) {
        this.f60363h = z10;
        return this;
    }

    public final q setEnableDecoderFallback(boolean z10) {
        this.f60360e = z10;
        return this;
    }

    public final q setExtensionRendererMode(int i10) {
        this.f60358c = i10;
        return this;
    }

    public final q setMediaCodecSelector(io.bidmachine.media3.exoplayer.mediacodec.o oVar) {
        this.f60361f = oVar;
        return this;
    }
}
