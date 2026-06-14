package io.bidmachine.media3.exoplayer.audio;

import android.media.AudioAttributes;
import android.media.AudioTrack;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.audio.DefaultAudioSink;

/* JADX INFO: loaded from: classes9.dex */
public class y implements DefaultAudioSink.e {
    private AudioTrack a(AudioSink.a aVar, AudioAttributes audioAttributes, int i10) {
        return new AudioTrack(d(audioAttributes, aVar.f58733d), Util.getAudioFormat(aVar.f58731b, aVar.f58732c, aVar.f58730a), aVar.f58735f, 1, i10);
    }

    private AudioTrack b(AudioSink.a aVar, AudioAttributes audioAttributes, int i10) {
        AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(d(audioAttributes, aVar.f58733d)).setAudioFormat(Util.getAudioFormat(aVar.f58731b, aVar.f58732c, aVar.f58730a)).setTransferMode(1).setBufferSizeInBytes(aVar.f58735f).setSessionId(i10);
        if (Util.f58026a >= 29) {
            f(sessionId, aVar.f58734e);
        }
        return c(sessionId).build();
    }

    private android.media.AudioAttributes d(AudioAttributes audioAttributes, boolean z10) {
        return z10 ? e() : audioAttributes.getAudioAttributesV21().f57214a;
    }

    private android.media.AudioAttributes e() {
        return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
    }

    private void f(AudioTrack.Builder builder, boolean z10) {
        builder.setOffloadedPlayback(z10);
    }

    protected AudioTrack.Builder c(AudioTrack.Builder builder) {
        return builder;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.DefaultAudioSink.e
    public final AudioTrack getAudioTrack(AudioSink.a aVar, io.bidmachine.media3.common.AudioAttributes audioAttributes, int i10) {
        return Util.f58026a >= 23 ? b(aVar, audioAttributes, i10) : a(aVar, audioAttributes, i10);
    }
}
