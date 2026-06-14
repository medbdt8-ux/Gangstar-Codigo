package io.bidmachine.rendering;

import android.content.Context;
import io.bidmachine.iab.mraid.MraidLog;
import io.bidmachine.iab.utils.Logger;
import io.bidmachine.rendering.internal.g;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.cache.MediaFileCacheManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.f;

/* JADX INFO: loaded from: classes9.dex */
public final class Rendering {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rendering f63546a = new Rendering();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f63547b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static f f63548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile oc.a f63549d;

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaFileCacheManager f63550a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(MediaFileCacheManager mediaFileCacheManager) {
            super(0);
            this.f63550a = mediaFileCacheManager;
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MediaFileCacheManager invoke() {
            return this.f63550a;
        }
    }

    private Rendering() {
    }

    @Nullable
    public static final oc.a getMediaFileCacheManagerProvider() {
        return f63549d;
    }

    public static /* synthetic */ void getMediaFileCacheManagerProvider$annotations() {
    }

    @Nullable
    public static final String getUserAgent() {
        f fVar = f63548c;
        if (fVar != null) {
            return fVar.getUserAgent();
        }
        return null;
    }

    public static final void setUserAgentProvider(@Nullable f fVar) {
        f63548c = fVar;
    }

    @NotNull
    public final io.bidmachine.rendering.a createRepository(@NotNull MediaFileCacheManager mediaFileCacheManager) {
        Intrinsics.checkNotNullParameter(mediaFileCacheManager, "mediaFileCacheManager");
        return new io.bidmachine.rendering.internal.repository.a(new a(mediaFileCacheManager), CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(SdkDispatchers.f64802g.getDefault().getMain())), g.f63965i.a());
    }

    public final void initialize(@NotNull Context context, @NotNull oc.a mediaFileCacheManagerProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaFileCacheManagerProvider, "mediaFileCacheManagerProvider");
        if (f63547b.compareAndSet(false, true)) {
            f63549d = mediaFileCacheManagerProvider;
        }
    }

    public final void setLoggingEnabled(boolean z10) {
        n.a(z10);
        MraidLog.setLoggingLevel(z10 ? Logger.LogLevel.debug : Logger.LogLevel.none);
    }
}
