package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d0 implements g.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KSerializer f4814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f4815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z f4816e;

    public d0(@NotNull String id2, @NotNull String signature, @NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer, @NotNull KSerializer suspendCallbackSerializer) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
        Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        Intrinsics.checkNotNullParameter(suspendCallbackSerializer, "suspendCallbackSerializer");
        this.f4812a = id2;
        this.f4813b = signature;
        this.f4814c = suspendCallbackSerializer;
        this.f4815d = new a(argSerializers);
        this.f4816e = new z(resultSerializer);
    }

    @Nullable
    public abstract Object callSuspending(@NotNull ZiplineService ziplineService, @NotNull List<?> list, @NotNull jc.c<Object> cVar);

    @NotNull
    public final a getArgsListSerializer() {
        return this.f4815d;
    }

    @Override // g.e
    @NotNull
    public String getId() {
        return this.f4812a;
    }

    @NotNull
    public final z getResultOrCallbackSerializer() {
        return this.f4816e;
    }

    @Override // g.e
    @NotNull
    public String getSignature() {
        return this.f4813b;
    }

    @NotNull
    public final KSerializer getSuspendCallbackSerializer() {
        return this.f4814c;
    }

    @Override // g.e
    public boolean isClose() {
        return false;
    }

    @Override // g.e
    public boolean isSuspending() {
        return true;
    }

    @NotNull
    public String toString() {
        return getSignature();
    }
}
