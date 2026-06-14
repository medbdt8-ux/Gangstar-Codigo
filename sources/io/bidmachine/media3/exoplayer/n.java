package io.bidmachine.media3.exoplayer;

import android.content.Context;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.k4;
import io.bidmachine.media3.exoplayer.n;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class n implements k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j4[] f60122a;

    public static final class b implements k4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n4 f60123a;

        class a implements io.bidmachine.media3.exoplayer.video.f0 {
            a() {
            }

            @Override // io.bidmachine.media3.exoplayer.video.f0
            public /* bridge */ /* synthetic */ void onDroppedFrames(int i10, long j10) {
                super.onDroppedFrames(i10, j10);
            }

            @Override // io.bidmachine.media3.exoplayer.video.f0
            public /* bridge */ /* synthetic */ void onRenderedFirstFrame(Object obj, long j10) {
                super.onRenderedFirstFrame(obj, j10);
            }

            @Override // io.bidmachine.media3.exoplayer.video.f0
            public /* bridge */ /* synthetic */ void onVideoCodecError(Exception exc) {
                super.onVideoCodecError(exc);
            }

            @Override // io.bidmachine.media3.exoplayer.video.f0
            public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(String str, long j10, long j11) {
                super.onVideoDecoderInitialized(str, j10, j11);
            }

            @Override // io.bidmachine.media3.exoplayer.video.f0
            public /* bridge */ /* synthetic */ void onVideoDecoderReleased(String str) {
                super.onVideoDecoderReleased(str);
            }

            @Override // io.bidmachine.media3.exoplayer.video.f0
            public /* bridge */ /* synthetic */ void onVideoDisabled(i iVar) {
                super.onVideoDisabled(iVar);
            }

            @Override // io.bidmachine.media3.exoplayer.video.f0
            public /* bridge */ /* synthetic */ void onVideoEnabled(i iVar) {
                super.onVideoEnabled(iVar);
            }

            @Override // io.bidmachine.media3.exoplayer.video.f0
            public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(long j10, int i10) {
                super.onVideoFrameProcessingOffset(j10, i10);
            }

            @Override // io.bidmachine.media3.exoplayer.video.f0
            public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(Format format, @Nullable j jVar) {
                super.onVideoInputFormatChanged(format, jVar);
            }

            @Override // io.bidmachine.media3.exoplayer.video.f0
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
                super.onVideoSizeChanged(videoSize);
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.n$b$b, reason: collision with other inner class name */
        class C0845b implements io.bidmachine.media3.exoplayer.audio.o {
            C0845b() {
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onAudioCodecError(Exception exc) {
                super.onAudioCodecError(exc);
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(String str, long j10, long j11) {
                super.onAudioDecoderInitialized(str, j10, j11);
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onAudioDecoderReleased(String str) {
                super.onAudioDecoderReleased(str);
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onAudioDisabled(i iVar) {
                super.onAudioDisabled(iVar);
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onAudioEnabled(i iVar) {
                super.onAudioEnabled(iVar);
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(Format format, @Nullable j jVar) {
                super.onAudioInputFormatChanged(format, jVar);
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(long j10) {
                super.onAudioPositionAdvancing(j10);
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onAudioSinkError(Exception exc) {
                super.onAudioSinkError(exc);
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onAudioTrackInitialized(AudioSink.a aVar) {
                super.onAudioTrackInitialized(aVar);
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onAudioTrackReleased(AudioSink.a aVar) {
                super.onAudioTrackReleased(aVar);
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onAudioUnderrun(int i10, long j10, long j11) {
                super.onAudioUnderrun(i10, j10, j11);
            }

            @Override // io.bidmachine.media3.exoplayer.audio.o
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
                super.onSkipSilenceEnabledChanged(z10);
            }
        }

        public b(Context context) {
            this.f60123a = new q(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c(CueGroup cueGroup) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void d(io.bidmachine.media3.common.r rVar) {
        }

        @Override // io.bidmachine.media3.exoplayer.k4.a
        public n createRendererCapabilitiesList() {
            return new n(this.f60123a.createRenderers(Util.createHandlerForCurrentOrMainLooper(), new a(), new C0845b(), new b8.h() { // from class: io.bidmachine.media3.exoplayer.o
                @Override // b8.h
                public final void onCues(CueGroup cueGroup) {
                    n.b.c(cueGroup);
                }
            }, new x7.b() { // from class: io.bidmachine.media3.exoplayer.p
                @Override // x7.b
                public final void onMetadata(io.bidmachine.media3.common.r rVar) {
                    n.b.d(rVar);
                }
            }));
        }

        public b(n4 n4Var) {
            this.f60123a = n4Var;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.k4
    public RendererCapabilities[] getRendererCapabilities() {
        RendererCapabilities[] rendererCapabilitiesArr = new RendererCapabilities[this.f60122a.length];
        int i10 = 0;
        while (true) {
            j4[] j4VarArr = this.f60122a;
            if (i10 >= j4VarArr.length) {
                return rendererCapabilitiesArr;
            }
            rendererCapabilitiesArr[i10] = j4VarArr[i10].getCapabilities();
            i10++;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.k4
    public void release() {
        for (j4 j4Var : this.f60122a) {
            j4Var.release();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.k4
    public int size() {
        return this.f60122a.length;
    }

    private n(j4[] j4VarArr) {
        this.f60122a = (j4[]) Arrays.copyOf(j4VarArr, j4VarArr.length);
        for (int i10 = 0; i10 < j4VarArr.length; i10++) {
            this.f60122a[i10].init(i10, r7.b2.f82171d, io.bidmachine.media3.common.util.f.f58065a);
        }
    }
}
