package io.ktor.client.statement;

import io.ktor.util.pipeline.c;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpResponsePipeline extends io.ktor.util.pipeline.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f69214h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c f69215i = new c("Receive");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final c f69216j = new c("Parse");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final c f69217k = new c("Transform");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final c f69218l = new c("State");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final c f69219m = new c("After");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f69220g;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final c getAfter() {
            return HttpResponsePipeline.f69219m;
        }

        @NotNull
        public final c getParse() {
            return HttpResponsePipeline.f69216j;
        }

        @NotNull
        public final c getReceive() {
            return HttpResponsePipeline.f69215i;
        }

        @NotNull
        public final c getState() {
            return HttpResponsePipeline.f69218l;
        }

        @NotNull
        public final c getTransform() {
            return HttpResponsePipeline.f69217k;
        }

        private a() {
        }
    }

    public HttpResponsePipeline() {
        this(false, 1, null);
    }

    @Override // io.ktor.util.pipeline.a
    public boolean getDevelopmentMode() {
        return this.f69220g;
    }

    public /* synthetic */ HttpResponsePipeline(boolean z10, int i10, l lVar) {
        this((i10 & 1) != 0 ? true : z10);
    }

    public HttpResponsePipeline(boolean z10) {
        super(f69215i, f69216j, f69217k, f69218l, f69219m);
        this.f69220g = z10;
    }
}
