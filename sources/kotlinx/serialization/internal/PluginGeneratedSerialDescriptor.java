package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class PluginGeneratedSerialDescriptor implements SerialDescriptor, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f79263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GeneratedSerializer f79264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f79265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f79267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List[] f79268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f79269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f79270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map f79271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final kotlin.f f79272j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final kotlin.f f79273k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final kotlin.f f79274l;

    public PluginGeneratedSerialDescriptor(@NotNull String serialName, @Nullable GeneratedSerializer<?> generatedSerializer, int i10) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f79263a = serialName;
        this.f79264b = generatedSerializer;
        this.f79265c = i10;
        this.f79266d = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f79267e = strArr;
        int i12 = this.f79265c;
        this.f79268f = new List[i12];
        this.f79270h = new boolean[i12];
        this.f79271i = kotlin.collections.o0.emptyMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f77505b;
        this.f79272j = kotlin.g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: kotlinx.serialization.internal.p1
            @Override // oc.a
            public final Object invoke() {
                return PluginGeneratedSerialDescriptor.f(this.f79375a);
            }
        });
        this.f79273k = kotlin.g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: kotlinx.serialization.internal.q1
            @Override // oc.a
            public final Object invoke() {
                return PluginGeneratedSerialDescriptor.i(this.f79382a);
            }
        });
        this.f79274l = kotlin.g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: kotlinx.serialization.internal.r1
            @Override // oc.a
            public final Object invoke() {
                return Integer.valueOf(PluginGeneratedSerialDescriptor.d(this.f79386a));
            }
        });
    }

    public static /* synthetic */ void addElement$default(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor, String str, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        pluginGeneratedSerialDescriptor.addElement(str, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        return PluginGeneratedSerialDescriptorKt.hashCodeImpl(pluginGeneratedSerialDescriptor, pluginGeneratedSerialDescriptor.getTypeParameterDescriptors$kotlinx_serialization_core());
    }

    private final Map e() {
        HashMap map = new HashMap();
        int length = this.f79267e.length;
        for (int i10 = 0; i10 < length; i10++) {
            map.put(this.f79267e[i10], Integer.valueOf(i10));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer[] f(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer[] kSerializerArrChildSerializers;
        GeneratedSerializer generatedSerializer = pluginGeneratedSerialDescriptor.f79264b;
        return (generatedSerializer == null || (kSerializerArrChildSerializers = generatedSerializer.childSerializers()) == null) ? t1.f79394a : kSerializerArrChildSerializers;
    }

    private final KSerializer[] g() {
        return (KSerializer[]) this.f79272j.getValue();
    }

    private final int h() {
        return ((Number) this.f79274l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SerialDescriptor[] i(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        ArrayList arrayList;
        KSerializer[] kSerializerArrTypeParametersSerializers;
        GeneratedSerializer generatedSerializer = pluginGeneratedSerialDescriptor.f79264b;
        if (generatedSerializer == null || (kSerializerArrTypeParametersSerializers = generatedSerializer.typeParametersSerializers()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                arrayList.add(kSerializer.getDescriptor());
            }
        }
        return Platform_commonKt.compactArray(arrayList);
    }

    public final void addElement(@NotNull String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        String[] strArr = this.f79267e;
        int i10 = this.f79266d + 1;
        this.f79266d = i10;
        strArr[i10] = name;
        this.f79270h[i10] = z10;
        this.f79268f[i10] = null;
        if (i10 == this.f79265c - 1) {
            this.f79271i = e();
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PluginGeneratedSerialDescriptor) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (Intrinsics.areEqual(getSerialName(), serialDescriptor.getSerialName()) && Arrays.equals(getTypeParameterDescriptors$kotlinx_serialization_core(), ((PluginGeneratedSerialDescriptor) obj).getTypeParameterDescriptors$kotlinx_serialization_core()) && getElementsCount() == serialDescriptor.getElementsCount()) {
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
        List<Annotation> list = this.f79269g;
        return list == null ? kotlin.collections.b0.emptyList() : list;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public List<Annotation> getElementAnnotations(int i10) {
        List<Annotation> list = this.f79268f[i10];
        return list == null ? kotlin.collections.b0.emptyList() : list;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public SerialDescriptor getElementDescriptor(int i10) {
        return g()[i10].getDescriptor();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int getElementIndex(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = (Integer) this.f79271i.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public String getElementName(int i10) {
        return this.f79267e[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int getElementsCount() {
        return this.f79265c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public cd.g getKind() {
        return b.a.f79241a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public String getSerialName() {
        return this.f79263a;
    }

    @Override // kotlinx.serialization.internal.k
    @NotNull
    public Set<String> getSerialNames() {
        return this.f79271i.keySet();
    }

    @NotNull
    public final SerialDescriptor[] getTypeParameterDescriptors$kotlinx_serialization_core() {
        return (SerialDescriptor[]) this.f79273k.getValue();
    }

    public int hashCode() {
        return h();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isElementOptional(int i10) {
        return this.f79270h[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public /* bridge */ /* synthetic */ boolean isInline() {
        return super.isInline();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public /* bridge */ /* synthetic */ boolean isNullable() {
        return super.isNullable();
    }

    public final void pushAnnotation(@NotNull Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        List arrayList = this.f79268f[this.f79266d];
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.f79268f[this.f79266d] = arrayList;
        }
        arrayList.add(annotation);
    }

    public final void pushClassAnnotation(@NotNull Annotation a10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        if (this.f79269g == null) {
            this.f79269g = new ArrayList(1);
        }
        List list = this.f79269g;
        Intrinsics.checkNotNull(list);
        list.add(a10);
    }

    @NotNull
    public String toString() {
        return PluginGeneratedSerialDescriptorKt.toStringImpl(this);
    }

    public /* synthetic */ PluginGeneratedSerialDescriptor(String str, GeneratedSerializer generatedSerializer, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(str, (i11 & 2) != 0 ? null : generatedSerializer, i10);
    }
}
