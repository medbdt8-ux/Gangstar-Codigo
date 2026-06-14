package com.bytedance.sdk.component.ud.qdl.ud;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: classes4.dex */
final class mo {
    static mzz qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    static long f12350ud;

    private mo() {
    }

    static mzz qdl() {
        synchronized (mo.class) {
            mzz mzzVar = qdl;
            if (mzzVar == null) {
                return new mzz();
            }
            qdl = mzzVar.mo;
            mzzVar.mo = null;
            f12350ud -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            return mzzVar;
        }
    }

    static void qdl(mzz mzzVar) {
        if (mzzVar.mo == null && mzzVar.f12352wd == null) {
            if (mzzVar.mml) {
                return;
            }
            synchronized (mo.class) {
                try {
                    long j10 = f12350ud;
                    if (j10 + PlaybackStateCompat.ACTION_PLAY_FROM_URI > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                        return;
                    }
                    f12350ud = j10 + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                    mzzVar.mo = qdl;
                    mzzVar.lnr = 0;
                    mzzVar.f12351ud = 0;
                    qdl = mzzVar;
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
