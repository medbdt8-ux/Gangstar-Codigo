package io.odeeo.internal.f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.extractor.OpusUtil;
import com.ironsource.C3411b4;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.w0.h1;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f71676c = new e(new int[]{2}, 8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f71677d = new e(new int[]{2, 5, 6}, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f71678e = {5, 6, 18, 17, 14, 7, 8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f71679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f71680b;

    @RequiresApi(29)
    public static final class a {
        @DoNotInline
        public static int[] getDirectPlaybackSupportedEncodings() {
            h1.a aVarBuilder = h1.builder();
            for (int i10 : e.f71678e) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i10).setSampleRate(OpusUtil.SAMPLE_RATE).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                    aVarBuilder.add(Integer.valueOf(i10));
                }
            }
            aVarBuilder.add(2);
            return io.odeeo.internal.y0.d.toArray(aVarBuilder.build());
        }
    }

    public e(@Nullable int[] iArr, int i10) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f71679a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f71679a = new int[0];
        }
        this.f71680b = i10;
    }

    public static boolean b() {
        if (g0.f74881a >= 17) {
            String str = g0.f74883c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static e getCapabilities(Context context) {
        return a(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Arrays.equals(this.f71679a, eVar.f71679a) && this.f71680b == eVar.f71680b;
    }

    public int getMaxChannelCount() {
        return this.f71680b;
    }

    public int hashCode() {
        return this.f71680b + (Arrays.hashCode(this.f71679a) * 31);
    }

    public boolean supportsEncoding(int i10) {
        return Arrays.binarySearch(this.f71679a, i10) >= 0;
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f71680b + ", supportedEncodings=" + Arrays.toString(this.f71679a) + C3411b4.j.f36702e;
    }

    @SuppressLint({"InlinedApi"})
    public static e a(Context context, @Nullable Intent intent) {
        return (b() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) ? f71677d : (g0.f74881a < 29 || !(g0.isTv(context) || g0.isAutomotive(context))) ? (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f71676c : new e(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8)) : new e(a.getDirectPlaybackSupportedEncodings(), 8);
    }
}
