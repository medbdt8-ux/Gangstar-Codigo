package kotlinx.serialization.modules;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a {

    /* JADX INFO: renamed from: kotlinx.serialization.modules.a$a, reason: collision with other inner class name */
    public static final class C1075a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KSerializer f79672a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1075a(@NotNull KSerializer serializer) {
            super(null);
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            this.f79672a = serializer;
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof C1075a) && Intrinsics.areEqual(((C1075a) obj).f79672a, this.f79672a);
        }

        @NotNull
        public final KSerializer getSerializer() {
            return this.f79672a;
        }

        public int hashCode() {
            return this.f79672a.hashCode();
        }

        @Override // kotlinx.serialization.modules.a
        @NotNull
        public KSerializer invoke(@NotNull List<? extends KSerializer> typeArgumentsSerializers) {
            Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
            return this.f79672a;
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f79673a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull l provider) {
            super(null);
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.f79673a = provider;
        }

        @NotNull
        public final l getProvider() {
            return this.f79673a;
        }

        @Override // kotlinx.serialization.modules.a
        @NotNull
        public KSerializer invoke(@NotNull List<? extends KSerializer> typeArgumentsSerializers) {
            Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
            return (KSerializer) this.f79673a.invoke(typeArgumentsSerializers);
        }
    }

    public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
        this();
    }

    @NotNull
    public abstract KSerializer invoke(@NotNull List<? extends KSerializer> list);

    private a() {
    }
}
