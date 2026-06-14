package io.didomi.sdk.models;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class DeviceStorageDisclosures {

    @SerializedName("disclosures")
    @Nullable
    private final List<DeviceStorageDisclosure> internalDisclosures;

    static final class a extends Lambda implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f66655a = new a();

        a() {
            super(1);
        }

        @Override // oc.l
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(@NotNull DeviceStorageDisclosure it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getIdentifier();
        }
    }

    static final class b extends Lambda implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f66656a = new b();

        b() {
            super(1);
        }

        @Override // oc.l
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(@NotNull DeviceStorageDisclosure it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getType();
        }
    }

    public DeviceStorageDisclosures(@Nullable List<DeviceStorageDisclosure> list) {
        this.internalDisclosures = list;
    }

    private final List<DeviceStorageDisclosure> component1() {
        return this.internalDisclosures;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeviceStorageDisclosures copy$default(DeviceStorageDisclosures deviceStorageDisclosures, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = deviceStorageDisclosures.internalDisclosures;
        }
        return deviceStorageDisclosures.copy(list);
    }

    @NotNull
    public final DeviceStorageDisclosures copy(@Nullable List<DeviceStorageDisclosure> list) {
        return new DeviceStorageDisclosures(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DeviceStorageDisclosures) && Intrinsics.areEqual(this.internalDisclosures, ((DeviceStorageDisclosures) obj).internalDisclosures);
    }

    @Nullable
    public final List<DeviceStorageDisclosure> getDisclosuresList() {
        List listFilterNotNull;
        List<DeviceStorageDisclosure> list = this.internalDisclosures;
        if (list == null || (listFilterNotNull = b0.filterNotNull(list)) == null) {
            return null;
        }
        return b0.sortedWith(listFilterNotNull, kotlin.comparisons.a.compareBy(a.f66655a, b.f66656a));
    }

    public int hashCode() {
        List<DeviceStorageDisclosure> list = this.internalDisclosures;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final boolean isValid() {
        List<DeviceStorageDisclosure> disclosuresList = getDisclosuresList();
        if (disclosuresList == null || disclosuresList.isEmpty()) {
            return true;
        }
        Iterator<T> it = disclosuresList.iterator();
        while (it.hasNext()) {
            if (!((DeviceStorageDisclosure) it.next()).isValid()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public String toString() {
        return "DeviceStorageDisclosures(internalDisclosures=" + this.internalDisclosures + ")";
    }
}
