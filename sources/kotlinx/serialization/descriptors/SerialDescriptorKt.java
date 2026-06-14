package kotlinx.serialization.descriptors;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SerialDescriptorKt {

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f79232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SerialDescriptor f79233b;

        a(SerialDescriptor serialDescriptor) {
            this.f79233b = serialDescriptor;
            this.f79232a = serialDescriptor.getElementsCount();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f79232a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public SerialDescriptor next() {
            SerialDescriptor serialDescriptor = this.f79233b;
            int elementsCount = serialDescriptor.getElementsCount();
            int i10 = this.f79232a;
            this.f79232a = i10 - 1;
            return serialDescriptor.getElementDescriptor(elementsCount - i10);
        }
    }

    public static final class b implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f79234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SerialDescriptor f79235b;

        b(SerialDescriptor serialDescriptor) {
            this.f79235b = serialDescriptor;
            this.f79234a = serialDescriptor.getElementsCount();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f79234a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public String next() {
            SerialDescriptor serialDescriptor = this.f79235b;
            int elementsCount = serialDescriptor.getElementsCount();
            int i10 = this.f79234a;
            this.f79234a = i10 - 1;
            return serialDescriptor.getElementName(elementsCount - i10);
        }
    }

    public static final class c implements Iterable, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SerialDescriptor f79236a;

        public c(SerialDescriptor serialDescriptor) {
            this.f79236a = serialDescriptor;
        }

        @Override // java.lang.Iterable
        public Iterator<SerialDescriptor> iterator() {
            return new a(this.f79236a);
        }
    }

    public static final class d implements Iterable, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SerialDescriptor f79237a;

        public d(SerialDescriptor serialDescriptor) {
            this.f79237a = serialDescriptor;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return new b(this.f79237a);
        }
    }

    @NotNull
    public static final Iterable<SerialDescriptor> getElementDescriptors(@NotNull SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        return new c(serialDescriptor);
    }

    @NotNull
    public static final Iterable<String> getElementNames(@NotNull SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        return new d(serialDescriptor);
    }
}
