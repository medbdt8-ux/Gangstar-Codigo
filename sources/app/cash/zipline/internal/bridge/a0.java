package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a0 implements g.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z f4792d;

    public a0(@NotNull String id2, @NotNull String signature, @NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
        Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        this.f4789a = id2;
        this.f4790b = signature;
        this.f4791c = new a(argSerializers);
        this.f4792d = new z(resultSerializer);
    }

    @Nullable
    public abstract Object call(@NotNull ZiplineService ziplineService, @NotNull List<?> list);

    @NotNull
    public final a getArgsListSerializer() {
        return this.f4791c;
    }

    @Override // g.e
    @NotNull
    public String getId() {
        return this.f4789a;
    }

    @NotNull
    public final z getResultSerializer() {
        return this.f4792d;
    }

    @Override // g.e
    @NotNull
    public String getSignature() {
        return this.f4790b;
    }

    @Override // g.e
    public boolean isClose() {
        return Intrinsics.areEqual(getSignature(), "fun close(): kotlin.Unit");
    }

    @Override // g.e
    public boolean isSuspending() {
        return false;
    }

    @NotNull
    public String toString() {
        return getSignature();
    }
}
