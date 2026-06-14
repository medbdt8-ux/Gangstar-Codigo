package cd;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.Platform_commonKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptorKt;
import kotlinx.serialization.internal.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements SerialDescriptor, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f5282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f5284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f5285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f5286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SerialDescriptor[] f5287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List[] f5288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean[] f5289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f5290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final SerialDescriptor[] f5291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final kotlin.f f5292l;

    public d(@NotNull String serialName, @NotNull g kind, int i10, @NotNull List<? extends SerialDescriptor> typeParameters, @NotNull ClassSerialDescriptorBuilder builder) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f5281a = serialName;
        this.f5282b = kind;
        this.f5283c = i10;
        this.f5284d = builder.getAnnotations();
        this.f5285e = b0.toHashSet(builder.getElementNames$kotlinx_serialization_core());
        String[] strArr = (String[]) builder.getElementNames$kotlinx_serialization_core().toArray(new String[0]);
        this.f5286f = strArr;
        this.f5287g = Platform_commonKt.compactArray(builder.getElementDescriptors$kotlinx_serialization_core());
        this.f5288h = (List[]) builder.getElementAnnotations$kotlinx_serialization_core().toArray(new List[0]);
        this.f5289i = b0.toBooleanArray(builder.getElementOptionality$kotlinx_serialization_core());
        Iterable<IndexedValue> iterableWithIndex = n.withIndex(strArr);
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(iterableWithIndex, 10));
        for (IndexedValue indexedValue : iterableWithIndex) {
            arrayList.add(TuplesKt.to(indexedValue.getValue(), Integer.valueOf(indexedValue.getIndex())));
        }
        this.f5290j = o0.toMap(arrayList);
        this.f5291k = Platform_commonKt.compactArray(typeParameters);
        this.f5292l = kotlin.g.lazy(new oc.a() { // from class: cd.c
            @Override // oc.a
            public final Object invoke() {
                return Integer.valueOf(d.b(this.f5280a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(d dVar) {
        return PluginGeneratedSerialDescriptorKt.hashCodeImpl(dVar, dVar.f5291k);
    }

    private final int c() {
        return ((Number) this.f5292l.getValue()).intValue();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (Intrinsics.areEqual(getSerialName(), serialDescriptor.getSerialName()) && Arrays.equals(this.f5291k, ((d) obj).f5291k) && getElementsCount() == serialDescriptor.getElementsCount()) {
                int elementsCount = getElementsCount();
                for (int i10 = 0; i10 < elementsCount; i10++) {
                    if (Intrinsics.areEqual(getElementDescriptor(i10).getSerialName(), serialDescriptor.getElementDescriptor(i10).getSerialName()) && Intrinsics.areEqual(getElementDescriptor(i10).getKind(), serialDescriptor.getElementDescriptor(i10).getKind())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public List<Annotation> getAnnotations() {
        return this.f5284d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public List<Annotation> getElementAnnotations(int i10) {
        return this.f5288h[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public SerialDescriptor getElementDescriptor(int i10) {
        return this.f5287g[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int getElementIndex(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = (Integer) this.f5290j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public String getElementName(int i10) {
        return this.f5286f[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int getElementsCount() {
        return this.f5283c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public g getKind() {
        return this.f5282b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public String getSerialName() {
        return this.f5281a;
    }

    @Override // kotlinx.serialization.internal.k
    @NotNull
    public Set<String> getSerialNames() {
        return this.f5285e;
    }

    public int hashCode() {
        return c();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isElementOptional(int i10) {
        return this.f5289i[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public /* bridge */ /* synthetic */ boolean isInline() {
        return super.isInline();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public /* bridge */ /* synthetic */ boolean isNullable() {
        return super.isNullable();
    }

    @NotNull
    public String toString() {
        return PluginGeneratedSerialDescriptorKt.toStringImpl(this);
    }
}
