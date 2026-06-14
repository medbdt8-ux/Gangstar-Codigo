package io.ktor.client.statement;

import io.ktor.util.pipeline.c;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpReceivePipeline extends io.ktor.util.pipeline.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f69207h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c f69208i = new c("Before");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final c f69209j = new c("State");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final c f69210k = new c("After");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f69211g;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final c getAfter() {
            return HttpReceivePipeline.f69210k;
        }

        @NotNull
        public final c getBefore() {
            return HttpReceivePipeline.f69208i;
        }

        @NotNull
        public final c getState() {
            return HttpReceivePipeline.f69209j;
        }

        private a() {
        }
    }

    public HttpReceivePipeline() {
        this(false, 1, null);
    }

    @Override // io.ktor.util.pipeline.a
    public boolean getDevelopmentMode() {
        return this.f69211g;
    }

    public /* synthetic */ HttpReceivePipeline(boolean z10, int i10, l lVar) {
        this((i10 & 1) != 0 ? true : z10);
    }

    public HttpReceivePipeline(boolean z10) {
        super(f69208i, f69209j, f69210k);
        this.f69211g = z10;
    }
}
