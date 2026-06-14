package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.net.Uri;
import com.ironsource.C3411b4;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f17968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17973f;

    public k(Uri uri, long j10, long j11, long j12, String str, int i10) {
        if (j10 < 0) {
            throw new IllegalArgumentException();
        }
        if (j11 < 0) {
            throw new IllegalArgumentException();
        }
        if (j12 <= 0 && j12 != -1) {
            throw new IllegalArgumentException();
        }
        this.f17968a = uri;
        this.f17969b = j10;
        this.f17970c = j11;
        this.f17971d = j12;
        this.f17972e = str;
        this.f17973f = i10;
    }

    public final String toString() {
        return "DataSpec[" + this.f17968a + ", " + Arrays.toString((byte[]) null) + ", " + this.f17969b + ", " + this.f17970c + ", " + this.f17971d + ", " + this.f17972e + ", " + this.f17973f + C3411b4.j.f36702e;
    }
}
