package io.didomi.sdk;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.models.DataProcessingNamespaces;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class CustomPurpose {

    @SerializedName("description")
    @Nullable
    private Map<String, String> description;

    @SerializedName("descriptionLegal")
    @Nullable
    private final Map<String, String> descriptionLegal;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f65117id;

    @SerializedName("name")
    @Nullable
    private final Map<String, String> name;

    @SerializedName("namespaces")
    @Nullable
    private final DataProcessingNamespaces namespaces;

    @SerializedName("type")
    @Nullable
    private final String type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomPurpose(@NotNull String id2) {
        this(id2, null, null, null, null, null, 62, null);
        Intrinsics.checkNotNullParameter(id2, "id");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomPurpose copy$default(CustomPurpose customPurpose, String str, Map map, Map map2, Map map3, String str2, DataProcessingNamespaces dataProcessingNamespaces, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = customPurpose.f65117id;
        }
        if ((i10 & 2) != 0) {
            map = customPurpose.name;
        }
        Map map4 = map;
        if ((i10 & 4) != 0) {
            map2 = customPurpose.description;
        }
        Map map5 = map2;
        if ((i10 & 8) != 0) {
            map3 = customPurpose.descriptionLegal;
        }
        Map map6 = map3;
        if ((i10 & 16) != 0) {
            str2 = customPurpose.type;
        }
        String str3 = str2;
        if ((i10 & 32) != 0) {
            dataProcessingNamespaces = customPurpose.namespaces;
        }
        return customPurpose.copy(str, map4, map5, map6, str3, dataProcessingNamespaces);
    }

    @NotNull
    public final String component1() {
        return this.f65117id;
    }

    @Nullable
    public final Map<String, String> component2() {
        return this.name;
    }

    @Nullable
    public final Map<String, String> component3() {
        return this.description;
    }

    @Nullable
    public final Map<String, String> component4() {
        return this.descriptionLegal;
    }

    @Nullable
    public final String component5() {
        return this.type;
    }

    @Nullable
    public final DataProcessingNamespaces component6() {
        return this.namespaces;
    }

    @NotNull
    public final CustomPurpose copy(@NotNull String id2, @Nullable Map<String, String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable String str, @Nullable DataProcessingNamespaces dataProcessingNamespaces) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return new CustomPurpose(id2, map, map2, map3, str, dataProcessingNamespaces);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomPurpose)) {
            return false;
        }
        CustomPurpose customPurpose = (CustomPurpose) obj;
        return Intrinsics.areEqual(this.f65117id, customPurpose.f65117id) && Intrinsics.areEqual(this.name, customPurpose.name) && Intrinsics.areEqual(this.description, customPurpose.description) && Intrinsics.areEqual(this.descriptionLegal, customPurpose.descriptionLegal) && Intrinsics.areEqual(this.type, customPurpose.type) && Intrinsics.areEqual(this.namespaces, customPurpose.namespaces);
    }

    @Nullable
    public final Map<String, String> getDescription() {
        return this.description;
    }

    @Nullable
    public final Map<String, String> getDescriptionLegal() {
        return this.descriptionLegal;
    }

    @NotNull
    public final String getId() {
        return this.f65117id;
    }

    @Nullable
    public final Map<String, String> getName() {
        return this.name;
    }

    @Nullable
    public final DataProcessingNamespaces getNamespaces() {
        return this.namespaces;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.f65117id.hashCode() * 31;
        Map<String, String> map = this.name;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.description;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.descriptionLegal;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str = this.type;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        DataProcessingNamespaces dataProcessingNamespaces = this.namespaces;
        return iHashCode5 + (dataProcessingNamespaces != null ? dataProcessingNamespaces.hashCode() : 0);
    }

    public final void setDescription(@Nullable Map<String, String> map) {
        this.description = map;
    }

    @NotNull
    public String toString() {
        return "CustomPurpose(id=" + this.f65117id + ", name=" + this.name + ", description=" + this.description + ", descriptionLegal=" + this.descriptionLegal + ", type=" + this.type + ", namespaces=" + this.namespaces + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomPurpose(@NotNull String id2, @Nullable Map<String, String> map) {
        this(id2, map, null, null, null, null, 60, null);
        Intrinsics.checkNotNullParameter(id2, "id");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomPurpose(@NotNull String id2, @Nullable Map<String, String> map, @Nullable Map<String, String> map2) {
        this(id2, map, map2, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(id2, "id");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomPurpose(@NotNull String id2, @Nullable Map<String, String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3) {
        this(id2, map, map2, map3, null, null, 48, null);
        Intrinsics.checkNotNullParameter(id2, "id");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomPurpose(@NotNull String id2, @Nullable Map<String, String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable String str) {
        this(id2, map, map2, map3, str, null, 32, null);
        Intrinsics.checkNotNullParameter(id2, "id");
    }

    public CustomPurpose(@NotNull String id2, @Nullable Map<String, String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable String str, @Nullable DataProcessingNamespaces dataProcessingNamespaces) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.f65117id = id2;
        this.name = map;
        this.description = map2;
        this.descriptionLegal = map3;
        this.type = str;
        this.namespaces = dataProcessingNamespaces;
    }

    public /* synthetic */ CustomPurpose(String str, Map map, Map map2, Map map3, String str2, DataProcessingNamespaces dataProcessingNamespaces, int i10, kotlin.jvm.internal.l lVar) {
        this(str, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : map2, (i10 & 8) != 0 ? null : map3, (i10 & 16) != 0 ? null : str2, (i10 & 32) == 0 ? dataProcessingNamespaces : null);
    }
}
