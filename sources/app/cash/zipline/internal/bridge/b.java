package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import app.cash.zipline.internal.JsonEngineKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Endpoint f4793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RealCallSerializer f4794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f4795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f4796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g.a f4797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private oc.l f4798f;

    public b(@NotNull Endpoint endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f4793a = endpoint;
        this.f4794b = new RealCallSerializer(endpoint);
        this.f4795c = new ArrayList();
        this.f4796d = new ArrayList();
    }

    @NotNull
    public final k decodeCall$zipline_release(@NotNull String callJson) {
        Intrinsics.checkNotNullParameter(callJson, "callJson");
        this.f4795c.clear();
        k kVar = (k) JsonEngineKt.decodeFromStringFast(this.f4793a.getJson$zipline_release(), this.f4794b, callJson);
        InboundService inboundService = kVar.getInboundService();
        if (inboundService != null) {
            this.f4797e = new g.a(kVar.getServiceName(), inboundService.getService$zipline_release(), kVar.getFunction(), kVar.getArgs(), callJson, this.f4795c);
            return kVar;
        }
        throw new IllegalStateException(("no handler for " + kVar.getServiceName()).toString());
    }

    @NotNull
    public final g.b decodeResult$zipline_release(@NotNull z serializer, @NotNull String resultJson) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(resultJson, "resultJson");
        this.f4795c.clear();
        Result<Object> resultM4397getResultxLWZpok = ((x) JsonEngineKt.decodeFromStringFast(this.f4793a.getJson$zipline_release(), serializer, resultJson)).m4397getResultxLWZpok();
        Intrinsics.checkNotNull(resultM4397getResultxLWZpok);
        return new g.b(resultM4397getResultxLWZpok.m8239unboximpl(), resultJson, this.f4795c);
    }

    @NotNull
    public final d decodeResultOrCallback$zipline_release(@NotNull z serializer, @NotNull String resultOrCallbackJson) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(resultOrCallbackJson, "resultOrCallbackJson");
        this.f4795c.clear();
        return new d((x) JsonEngineKt.decodeFromStringFast(this.f4793a.getJson$zipline_release(), serializer, resultOrCallbackJson), resultOrCallbackJson, this.f4795c);
    }

    @NotNull
    public final g.a encodeCall$zipline_release(@NotNull k internalCall, @NotNull ZiplineService service) {
        Intrinsics.checkNotNullParameter(internalCall, "internalCall");
        Intrinsics.checkNotNullParameter(service, "service");
        this.f4796d.clear();
        g.a aVar = new g.a(internalCall.getServiceName(), service, internalCall.getFunction(), internalCall.getArgs(), JsonEngineKt.encodeToStringFast(this.f4793a.getJson$zipline_release(), this.f4794b, internalCall), this.f4796d);
        oc.l lVar = this.f4798f;
        if (lVar != null) {
            lVar.invoke(aVar);
            this.f4798f = null;
        }
        return aVar;
    }

    @NotNull
    public final g.b encodeResult$zipline_release(@NotNull a0 function, @NotNull Object obj) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f4796d.clear();
        Json json$zipline_release = this.f4793a.getJson$zipline_release();
        z resultSerializer = function.getResultSerializer();
        Intrinsics.checkNotNull(resultSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
        return new g.b(obj, JsonEngineKt.encodeToStringFast(json$zipline_release, resultSerializer, new x(Result.m8230boximpl(obj), null, 2, null)), this.f4796d);
    }

    @NotNull
    public final d encodeResultOrCallback$zipline_release(@NotNull d0 function, @NotNull x result) {
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(result, "result");
        this.f4796d.clear();
        Json json$zipline_release = this.f4793a.getJson$zipline_release();
        z resultOrCallbackSerializer = function.getResultOrCallbackSerializer();
        Intrinsics.checkNotNull(resultOrCallbackSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
        return new d(result, JsonEngineKt.encodeToStringFast(json$zipline_release, resultOrCallbackSerializer, result), this.f4796d);
    }

    @NotNull
    public final List<String> getDecodedServiceNames() {
        return this.f4795c;
    }

    @NotNull
    public final List<String> getEncodedServiceNames() {
        return this.f4796d;
    }

    @Nullable
    public final g.a getLastInboundCall() {
        return this.f4797e;
    }

    @Nullable
    public final oc.l getNextOutboundCallCallback() {
        return this.f4798f;
    }

    public final void setLastInboundCall(@Nullable g.a aVar) {
        this.f4797e = aVar;
    }

    public final void setNextOutboundCallCallback(@Nullable oc.l lVar) {
        this.f4798f = lVar;
    }
}
