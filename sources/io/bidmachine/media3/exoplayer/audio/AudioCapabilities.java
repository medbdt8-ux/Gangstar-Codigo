package io.bidmachine.media3.exoplayer.audio;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.extractor.OpusUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.z5;
import com.google.common.primitives.Ints;
import com.ironsource.C3411b4;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.audio.AudioManagerCompat;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final class AudioCapabilities {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AudioCapabilities f58706c = new AudioCapabilities(ImmutableList.of(b.f58711d));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ImmutableList f58707d = ImmutableList.of(2, 5, 6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final ImmutableMap f58708e = new ImmutableMap.b().put(5, 6).put(17, 6).put(7, 6).put(30, 10).put(18, 6).put(6, 8).put(8, 8).put(14, 8).buildOrThrow();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f58709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f58710b;

    @RequiresApi(23)
    private static final class Api23 {
        private static ImmutableSet a() {
            ImmutableSet.a aVarAdd = new ImmutableSet.a().add((Object[]) new Integer[]{8, 7});
            int i10 = Util.f58026a;
            if (i10 >= 31) {
                aVarAdd.add((Object[]) new Integer[]{26, 27});
            }
            if (i10 >= 33) {
                aVarAdd.add((Object) 30);
            }
            return aVarAdd.build();
        }

        public static boolean isBluetoothConnected(AudioManager audioManager, @Nullable io.bidmachine.media3.exoplayer.audio.a aVar) {
            AudioDeviceInfo[] devices = aVar == null ? ((AudioManager) Assertions.checkNotNull(audioManager)).getDevices(2) : new AudioDeviceInfo[]{aVar.f58823a};
            ImmutableSet immutableSetA = a();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (immutableSetA.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    @RequiresApi(29)
    private static final class Api29 {
        public static ImmutableList<Integer> getDirectPlaybackSupportedEncodings(AudioAttributes audioAttributes) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            z5 it = AudioCapabilities.f58708e.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Util.f58026a >= Util.getApiLevelThatAudioFormatIntroducedAudioEncoding(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(OpusUtil.SAMPLE_RATE).build(), audioAttributes.getAudioAttributesV21().f57214a)) {
                    aVarBuilder.add((Object) num);
                }
            }
            aVarBuilder.add((Object) 2);
            return aVarBuilder.build();
        }

        public static int getMaxSupportedChannelCountForPassthrough(int i10, int i11, AudioAttributes audioAttributes) {
            for (int i12 = 10; i12 > 0; i12--) {
                int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(i12);
                if (audioTrackChannelConfig != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(audioTrackChannelConfig).build(), audioAttributes.getAudioAttributesV21().f57214a)) {
                    return i12;
                }
            }
            return 0;
        }
    }

    @RequiresApi(33)
    private static final class Api33 {
        public static AudioCapabilities getCapabilitiesInternalForDirectPlayback(AudioManager audioManager, AudioAttributes audioAttributes) {
            return new AudioCapabilities(AudioCapabilities.c(audioManager.getDirectProfilesForAttributes(audioAttributes.getAudioAttributesV21().f57214a)));
        }

        @Nullable
        public static io.bidmachine.media3.exoplayer.audio.a getDefaultRoutedDeviceForAttributes(AudioManager audioManager, AudioAttributes audioAttributes) {
            try {
                List audioDevicesForAttributes = ((AudioManager) Assertions.checkNotNull(audioManager)).getAudioDevicesForAttributes(audioAttributes.getAudioAttributesV21().f57214a);
                if (audioDevicesForAttributes.isEmpty()) {
                    return null;
                }
                return new io.bidmachine.media3.exoplayer.audio.a((AudioDeviceInfo) audioDevicesForAttributes.get(0));
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    private static boolean b() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImmutableList c(List list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(Ints.asList(12)));
        for (int i10 = 0; i10 < list.size(); i10++) {
            AudioProfile audioProfileA = com.google.android.gms.internal.ads.v.a(list.get(i10));
            if (audioProfileA.getEncapsulationType() != 1) {
                int format = audioProfileA.getFormat();
                if (Util.isEncodingLinearPcm(format) || f58708e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) Assertions.checkNotNull((Set) map.get(Integer.valueOf(format)))).addAll(Ints.asList(audioProfileA.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(Ints.asList(audioProfileA.getChannelMasks())));
                    }
                }
            }
        }
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (Map.Entry entry : map.entrySet()) {
            aVarBuilder.add((Object) new b(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return aVarBuilder.build();
    }

    private static ImmutableList d(int[] iArr, int i10) {
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i11 : iArr) {
            aVarBuilder.add((Object) new b(i11, i10));
        }
        return aVarBuilder.build();
    }

    static AudioCapabilities e(Context context, Intent intent, AudioAttributes audioAttributes, io.bidmachine.media3.exoplayer.audio.a aVar) {
        AudioManager audioManager = AudioManagerCompat.getAudioManager(context);
        if (aVar == null) {
            aVar = Util.f58026a >= 33 ? Api33.getDefaultRoutedDeviceForAttributes(audioManager, audioAttributes) : null;
        }
        int i10 = Util.f58026a;
        if (i10 >= 33 && (Util.isTv(context) || Util.isAutomotive(context))) {
            return Api33.getCapabilitiesInternalForDirectPlayback(audioManager, audioAttributes);
        }
        if (i10 >= 23 && Api23.isBluetoothConnected(audioManager, aVar)) {
            return f58706c;
        }
        ImmutableSet.a aVar2 = new ImmutableSet.a();
        aVar2.add((Object) 2);
        if (i10 >= 29 && (Util.isTv(context) || Util.isAutomotive(context))) {
            aVar2.addAll((Iterable<Object>) Api29.getDirectPlaybackSupportedEncodings(audioAttributes));
            return new AudioCapabilities(d(Ints.toArray(aVar2.build()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z10 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z10 || b()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            aVar2.addAll((Iterable<Object>) f58707d);
        }
        if (intent == null || z10 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new AudioCapabilities(d(Ints.toArray(aVar2.build()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar2.addAll((Iterable<Object>) Ints.asList(intArrayExtra));
        }
        return new AudioCapabilities(d(Ints.toArray(aVar2.build()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    static AudioCapabilities f(Context context, AudioAttributes audioAttributes, io.bidmachine.media3.exoplayer.audio.a aVar) {
        return e(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), audioAttributes, aVar);
    }

    private static int g(int i10) {
        int i11 = Util.f58026a;
        if (i11 <= 28) {
            if (i10 == 7) {
                i10 = 8;
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                i10 = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(Build.DEVICE) && i10 == 1) {
            i10 = 2;
        }
        return Util.getAudioTrackChannelConfig(i10);
    }

    @Deprecated
    public static AudioCapabilities getCapabilities(Context context) {
        return getCapabilities(context, AudioAttributes.f57202g, null);
    }

    static Uri h() {
        if (b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities audioCapabilities = (AudioCapabilities) obj;
        return Util.contentEquals(this.f58709a, audioCapabilities.f58709a) && this.f58710b == audioCapabilities.f58710b;
    }

    @Nullable
    @Deprecated
    public Pair<Integer, Integer> getEncodingAndChannelConfigForPassthrough(Format format) {
        return getEncodingAndChannelConfigForPassthrough(format, AudioAttributes.f57202g);
    }

    public int getMaxChannelCount() {
        return this.f58710b;
    }

    public int hashCode() {
        return this.f58710b + (Util.contentHashCode(this.f58709a) * 31);
    }

    @Deprecated
    public boolean isPassthroughPlaybackSupported(Format format) {
        return isPassthroughPlaybackSupported(format, AudioAttributes.f57202g);
    }

    public boolean supportsEncoding(int i10) {
        return Util.contains(this.f58709a, i10);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f58710b + ", audioProfiles=" + this.f58709a + C3411b4.j.f36702e;
    }

    @Deprecated
    public AudioCapabilities(@Nullable int[] iArr, int i10) {
        this(d(iArr, i10));
    }

    public static AudioCapabilities getCapabilities(Context context, AudioAttributes audioAttributes, @Nullable AudioDeviceInfo audioDeviceInfo) {
        return f(context, audioAttributes, (Util.f58026a < 23 || audioDeviceInfo == null) ? null : new io.bidmachine.media3.exoplayer.audio.a(audioDeviceInfo));
    }

    @Nullable
    public Pair<Integer, Integer> getEncodingAndChannelConfigForPassthrough(Format format, AudioAttributes audioAttributes) {
        int encoding = MimeTypes.getEncoding((String) Assertions.checkNotNull(format.f57309o), format.f57305k);
        if (!f58708e.containsKey(Integer.valueOf(encoding))) {
            return null;
        }
        if (encoding == 18 && !supportsEncoding(18)) {
            encoding = 6;
        } else if ((encoding == 8 && !supportsEncoding(8)) || (encoding == 30 && !supportsEncoding(30))) {
            encoding = 7;
        }
        if (!supportsEncoding(encoding)) {
            return null;
        }
        b bVar = (b) Assertions.checkNotNull((b) this.f58709a.get(encoding));
        int maxSupportedChannelCountForPassthrough = format.E;
        if (maxSupportedChannelCountForPassthrough == -1 || encoding == 18) {
            int i10 = format.F;
            if (i10 == -1) {
                i10 = OpusUtil.SAMPLE_RATE;
            }
            maxSupportedChannelCountForPassthrough = bVar.getMaxSupportedChannelCountForPassthrough(i10, audioAttributes);
        } else if (!format.f57309o.equals(androidx.media3.common.MimeTypes.AUDIO_DTS_X) || Util.f58026a >= 33) {
            if (!bVar.supportsChannelCount(maxSupportedChannelCountForPassthrough)) {
                return null;
            }
        } else if (maxSupportedChannelCountForPassthrough > 10) {
            return null;
        }
        int iG = g(maxSupportedChannelCountForPassthrough);
        if (iG == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(encoding), Integer.valueOf(iG));
    }

    public boolean isPassthroughPlaybackSupported(Format format, AudioAttributes audioAttributes) {
        return getEncodingAndChannelConfigForPassthrough(format, audioAttributes) != null;
    }

    private AudioCapabilities(List list) {
        this.f58709a = new SparseArray();
        for (int i10 = 0; i10 < list.size(); i10++) {
            b bVar = (b) list.get(i10);
            this.f58709a.put(bVar.f58712a, bVar);
        }
        int iMax = 0;
        for (int i11 = 0; i11 < this.f58709a.size(); i11++) {
            iMax = Math.max(iMax, ((b) this.f58709a.valueAt(i11)).f58713b);
        }
        this.f58710b = iMax;
    }

    private static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f58711d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImmutableSet f58714c;

        static {
            f58711d = Util.f58026a >= 33 ? new b(2, a(10)) : new b(2, 10);
        }

        @RequiresApi(33)
        public b(int i10, Set<Integer> set) {
            this.f58712a = i10;
            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf((Collection) set);
            this.f58714c = immutableSetCopyOf;
            z5 it = immutableSetCopyOf.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
            }
            this.f58713b = iMax;
        }

        private static ImmutableSet a(int i10) {
            ImmutableSet.a aVar = new ImmutableSet.a();
            for (int i11 = 1; i11 <= i10; i11++) {
                aVar.add((Object) Integer.valueOf(Util.getAudioTrackChannelConfig(i11)));
            }
            return aVar.build();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f58712a == bVar.f58712a && this.f58713b == bVar.f58713b && Objects.equals(this.f58714c, bVar.f58714c);
        }

        public int getMaxSupportedChannelCountForPassthrough(int i10, AudioAttributes audioAttributes) {
            return this.f58714c != null ? this.f58713b : Util.f58026a >= 29 ? Api29.getMaxSupportedChannelCountForPassthrough(this.f58712a, i10, audioAttributes) : ((Integer) Assertions.checkNotNull((Integer) AudioCapabilities.f58708e.getOrDefault(Integer.valueOf(this.f58712a), 0))).intValue();
        }

        public int hashCode() {
            int i10 = ((this.f58712a * 31) + this.f58713b) * 31;
            ImmutableSet immutableSet = this.f58714c;
            return i10 + (immutableSet == null ? 0 : immutableSet.hashCode());
        }

        public boolean supportsChannelCount(int i10) {
            if (this.f58714c == null) {
                return i10 <= this.f58713b;
            }
            int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(i10);
            if (audioTrackChannelConfig == 0) {
                return false;
            }
            return this.f58714c.contains(Integer.valueOf(audioTrackChannelConfig));
        }

        public String toString() {
            return "AudioProfile[format=" + this.f58712a + ", maxChannelCount=" + this.f58713b + ", channelMasks=" + this.f58714c + C3411b4.j.f36702e;
        }

        public b(int i10, int i11) {
            this.f58712a = i10;
            this.f58713b = i11;
            this.f58714c = null;
        }
    }
}
