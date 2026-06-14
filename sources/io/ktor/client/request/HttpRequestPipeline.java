package io.ktor.client.request;

import io.ktor.util.pipeline.c;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpRequestPipeline extends io.ktor.util.pipeline.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f69149h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c f69150i = new c("Before");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final c f69151j = new c("State");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final c f69152k = new c("Transform");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final c f69153l = new c("Render");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final c f69154m = new c("Send");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f69155g;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final c getBefore() {
            return HttpRequestPipeline.f69150i;
        }

        @NotNull
        public final c getRender() {
            return HttpRequestPipeline.f69153l;
        }

        @NotNull
        public final c getSend() {
            return HttpRequestPipeline.f69154m;
        }

        @NotNull
        public final c getState() {
            return HttpRequestPipeline.f69151j;
        }

        @NotNull
        public final c getTransform() {
            return HttpRequestPipeline.f69152k;
        }

        private a() {
        }
    }

    public HttpRequestPipeline() {
        this(false, 1, null);
    }

    @Override // io.ktor.util.pipeline.a
    public boolean getDevelopmentMode() {
        return this.f69155g;
    }

    public /* synthetic */ HttpRequestPipeline(boolean z10, int i10, l lVar) {
        this((i10 & 1) != 0 ? true : z10);
    }

    public HttpRequestPipeline(boolean z10) {
        super(f69150i, f69151j, f69152k, f69153l, f69154m);
        this.f69155g = z10;
    }
}
