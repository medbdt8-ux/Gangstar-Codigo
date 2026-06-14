package app.cash.zipline;

import app.cash.zipline.Zipline;
import app.cash.zipline.internal.CoroutineEventLoop;
import app.cash.zipline.internal.EndpointService;
import app.cash.zipline.internal.GuestService;
import app.cash.zipline.internal.QuickJsExtensionsKt;
import app.cash.zipline.internal.b;
import app.cash.zipline.internal.bridge.CallChannel;
import app.cash.zipline.internal.bridge.Endpoint;
import app.cash.zipline.internal.bridge.InboundService;
import app.cash.zipline.internal.bridge.LeakCanaryJniKt;
import app.cash.zipline.internal.bridge.ThrowablesKt;
import app.cash.zipline.internal.bridge.f0;
import app.cash.zipline.internal.d;
import app.cash.zipline.internal.e;
import g.i;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import jc.c;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.s;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class Zipline implements AutoCloseable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Companion f4657i = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final QuickJs f4658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f4659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventListener f4660c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Endpoint f4661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final GuestService f4662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f4664h;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        public static /* synthetic */ Zipline create$default(Companion companion, CoroutineDispatcher coroutineDispatcher, SerializersModule serializersModule, EventListener eventListener, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                serializersModule = SerializersModuleBuildersKt.EmptySerializersModule();
            }
            if ((i10 & 4) != 0) {
                eventListener = EventListener.f4621a.getNONE();
            }
            return companion.create(coroutineDispatcher, serializersModule, eventListener);
        }

        @NotNull
        public final Zipline create(@NotNull CoroutineDispatcher dispatcher, @NotNull SerializersModule serializersModule, @NotNull EventListener eventListener) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
            Intrinsics.checkNotNullParameter(eventListener, "eventListener");
            QuickJs quickJsCreate = QuickJs.f4651g.create();
            quickJsCreate.setMaxStackSize(6291456L);
            QuickJsExtensionsKt.initModuleLoader(quickJsCreate);
            Zipline zipline = new Zipline(quickJsCreate, serializersModule, dispatcher, CoroutineScopeKt.CoroutineScope(dispatcher), eventListener, null);
            eventListener.ziplineCreated(zipline);
            return zipline;
        }

        private Companion() {
        }
    }

    public static final class a implements CallChannel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f4665a;

        a() {
            this.f4665a = g.lazy(LazyThreadSafetyMode.f77506c, new oc.a() { // from class: g.d
                @Override // oc.a
                public final Object invoke() {
                    return Zipline.a.c(zipline);
                }
            });
        }

        private final CallChannel b() {
            return (CallChannel) this.f4665a.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CallChannel c(Zipline zipline) {
            return zipline.getQuickJs().getInboundChannel$zipline_release();
        }

        @Override // app.cash.zipline.internal.bridge.CallChannel
        public String call(String callJson) {
            Intrinsics.checkNotNullParameter(callJson, "callJson");
            if (CoroutineScopeKt.isActive(Zipline.this.f4659b)) {
                return b().call(callJson);
            }
            throw new IllegalStateException("Zipline closed");
        }

        @Override // app.cash.zipline.internal.bridge.CallChannel
        public boolean disconnect(String instanceName) {
            Intrinsics.checkNotNullParameter(instanceName, "instanceName");
            return b().disconnect(instanceName);
        }
    }

    public /* synthetic */ Zipline(QuickJs quickJs, SerializersModule serializersModule, CoroutineDispatcher coroutineDispatcher, s sVar, EventListener eventListener, l lVar) {
        this(quickJs, serializersModule, coroutineDispatcher, sVar, eventListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EndpointService b(Zipline zipline) {
        return zipline.f4662f;
    }

    public static /* synthetic */ void getQuickJs$annotations() {
    }

    public static /* synthetic */ ZiplineService take$default(Zipline zipline, String str, i iVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = new i();
        }
        return zipline.take(str, iVar);
    }

    public final <T extends ZiplineService> void bind(@NotNull String name, @NotNull T instance) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(instance, "instance");
        throw new IllegalStateException("unexpected call to Zipline.bind: is the Zipline plugin configured?");
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f4663g) {
            return;
        }
        this.f4663g = true;
        CoroutineScopeKt.cancel(this.f4659b, ThrowablesKt.getTheOnlyCancellationException());
        InboundService[] inboundServiceArr = (InboundService[]) this.f4661e.getInboundServices$zipline_release().values().toArray(new InboundService[0]);
        this.f4661e.getInboundServices$zipline_release().clear();
        Throwable th = null;
        for (InboundService inboundService : inboundServiceArr) {
            try {
                inboundService.getService$zipline_release().close();
            } catch (Throwable th2) {
                if (th != null) {
                    th = th2;
                }
            }
        }
        this.f4658a.close();
        for (c<?> cVar : this.f4661e.getIncompleteContinuations$zipline_release()) {
            Result.a aVar = Result.f77513a;
            cVar.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(new CancellationException("Zipline closed"))));
        }
        this.f4661e.getIncompleteContinuations$zipline_release().clear();
        LeakCanaryJniKt.stopTrackingLeaks(this.f4661e);
        this.f4660c.ziplineClosed(this);
        if (th != null) {
            throw th;
        }
    }

    @NotNull
    public final Set<String> getClientNames$zipline_release() {
        return this.f4662f.getServiceNames();
    }

    @NotNull
    public final EventListener getEventListener() {
        return this.f4660c;
    }

    @NotNull
    public final Json getJson() {
        return this.f4661e.getJson$zipline_release();
    }

    @NotNull
    public final <T> T getOrPutAttachment(@NotNull KClass<T> key, @NotNull oc.a compute) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(compute, "compute");
        Map map = this.f4664h;
        Object objInvoke = map.get(key);
        if (objInvoke == null) {
            objInvoke = compute.invoke();
            map.put(key, objInvoke);
        }
        return (T) KClasses.cast(key, objInvoke);
    }

    @NotNull
    public final QuickJs getQuickJs() {
        return this.f4658a;
    }

    @NotNull
    public final Set<String> getServiceNames$zipline_release() {
        return this.f4661e.getServiceNames();
    }

    public final void loadJsModule(@NotNull String script, @NotNull String id2) {
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(id2, "id");
        QuickJsExtensionsKt.loadJsModule(this.f4658a, script, id2);
    }

    @NotNull
    public final <T extends ZiplineService> T take(@NotNull String name, @NotNull i scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(scope, "scope");
        throw new IllegalStateException("unexpected call to Zipline.take: is the Zipline plugin configured?");
    }

    private Zipline(QuickJs quickJs, SerializersModule serializersModule, CoroutineDispatcher coroutineDispatcher, s sVar, EventListener eventListener) {
        this.f4658a = quickJs;
        this.f4659b = sVar;
        this.f4660c = eventListener;
        Endpoint endpoint = new Endpoint(sVar, serializersModule, new b(eventListener, this), new a(), new oc.a() { // from class: g.c
            @Override // oc.a
            public final Object invoke() {
                return Zipline.b(this.f54815a);
            }
        });
        this.f4661e = endpoint;
        GuestService guestService = (GuestService) Endpoint.take$default(endpoint, "zipline/guest", null, new app.cash.zipline.internal.c(b0.listOf((Object[]) new KSerializer[0]), "app.cash.zipline.internal.GuestService"), 2, null);
        this.f4662f = guestService;
        this.f4664h = new LinkedHashMap();
        quickJs.initOutboundChannel$zipline_release(endpoint.getInboundChannel());
        endpoint.bind("zipline/host", new e(endpoint, this, eventListener, new CoroutineEventLoop(coroutineDispatcher, sVar, guestService)), new d(b0.listOf((Object[]) new KSerializer[0]), "app.cash.zipline.internal.HostService"));
    }

    public final <T extends ZiplineService> void bind(@NotNull String name, @NotNull T service, @NotNull f0 adapter) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (!CoroutineScopeKt.isActive(this.f4659b)) {
            throw new IllegalStateException("closed");
        }
        this.f4661e.bind(name, service, adapter);
    }

    public final void loadJsModule(@NotNull byte[] bytecode, @NotNull String id2) {
        Intrinsics.checkNotNullParameter(bytecode, "bytecode");
        Intrinsics.checkNotNullParameter(id2, "id");
        QuickJsExtensionsKt.loadJsModule(this.f4658a, id2, bytecode);
    }

    @NotNull
    public final <T extends ZiplineService> T take(@NotNull String name, @NotNull i scope, @NotNull f0 adapter) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (CoroutineScopeKt.isActive(this.f4659b)) {
            return (T) this.f4661e.take(name, scope, adapter);
        }
        throw new IllegalStateException("closed");
    }

    public static /* synthetic */ ZiplineService take$default(Zipline zipline, String str, i iVar, f0 f0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = new i();
        }
        return zipline.take(str, iVar, f0Var);
    }
}
