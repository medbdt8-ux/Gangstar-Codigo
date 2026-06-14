package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.b0;
import com.moloco.sdk.internal.l0;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f50181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50183c;

    public s(@NotNull Context appContext, @NotNull String cacheDir) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        this.f50181a = appContext;
        this.f50182b = cacheDir;
        this.f50183c = "MediaCacheLocationProviderImpl";
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.r
    @NotNull
    public l0 a() {
        try {
            File externalCacheDir = this.f50181a.getExternalCacheDir();
            if (externalCacheDir != null) {
                File file = new File(externalCacheDir, this.f50182b);
                file.mkdir();
                if (file.exists()) {
                    return new l0.b(file);
                }
            }
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, this.f50183c, "Failed to create cache directory in external storage", null, false, 12, null);
            return new l0.a(new b0("Failed to create cache directory in external storage", 102));
        } catch (IOException e10) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f50183c, "Failed to create cache directory in external storage", e10, false, 8, null);
            return new l0.a(new b0("Failed to create cache directory in external storage", 101));
        } catch (SecurityException e11) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f50183c, "Failed to create cache directory in external storage", e11, false, 8, null);
            return new l0.a(new b0("Failed to create cache directory in external storage", 100));
        } catch (Exception e12) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f50183c, "Failed to create cache directory in external storage", e12, false, 8, null);
            return new l0.a(new b0("Failed to create cache directory in external storage", 200));
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.r
    @NotNull
    public l0 b() {
        try {
            if (this.f50181a.getCacheDir() != null) {
                File file = new File(this.f50181a.getCacheDir(), this.f50182b);
                file.mkdir();
                if (file.exists()) {
                    MolocoLogger.debug$default(MolocoLogger.INSTANCE, this.f50183c, "Able to write to internal storage cache directory", false, 4, null);
                    return new l0.b(file);
                }
            }
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f50183c, "Failed to create cache directory in internal storage", null, false, 12, null);
            return new l0.a(new b0("Failed to create cache directory in internal storage", 102));
        } catch (IOException e10) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f50183c, "Failed to create cache directory in external storage", e10, false, 8, null);
            return new l0.a(new b0("Failed to create cache directory in internal storage", 101));
        } catch (SecurityException e11) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f50183c, "Failed to create cache directory in external storage", e11, false, 8, null);
            return new l0.a(new b0("Failed to create cache directory in internal storage", 100));
        } catch (Exception e12) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f50183c, "Failed to create cache directory in external storage", e12, false, 8, null);
            return new l0.a(new b0("Failed to create cache directory in internal storage", 200));
        }
    }

    @NotNull
    public final Context c() {
        return this.f50181a;
    }

    @NotNull
    public final String d() {
        return this.f50182b;
    }
}
