package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ClassSerialDescriptorBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f79224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f79225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f79226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f79227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f79228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f79229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f79230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f79231h;

    public ClassSerialDescriptorBuilder(@NotNull String serialName) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f79224a = serialName;
        this.f79226c = b0.emptyList();
        this.f79227d = new ArrayList();
        this.f79228e = new HashSet();
        this.f79229f = new ArrayList();
        this.f79230g = new ArrayList();
        this.f79231h = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void element$default(ClassSerialDescriptorBuilder classSerialDescriptorBuilder, String str, SerialDescriptor serialDescriptor, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = b0.emptyList();
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        classSerialDescriptorBuilder.element(str, serialDescriptor, list, z10);
    }

    public static /* synthetic */ void getAnnotations$annotations() {
    }

    public static /* synthetic */ void isNullable$annotations() {
    }

    public final void element(@NotNull String elementName, @NotNull SerialDescriptor descriptor, @NotNull List<? extends Annotation> annotations, boolean z10) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (this.f79228e.add(elementName)) {
            this.f79227d.add(elementName);
            this.f79229f.add(descriptor);
            this.f79230g.add(annotations);
            this.f79231h.add(Boolean.valueOf(z10));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + elementName + "' is already registered in " + this.f79224a).toString());
    }

    @NotNull
    public final List<Annotation> getAnnotations() {
        return this.f79226c;
    }

    @NotNull
    public final List<List<Annotation>> getElementAnnotations$kotlinx_serialization_core() {
        return this.f79230g;
    }

    @NotNull
    public final List<SerialDescriptor> getElementDescriptors$kotlinx_serialization_core() {
        return this.f79229f;
    }

    @NotNull
    public final List<String> getElementNames$kotlinx_serialization_core() {
        return this.f79227d;
    }

    @NotNull
    public final List<Boolean> getElementOptionality$kotlinx_serialization_core() {
        return this.f79231h;
    }

    @NotNull
    public final String getSerialName() {
        return this.f79224a;
    }

    public final boolean isNullable() {
        return this.f79225b;
    }

    public final void setAnnotations(@NotNull List<? extends Annotation> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f79226c = list;
    }

    public final void setNullable(boolean z10) {
        this.f79225b = z10;
    }
}
