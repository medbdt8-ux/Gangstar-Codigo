package io.didomi.sdk.purpose.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.facebook.internal.AnalyticsEvents;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.o0;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class PurposeCategory implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PurposeCategory> CREATOR = new a();

    @SerializedName("children")
    @NotNull
    private final List<PurposeCategory> children;

    @SerializedName("description")
    @NotNull
    private final Map<String, String> description;

    @SerializedName("icon")
    @NotNull
    private final String icon;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f67308id;

    @SerializedName("name")
    @NotNull
    private final Map<String, String> name;

    @SerializedName("purposeId")
    @NotNull
    private final String purposeId;

    @SerializedName("type")
    @NotNull
    private final String typeAsString;

    public static final class a implements Parcelable.Creator<PurposeCategory> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PurposeCategory createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i10 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            int i12 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i12);
            for (int i13 = 0; i13 != i12; i13++) {
                linkedHashMap2.put(parcel.readString(), parcel.readString());
            }
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(PurposeCategory.CREATOR.createFromParcel(parcel));
            }
            return new PurposeCategory(string, string2, string3, string4, linkedHashMap, linkedHashMap2, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PurposeCategory[] newArray(int i10) {
            return new PurposeCategory[i10];
        }
    }

    public PurposeCategory() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PurposeCategory copy$default(PurposeCategory purposeCategory, String str, String str2, String str3, String str4, Map map, Map map2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = purposeCategory.f67308id;
        }
        if ((i10 & 2) != 0) {
            str2 = purposeCategory.purposeId;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = purposeCategory.icon;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = purposeCategory.typeAsString;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            map = purposeCategory.name;
        }
        Map map3 = map;
        if ((i10 & 32) != 0) {
            map2 = purposeCategory.description;
        }
        Map map4 = map2;
        if ((i10 & 64) != 0) {
            list = purposeCategory.children;
        }
        return purposeCategory.copy(str, str5, str6, str7, map3, map4, list);
    }

    @NotNull
    public final String component1() {
        return this.f67308id;
    }

    @NotNull
    public final String component2() {
        return this.purposeId;
    }

    @NotNull
    public final String component3() {
        return this.icon;
    }

    @NotNull
    public final String component4$android_release() {
        return this.typeAsString;
    }

    @NotNull
    public final Map<String, String> component5() {
        return this.name;
    }

    @NotNull
    public final Map<String, String> component6() {
        return this.description;
    }

    @NotNull
    public final List<PurposeCategory> component7() {
        return this.children;
    }

    @NotNull
    public final PurposeCategory copy(@NotNull String id2, @NotNull String purposeId, @NotNull String icon, @NotNull String typeAsString, @NotNull Map<String, String> name, @NotNull Map<String, String> description, @NotNull List<PurposeCategory> children) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(typeAsString, "typeAsString");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(children, "children");
        return new PurposeCategory(id2, purposeId, icon, typeAsString, name, description, children);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurposeCategory)) {
            return false;
        }
        PurposeCategory purposeCategory = (PurposeCategory) obj;
        return Intrinsics.areEqual(this.f67308id, purposeCategory.f67308id) && Intrinsics.areEqual(this.purposeId, purposeCategory.purposeId) && Intrinsics.areEqual(this.icon, purposeCategory.icon) && Intrinsics.areEqual(this.typeAsString, purposeCategory.typeAsString) && Intrinsics.areEqual(this.name, purposeCategory.name) && Intrinsics.areEqual(this.description, purposeCategory.description) && Intrinsics.areEqual(this.children, purposeCategory.children);
    }

    @NotNull
    public final List<PurposeCategory> getChildren() {
        return this.children;
    }

    @NotNull
    public final Map<String, String> getDescription() {
        return this.description;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getId() {
        return this.f67308id;
    }

    @NotNull
    public final Map<String, String> getName() {
        return this.name;
    }

    @NotNull
    public final String getPurposeId() {
        return this.purposeId;
    }

    @NotNull
    public final String getTypeAsString$android_release() {
        return this.typeAsString;
    }

    public int hashCode() {
        return (((((((((((this.f67308id.hashCode() * 31) + this.purposeId.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.typeAsString.hashCode()) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.children.hashCode();
    }

    @NotNull
    public String toString() {
        return "PurposeCategory(id=" + this.f67308id + ", purposeId=" + this.purposeId + ", icon=" + this.icon + ", typeAsString=" + this.typeAsString + ", name=" + this.name + ", description=" + this.description + ", children=" + this.children + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f67308id);
        out.writeString(this.purposeId);
        out.writeString(this.icon);
        out.writeString(this.typeAsString);
        Map<String, String> map = this.name;
        out.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            out.writeString(entry.getKey());
            out.writeString(entry.getValue());
        }
        Map<String, String> map2 = this.description;
        out.writeInt(map2.size());
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            out.writeString(entry2.getKey());
            out.writeString(entry2.getValue());
        }
        List<PurposeCategory> list = this.children;
        out.writeInt(list.size());
        Iterator<PurposeCategory> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(out, i10);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Keep
    public static final class Type {
        private static final /* synthetic */ kc.a $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;

        @NotNull
        public static final a Companion;

        @NotNull
        private final String value;
        public static final Type Unknown = new Type(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN, 0, null, 1, null);
        public static final Type Purpose = new Type("Purpose", 1, "purpose");
        public static final Type Category = new Type("Category", 2, "category");

        public static final class a {
            public /* synthetic */ a(l lVar) {
                this();
            }

            @NotNull
            public final Type a(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                Locale ENGLISH = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                String lowerCase = value.toLowerCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                Type type = Type.Purpose;
                if (Intrinsics.areEqual(lowerCase, type.getValue())) {
                    return type;
                }
                Type type2 = Type.Category;
                return Intrinsics.areEqual(lowerCase, type2.getValue()) ? type2 : Type.Unknown;
            }

            private a() {
            }
        }

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Unknown, Purpose, Category};
        }

        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
            Companion = new a(null);
        }

        private Type(String str, int i10, String str2) {
            this.value = str2;
        }

        @NotNull
        public static kc.a getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        /* synthetic */ Type(String str, int i10, String str2, int i11, l lVar) {
            this(str, i10, (i11 & 1) != 0 ? "" : str2);
        }
    }

    public PurposeCategory(@NotNull String id2, @NotNull String purposeId, @NotNull String icon, @NotNull String typeAsString, @NotNull Map<String, String> name, @NotNull Map<String, String> description, @NotNull List<PurposeCategory> children) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(typeAsString, "typeAsString");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(children, "children");
        this.f67308id = id2;
        this.purposeId = purposeId;
        this.icon = icon;
        this.typeAsString = typeAsString;
        this.name = name;
        this.description = description;
        this.children = children;
    }

    public /* synthetic */ PurposeCategory(String str, String str2, String str3, String str4, Map map, Map map2, List list, int i10, l lVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) == 0 ? str4 : "", (i10 & 16) != 0 ? o0.emptyMap() : map, (i10 & 32) != 0 ? o0.emptyMap() : map2, (i10 & 64) != 0 ? new ArrayList() : list);
    }
}
