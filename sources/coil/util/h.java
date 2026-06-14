package coil.util;

import android.content.Context;
import coil.disk.DiskCache;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f5861a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static DiskCache f5862b;

    private h() {
    }

    @NotNull
    public final synchronized DiskCache get(@NotNull Context context) {
        DiskCache diskCacheBuild;
        diskCacheBuild = f5862b;
        if (diskCacheBuild == null) {
            diskCacheBuild = new DiskCache.a().directory(kotlin.io.b.resolve(Utils.getSafeCacheDir(context), "image_cache")).build();
            f5862b = diskCacheBuild;
        }
        return diskCacheBuild;
    }
}
