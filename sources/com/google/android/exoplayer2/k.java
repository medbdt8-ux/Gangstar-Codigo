package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.audio.AudioCapabilities;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.android.exoplayer2.audio.MediaCodecAudioRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.video.MediaCodecVideoRenderer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class k implements j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22968a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22972e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f22976i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.mediacodec.j f22969b = new com.google.android.exoplayer2.mediacodec.j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22970c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f22971d = 5000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.exoplayer2.mediacodec.m f22973f = com.google.android.exoplayer2.mediacodec.m.f23119a;

    public k(Context context) {
        this.f22968a = context;
    }

    protected void a(Context context, int i10, com.google.android.exoplayer2.mediacodec.m mVar, boolean z10, AudioSink audioSink, Handler handler, com.google.android.exoplayer2.audio.m mVar2, ArrayList arrayList) {
        int i11;
        AudioSink audioSink2;
        Handler handler2;
        String str;
        int i12;
        int i13;
        arrayList.add(new MediaCodecAudioRenderer(context, h(), mVar, z10, handler, mVar2, audioSink));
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
                try {
                    arrayList.add(size, (h3) Class.forName("com.google.android.exoplayer2.decoder.midi.MidiRenderer").getConstructor(null).newInstance(null));
                    Log.i("DefaultRenderersFactory", "Loaded MidiRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i11;
                    i11 = size;
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    audioSink2 = audioSink;
                    handler2 = handler;
                    str = "DefaultRenderersFactory";
                    try {
                        i12 = i11 + 1;
                        try {
                            arrayList.add(i11, (h3) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.m.class, AudioSink.class).newInstance(handler2, mVar2, audioSink2));
                            Log.i(str, "Loaded LibopusAudioRenderer.");
                        } catch (ClassNotFoundException unused3) {
                            i11 = i12;
                            i12 = i11;
                        }
                    } catch (ClassNotFoundException unused4) {
                    }
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating Opus extension", e10);
                }
            } catch (ClassNotFoundException unused5) {
                audioSink2 = audioSink;
                handler2 = handler;
                str = "DefaultRenderersFactory";
            }
            try {
                try {
                    i13 = i12 + 1;
                    try {
                        arrayList.add(i12, (h3) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.m.class, AudioSink.class).newInstance(handler2, mVar2, audioSink2));
                        Log.i(str, "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused6) {
                        i12 = i13;
                        i13 = i12;
                    }
                } catch (Exception e11) {
                    throw new RuntimeException("Error instantiating FLAC extension", e11);
                }
            } catch (ClassNotFoundException unused7) {
            }
            try {
                arrayList.add(i13, (h3) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.m.class, AudioSink.class).newInstance(handler2, mVar2, audioSink2));
                Log.i(str, "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused8) {
            } catch (Exception e12) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e12);
            }
        } catch (Exception e13) {
            throw new RuntimeException("Error instantiating MIDI extension", e13);
        }
    }

    protected AudioSink b(Context context, boolean z10, boolean z11, boolean z12) {
        return new DefaultAudioSink.e().setAudioCapabilities(AudioCapabilities.getCapabilities(context)).setEnableFloatOutput(z10).setEnableAudioTrackPlaybackParams(z11).setOffloadMode(z12 ? 1 : 0).build();
    }

    protected void c(Context context, int i10, ArrayList arrayList) {
        arrayList.add(new com.google.android.exoplayer2.video.spherical.b());
    }

    @Override // com.google.android.exoplayer2.j3
    public h3[] createRenderers(Handler handler, com.google.android.exoplayer2.video.p pVar, com.google.android.exoplayer2.audio.m mVar, z2.o oVar, p2.d dVar) {
        ArrayList arrayList = new ArrayList();
        g(this.f22968a, this.f22970c, this.f22973f, this.f22972e, handler, pVar, this.f22971d, arrayList);
        AudioSink audioSinkB = b(this.f22968a, this.f22974g, this.f22975h, this.f22976i);
        if (audioSinkB != null) {
            a(this.f22968a, this.f22970c, this.f22973f, this.f22972e, audioSinkB, handler, mVar, arrayList);
        }
        f(this.f22968a, oVar, handler.getLooper(), this.f22970c, arrayList);
        d(this.f22968a, dVar, handler.getLooper(), this.f22970c, arrayList);
        c(this.f22968a, this.f22970c, arrayList);
        e(this.f22968a, handler, this.f22970c, arrayList);
        return (h3[]) arrayList.toArray(new h3[0]);
    }

    protected void d(Context context, p2.d dVar, Looper looper, int i10, ArrayList arrayList) {
        arrayList.add(new com.google.android.exoplayer2.metadata.a(dVar, looper));
    }

    protected void e(Context context, Handler handler, int i10, ArrayList arrayList) {
    }

    public k experimentalSetSynchronizeCodecInteractionsWithQueueingEnabled(boolean z10) {
        this.f22969b.experimentalSetSynchronizeCodecInteractionsWithQueueingEnabled(z10);
        return this;
    }

    protected void f(Context context, z2.o oVar, Looper looper, int i10, ArrayList arrayList) {
        arrayList.add(new z2.p(oVar, looper));
    }

    public k forceDisableMediaCodecAsynchronousQueueing() {
        this.f22969b.forceDisableAsynchronous();
        return this;
    }

    public k forceEnableMediaCodecAsynchronousQueueing() {
        this.f22969b.forceEnableAsynchronous();
        return this;
    }

    protected void g(Context context, int i10, com.google.android.exoplayer2.mediacodec.m mVar, boolean z10, Handler handler, com.google.android.exoplayer2.video.p pVar, long j10, ArrayList arrayList) {
        Handler handler2;
        Class cls;
        String str;
        int i11;
        arrayList.add(new MediaCodecVideoRenderer(context, h(), mVar, j10, z10, handler, pVar, 50));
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
                        arrayList.add(size, (h3) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, com.google.android.exoplayer2.video.p.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler2, pVar, 50));
                        str = "DefaultRenderersFactory";
                        try {
                            Log.i(str, "Loaded LibvpxVideoRenderer.");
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
                    arrayList.add(i11, (h3) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, cls, com.google.android.exoplayer2.video.p.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler2, pVar, 50));
                    Log.i(str, "Loaded Libgav1VideoRenderer.");
                }
            } catch (ClassNotFoundException unused4) {
                handler2 = handler;
                cls = Handler.class;
            }
            try {
                arrayList.add(i11, (h3) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, cls, com.google.android.exoplayer2.video.p.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler2, pVar, 50));
                Log.i(str, "Loaded Libgav1VideoRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating AV1 extension", e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException("Error instantiating VP9 extension", e11);
        }
    }

    protected MediaCodecAdapter.a h() {
        return this.f22969b;
    }

    public k setAllowedVideoJoiningTimeMs(long j10) {
        this.f22971d = j10;
        return this;
    }

    public k setEnableAudioFloatOutput(boolean z10) {
        this.f22974g = z10;
        return this;
    }

    public k setEnableAudioOffload(boolean z10) {
        this.f22976i = z10;
        return this;
    }

    public k setEnableAudioTrackPlaybackParams(boolean z10) {
        this.f22975h = z10;
        return this;
    }

    public k setEnableDecoderFallback(boolean z10) {
        this.f22972e = z10;
        return this;
    }

    public k setExtensionRendererMode(int i10) {
        this.f22970c = i10;
        return this;
    }

    public k setMediaCodecSelector(com.google.android.exoplayer2.mediacodec.m mVar) {
        this.f22973f = mVar;
        return this;
    }
}
