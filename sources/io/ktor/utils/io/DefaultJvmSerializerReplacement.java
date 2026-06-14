package io.ktor.utils.io;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultJvmSerializerReplacement<T> implements Externalizable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f70044a = new a(null);
    private static final long serialVersionUID = 0;

    @Nullable
    private JvmSerializer<T> serializer;

    @Nullable
    private T value;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public DefaultJvmSerializerReplacement(@Nullable JvmSerializer<T> jvmSerializer, @Nullable T t10) {
        this.serializer = jvmSerializer;
        this.value = t10;
    }

    private final Object readResolve() {
        T t10 = this.value;
        Intrinsics.checkNotNull(t10);
        return t10;
    }

    @Override // java.io.Externalizable
    public void readExternal(@NotNull ObjectInput in) throws ClassNotFoundException, IOException {
        Intrinsics.checkNotNullParameter(in, "in");
        Object object = in.readObject();
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type io.ktor.utils.io.JvmSerializer<T of io.ktor.utils.io.DefaultJvmSerializerReplacement>");
        JvmSerializer<T> jvmSerializer = (JvmSerializer) object;
        this.serializer = jvmSerializer;
        Intrinsics.checkNotNull(jvmSerializer);
        Object object2 = in.readObject();
        Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type kotlin.ByteArray");
        this.value = jvmSerializer.jvmDeserialize((byte[]) object2);
    }

    @Override // java.io.Externalizable
    public void writeExternal(@NotNull ObjectOutput out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeObject(this.serializer);
        JvmSerializer<T> jvmSerializer = this.serializer;
        Intrinsics.checkNotNull(jvmSerializer);
        T t10 = this.value;
        Intrinsics.checkNotNull(t10);
        out.writeObject(jvmSerializer.jvmSerialize(t10));
    }

    public DefaultJvmSerializerReplacement() {
        this(null, null);
    }
}
