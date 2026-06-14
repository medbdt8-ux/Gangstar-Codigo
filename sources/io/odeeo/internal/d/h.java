package io.odeeo.internal.d;

import android.content.Context;
import androidx.annotation.RequiresApi;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UUID f70986a = new UUID(0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final UUID f70987b = new UUID(1186680826959645954L, -5988876978535335093L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final UUID f70988c = new UUID(-2129748144642739255L, 8654423357094679310L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final UUID f70989d = new UUID(-1301668207276963122L, -6645017420763422227L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final UUID f70990e = new UUID(-7348484286925749626L, -6083546864340672619L);

    @RequiresApi(21)
    @Deprecated
    public static int generateAudioSessionIdV21(Context context) {
        return io.odeeo.internal.s0.g0.generateAudioSessionIdV21(context);
    }

    @Deprecated
    public static int getErrorCodeForMediaDrmErrorCode(int i10) {
        return io.odeeo.internal.s0.g0.getErrorCodeForMediaDrmErrorCode(i10);
    }

    @Deprecated
    public static String getFormatSupportString(int i10) {
        return io.odeeo.internal.s0.g0.getFormatSupportString(i10);
    }

    @Deprecated
    public static long msToUs(long j10) {
        return io.odeeo.internal.s0.g0.msToUs(j10);
    }

    @Deprecated
    public static long usToMs(long j10) {
        return io.odeeo.internal.s0.g0.usToMs(j10);
    }
}
