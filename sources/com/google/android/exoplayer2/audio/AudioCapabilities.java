package com.google.android.exoplayer2.audio;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.z5;
import com.google.common.primitives.Ints;
import com.ironsource.C3411b4;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class AudioCapabilities {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AudioCapabilities f21439c = new AudioCapabilities(new int[]{2}, 8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AudioCapabilities f21440d = new AudioCapabilities(new int[]{2, 5, 6}, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ImmutableMap f21441e = new ImmutableMap.b().put(5, 6).put(17, 6).put(7, 6).put(18, 6).put(6, 8).put(8, 8).put(14, 8).buildOrThrow();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f21442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21443b;

    @RequiresApi(29)
    private static final class Api29 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final android.media.AudioAttributes f21444a = new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build();

        @DoNotInline
        public static int[] getDirectPlaybackSupportedEncodings() {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            z5 it = AudioCapabilities.f21441e.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(num.intValue()).setSampleRate(androidx.media3.extractor.OpusUtil.SAMPLE_RATE).build(), f21444a)) {
                    aVarBuilder.add((Object) num);
                }
            }
            aVarBuilder.add((Object) 2);
            return Ints.toArray(aVarBuilder.build());
        }

        @DoNotInline
        public static int getMaxSupportedChannelCountForPassthrough(int i10, int i11) {
            for (int i12 = 8; i12 > 0; i12--) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(Util.getAudioTrackChannelConfig(i12)).build(), f21444a)) {
                    return i12;
                }
            }
            return 0;
        }
    }

    public AudioCapabilities(@Nullable int[] iArr, int i10) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f21442a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f21442a = new int[0];
        }
        this.f21443b = i10;
    }

    private static boolean b() {
        if (Util.f25287a >= 17) {
            String str = Util.f25289c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                return true;
            }
        }
        return false;
    }

    static AudioCapabilities c(Context context, Intent intent) {
        return (b() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) ? f21440d : (Util.f25287a < 29 || !(Util.isTv(context) || Util.isAutomotive(context))) ? (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f21439c : new AudioCapabilities(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8)) : new AudioCapabilities(Api29.getDirectPlaybackSupportedEncodings(), 8);
    }

    private static int d(int i10) {
        int i11 = Util.f25287a;
        if (i11 <= 28) {
            if (i10 == 7) {
                i10 = 8;
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                i10 = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(Util.f25288b) && i10 == 1) {
            i10 = 2;
        }
        return Util.getAudioTrackChannelConfig(i10);
    }

    private static int e(int i10, int i11) {
        return Util.f25287a >= 29 ? Api29.getMaxSupportedChannelCountForPassthrough(i10, i11) : ((Integer) Assertions.checkNotNull((Integer) f21441e.getOrDefault(Integer.valueOf(i10), 0))).intValue();
    }

    public static AudioCapabilities getCapabilities(Context context) {
        return c(context, Util.registerReceiverNotExported(context, null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities audioCapabilities = (AudioCapabilities) obj;
        return Arrays.equals(this.f21442a, audioCapabilities.f21442a) && this.f21443b == audioCapabilities.f21443b;
    }

    @Nullable
    public Pair<Integer, Integer> getEncodingAndChannelConfigForPassthrough(Format format) {
        int encoding = MimeTypes.getEncoding((String) Assertions.checkNotNull(format.f21098m), format.f21095j);
        if (!f21441e.containsKey(Integer.valueOf(encoding))) {
            return null;
        }
        if (encoding == 18 && !supportsEncoding(18)) {
            encoding = 6;
        } else if (encoding == 8 && !supportsEncoding(8)) {
            encoding = 7;
        }
        if (!supportsEncoding(encoding)) {
            return null;
        }
        int iE = format.f21111z;
        if (iE == -1 || encoding == 18) {
            int i10 = format.A;
            if (i10 == -1) {
                i10 = androidx.media3.extractor.OpusUtil.SAMPLE_RATE;
            }
            iE = e(encoding, i10);
        } else if (iE > this.f21443b) {
            return null;
        }
        int iD = d(iE);
        if (iD == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(encoding), Integer.valueOf(iD));
    }

    public int getMaxChannelCount() {
        return this.f21443b;
    }

    public int hashCode() {
        return this.f21443b + (Arrays.hashCode(this.f21442a) * 31);
    }

    public boolean isPassthroughPlaybackSupported(Format format) {
        return getEncodingAndChannelConfigForPassthrough(format) != null;
    }

    public boolean supportsEncoding(int i10) {
        return Arrays.binarySearch(this.f21442a, i10) >= 0;
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f21443b + ", supportedEncodings=" + Arrays.toString(this.f21442a) + C3411b4.j.f36702e;
    }
}
