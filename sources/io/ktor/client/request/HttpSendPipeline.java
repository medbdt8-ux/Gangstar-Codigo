package io.ktor.client.request;

import io.ktor.util.pipeline.c;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpSendPipeline extends io.ktor.util.pipeline.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f69156h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c f69157i = new c("Before");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final c f69158j = new c("State");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final c f69159k = new c("Monitoring");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final c f69160l = new c("Engine");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final c f69161m = new c("Receive");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f69162g;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final c getBefore() {
            return HttpSendPipeline.f69157i;
        }

        @NotNull
        public final c getEngine() {
            return HttpSendPipeline.f69160l;
        }

        @NotNull
        public final c getMonitoring() {
            return HttpSendPipeline.f69159k;
        }

        @NotNull
        public final c getReceive() {
            return HttpSendPipeline.f69161m;
        }

        @NotNull
        public final c getState() {
            return HttpSendPipeline.f69158j;
        }

        private a() {
        }
    }

    public HttpSendPipeline() {
        this(false, 1, null);
    }

    @Override // io.ktor.util.pipeline.a
    public boolean getDevelopmentMode() {
        return this.f69162g;
    }

    public /* synthetic */ HttpSendPipeline(boolean z10, int i10, l lVar) {
        this((i10 & 1) != 0 ? true : z10);
    }

    public HttpSendPipeline(boolean z10) {
        super(f69157i, f69158j, f69159k, f69160l, f69161m);
        this.f69162g = z10;
    }
}
