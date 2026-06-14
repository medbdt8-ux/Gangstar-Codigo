package kotlinx.serialization.internal;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class MapEntrySerializer extends q0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SerialDescriptor f79258c;

    private static final class MapEntry<K, V> implements Map.Entry<K, V>, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f79259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f79260b;

        public MapEntry(K k10, V v10) {
            this.f79259a = k10;
            this.f79260b = v10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MapEntry copy$default(MapEntry mapEntry, Object obj, Object obj2, int i10, Object obj3) {
            if ((i10 & 1) != 0) {
                obj = mapEntry.f79259a;
            }
            if ((i10 & 2) != 0) {
                obj2 = mapEntry.f79260b;
            }
            return mapEntry.copy(obj, obj2);
        }

        public final K component1() {
            return (K) this.f79259a;
        }

        public final V component2() {
            return (V) this.f79260b;
        }

        @NotNull
        public final MapEntry<K, V> copy(K k10, V v10) {
            return new MapEntry<>(k10, v10);
        }

        @Override // java.util.Map.Entry
        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MapEntry)) {
                return false;
            }
            MapEntry mapEntry = (MapEntry) obj;
            return Intrinsics.areEqual(this.f79259a, mapEntry.f79259a) && Intrinsics.areEqual(this.f79260b, mapEntry.f79260b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return (K) this.f79259a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return (V) this.f79260b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f79259a;
            int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
            Object obj2 = this.f79260b;
            return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @NotNull
        public String toString() {
            return "MapEntry(key=" + this.f79259a + ", value=" + this.f79260b + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapEntrySerializer(@NotNull final KSerializer keySerializer, @NotNull final KSerializer valueSerializer) {
        super(keySerializer, valueSerializer, null);
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        this.f79258c = SerialDescriptorsKt.buildSerialDescriptor("kotlin.collections.Map.Entry", b.c.f79243a, new SerialDescriptor[0], new oc.l() { // from class: kotlinx.serialization.internal.z0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return MapEntrySerializer.d(keySerializer, valueSerializer, (ClassSerialDescriptorBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(KSerializer kSerializer, KSerializer kSerializer2, ClassSerialDescriptorBuilder buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "key", kSerializer.getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "value", kSerializer2.getDescriptor(), null, false, 12, null);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.q0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object getKey(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<this>");
        return entry.getKey();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.q0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Object getValue(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<this>");
        return entry.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.q0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Map.Entry toResult(Object obj, Object obj2) {
        return new MapEntry(obj, obj2);
    }

    @Override // kotlinx.serialization.internal.q0, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.f79258c;
    }
}
