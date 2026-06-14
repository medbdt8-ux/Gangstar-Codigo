package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.util.AttributeKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpSend {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Plugin f68808c = new Plugin(0 == true ? 1 : 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AttributeKey f68809d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f68810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f68811b;

    /* JADX INFO: Access modifiers changed from: private */
    static final class DefaultSender implements o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f68812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HttpClient f68813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f68814c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private HttpClientCall f68815d;

        public DefaultSender(int i10, @NotNull HttpClient client) {
            Intrinsics.checkNotNullParameter(client, "client");
            this.f68812a = i10;
            this.f68813b = client;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // io.ktor.client.plugins.o0
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object execute(@org.jetbrains.annotations.NotNull io.ktor.client.request.a r6, @org.jetbrains.annotations.NotNull jc.c<? super io.ktor.client.call.HttpClientCall> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof io.ktor.client.plugins.HttpSend$DefaultSender$execute$1
                if (r0 == 0) goto L13
                r0 = r7
                io.ktor.client.plugins.HttpSend$DefaultSender$execute$1 r0 = (io.ktor.client.plugins.HttpSend$DefaultSender$execute$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                io.ktor.client.plugins.HttpSend$DefaultSender$execute$1 r0 = new io.ktor.client.plugins.HttpSend$DefaultSender$execute$1
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L32
                if (r2 != r4) goto L2a
                kotlin.ResultKt.throwOnFailure(r7)
                goto L58
            L2a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L32:
                kotlin.ResultKt.throwOnFailure(r7)
                io.ktor.client.call.HttpClientCall r7 = r5.f68815d
                if (r7 == 0) goto L3c
                kotlinx.coroutines.CoroutineScopeKt.cancel$default(r7, r3, r4, r3)
            L3c:
                int r7 = r5.f68814c
                int r2 = r5.f68812a
                if (r7 >= r2) goto L7f
                int r7 = r7 + r4
                r5.f68814c = r7
                io.ktor.client.HttpClient r7 = r5.f68813b
                io.ktor.client.request.HttpSendPipeline r7 = r7.getSendPipeline()
                java.lang.Object r2 = r6.getBody()
                r0.label = r4
                java.lang.Object r7 = r7.execute(r6, r2, r0)
                if (r7 != r1) goto L58
                return r1
            L58:
                boolean r6 = r7 instanceof io.ktor.client.call.HttpClientCall
                if (r6 == 0) goto L5f
                r3 = r7
                io.ktor.client.call.HttpClientCall r3 = (io.ktor.client.call.HttpClientCall) r3
            L5f:
                if (r3 == 0) goto L64
                r5.f68815d = r3
                return r3
            L64:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Failed to execute send pipeline. Expected [HttpClientCall], but received "
                r0.append(r1)
                r0.append(r7)
                java.lang.String r7 = r0.toString()
                java.lang.String r7 = r7.toString()
                r6.<init>(r7)
                throw r6
            L7f:
                io.ktor.client.plugins.SendCountExceedException r6 = new io.ktor.client.plugins.SendCountExceedException
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                java.lang.String r0 = "Max send count "
                r7.append(r0)
                int r0 = r5.f68812a
                r7.append(r0)
                java.lang.String r0 = " exceeded. Consider increasing the property maxSendCount if more is required."
                r7.append(r0)
                java.lang.String r7 = r7.toString()
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpSend.DefaultSender.execute(io.ktor.client.request.a, jc.c):java.lang.Object");
        }
    }

    public static final class Plugin implements HttpClientPlugin {
        public /* synthetic */ Plugin(kotlin.jvm.internal.l lVar) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        @NotNull
        public AttributeKey<HttpSend> getKey() {
            return HttpSend.f68809d;
        }

        private Plugin() {
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public void install(@NotNull HttpSend plugin, @NotNull HttpClient scope) {
            Intrinsics.checkNotNullParameter(plugin, "plugin");
            Intrinsics.checkNotNullParameter(scope, "scope");
            scope.getRequestPipeline().intercept(HttpRequestPipeline.f69149h.getSend(), new HttpSend$Plugin$install$1(plugin, scope, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        @NotNull
        public HttpSend prepare(@NotNull oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            a aVar = new a();
            block.invoke(aVar);
            return new HttpSend(aVar.getMaxSendCount(), null);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f68816a = 20;

        public final int getMaxSendCount() {
            return this.f68816a;
        }

        public final void setMaxSendCount(int i10) {
            this.f68816a = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final oc.q f68817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o0 f68818b;

        public b(@NotNull oc.q interceptor, @NotNull o0 nextSender) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            Intrinsics.checkNotNullParameter(nextSender, "nextSender");
            this.f68817a = interceptor;
            this.f68818b = nextSender;
        }

        @Override // io.ktor.client.plugins.o0
        @Nullable
        public Object execute(@NotNull io.ktor.client.request.a aVar, @NotNull jc.c<? super HttpClientCall> cVar) {
            return this.f68817a.invoke(this.f68818b, aVar, cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        KType kTypeTypeOf = null;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HttpSend.class);
        try {
            kTypeTypeOf = Reflection.typeOf(HttpSend.class);
        } catch (Throwable unused) {
        }
        f68809d = new AttributeKey("HttpSend", new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    public /* synthetic */ HttpSend(int i10, kotlin.jvm.internal.l lVar) {
        this(i10);
    }

    public final void intercept(@NotNull oc.q block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f68811b.add(block);
    }

    private HttpSend(int i10) {
        this.f68810a = i10;
        this.f68811b = new ArrayList();
    }
}
