package io.odeeo.internal.d;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class g0 extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f70984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f70985b;

    public g0(@Nullable String str, @Nullable Throwable th, boolean z10, int i10) {
        super(str, th);
        this.f70984a = z10;
        this.f70985b = i10;
    }

    public static g0 createForMalformedContainer(@Nullable String str, @Nullable Throwable th) {
        return new g0(str, th, true, 1);
    }

    public static g0 createForMalformedDataOfUnknownType(@Nullable String str, @Nullable Throwable th) {
        return new g0(str, th, true, 0);
    }

    public static g0 createForMalformedManifest(@Nullable String str, @Nullable Throwable th) {
        return new g0(str, th, true, 4);
    }

    public static g0 createForManifestWithUnsupportedFeature(@Nullable String str, @Nullable Throwable th) {
        return new g0(str, th, false, 4);
    }

    public static g0 createForUnsupportedContainerFeature(@Nullable String str) {
        return new g0(str, null, false, 1);
    }
}
