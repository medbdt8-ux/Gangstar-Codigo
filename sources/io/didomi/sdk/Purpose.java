package io.didomi.sdk;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class Purpose {

    @SerializedName("description")
    @NotNull
    private final String descriptionText;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f65135id;

    @SerializedName("name")
    @NotNull
    private final String name;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Purpose(@NotNull String id2) {
        this(id2, null, null, 6, null);
        Intrinsics.checkNotNullParameter(id2, "id");
    }

    public static /* synthetic */ Purpose copy$default(Purpose purpose, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = purpose.f65135id;
        }
        if ((i10 & 2) != 0) {
            str2 = purpose.name;
        }
        if ((i10 & 4) != 0) {
            str3 = purpose.descriptionText;
        }
        return purpose.copy(str, str2, str3);
    }

    public static /* synthetic */ void getDescription$annotations() {
    }

    @NotNull
    public final String component1() {
        return this.f65135id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.descriptionText;
    }

    @NotNull
    public final Purpose copy(@NotNull String id2, @NotNull String name, @NotNull String descriptionText) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
        return new Purpose(id2, name, descriptionText);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Purpose)) {
            return false;
        }
        Purpose purpose = (Purpose) obj;
        return Intrinsics.areEqual(this.f65135id, purpose.f65135id) && Intrinsics.areEqual(this.name, purpose.name) && Intrinsics.areEqual(this.descriptionText, purpose.descriptionText);
    }

    @NotNull
    public final String getDescription() {
        return this.descriptionText;
    }

    @NotNull
    public final String getDescriptionText() {
        return this.descriptionText;
    }

    @NotNull
    public final String getId() {
        return this.f65135id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((this.f65135id.hashCode() * 31) + this.name.hashCode()) * 31) + this.descriptionText.hashCode();
    }

    @NotNull
    public String toString() {
        return "Purpose(id=" + this.f65135id + ", name=" + this.name + ", descriptionText=" + this.descriptionText + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Purpose(@NotNull String id2, @NotNull String name) {
        this(id2, name, null, 4, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public Purpose(@NotNull String id2, @NotNull String name, @NotNull String descriptionText) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
        this.f65135id = id2;
        this.name = name;
        this.descriptionText = descriptionText;
    }

    public /* synthetic */ Purpose(String str, String str2, String str3, int i10, kotlin.jvm.internal.l lVar) {
        this(str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3);
    }
}
