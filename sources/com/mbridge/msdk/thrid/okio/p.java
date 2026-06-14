package com.mbridge.msdk.thrid.okio;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    static o f45636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static long f45637b;

    private p() {
    }

    static o a() {
        synchronized (p.class) {
            try {
                o oVar = f45636a;
                if (oVar == null) {
                    return new o();
                }
                f45636a = oVar.f45634f;
                oVar.f45634f = null;
                f45637b -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                return oVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void a(o oVar) {
        if (oVar.f45634f == null && oVar.f45635g == null) {
            if (oVar.f45632d) {
                return;
            }
            synchronized (p.class) {
                try {
                    long j10 = f45637b + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                    if (j10 > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                        return;
                    }
                    f45637b = j10;
                    oVar.f45634f = f45636a;
                    oVar.f45631c = 0;
                    oVar.f45630b = 0;
                    f45636a = oVar;
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
