package io.bidmachine.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.audio.AudioManagerCompat;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.audio.DefaultAudioSink;
import io.bidmachine.media3.exoplayer.audio.b;

/* JADX INFO: loaded from: classes9.dex */
public final class DefaultAudioOffloadSupportProvider implements DefaultAudioSink.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f58736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f58737b;

    @RequiresApi(29)
    private static final class Api29 {
        public static b getOffloadedPlaybackSupport(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? b.f58838d : new b.C0838b().setIsFormatSupported(true).setIsSpeedChangeSupported(z10).build();
        }
    }

    @RequiresApi(31)
    private static final class Api31 {
        public static b getOffloadedPlaybackSupport(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return b.f58838d;
            }
            return new b.C0838b().setIsFormatSupported(true).setIsGaplessSupported(Util.f58026a > 32 && playbackOffloadSupport == 2).setIsSpeedChangeSupported(z10).build();
        }
    }

    public DefaultAudioOffloadSupportProvider() {
        this(null);
    }

    private boolean a(Context context) {
        Boolean bool = this.f58737b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context != null) {
            String parameters = AudioManagerCompat.getAudioManager(context).getParameters("offloadVariableRateSupported");
            this.f58737b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        } else {
            this.f58737b = Boolean.FALSE;
        }
        return this.f58737b.booleanValue();
    }

    @Override // io.bidmachine.media3.exoplayer.audio.DefaultAudioSink.b
    public b getAudioOffloadSupport(Format format, io.bidmachine.media3.common.AudioAttributes audioAttributes) {
        Assertions.checkNotNull(format);
        Assertions.checkNotNull(audioAttributes);
        int i10 = Util.f58026a;
        if (i10 < 29 || format.F == -1) {
            return b.f58838d;
        }
        boolean zA = a(this.f58736a);
        int encoding = MimeTypes.getEncoding((String) Assertions.checkNotNull(format.f57309o), format.f57305k);
        if (encoding == 0 || i10 < Util.getApiLevelThatAudioFormatIntroducedAudioEncoding(encoding)) {
            return b.f58838d;
        }
        int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(format.E);
        if (audioTrackChannelConfig == 0) {
            return b.f58838d;
        }
        try {
            AudioFormat audioFormat = Util.getAudioFormat(format.F, audioTrackChannelConfig, encoding);
            return i10 >= 31 ? Api31.getOffloadedPlaybackSupport(audioFormat, audioAttributes.getAudioAttributesV21().f57214a, zA) : Api29.getOffloadedPlaybackSupport(audioFormat, audioAttributes.getAudioAttributesV21().f57214a, zA);
        } catch (IllegalArgumentException unused) {
            return b.f58838d;
        }
    }

    public DefaultAudioOffloadSupportProvider(@Nullable Context context) {
        this.f58736a = context;
    }
}
