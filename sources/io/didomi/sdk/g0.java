package io.didomi.sdk;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("id")
    @Nullable
    private final String f65805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("iabId")
    @Nullable
    private final String f65806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("name")
    @Nullable
    private final String f65807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("description")
    @Nullable
    private final String f65808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("descriptionLegal")
    @Nullable
    private final String f65809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("illustrations")
    @Nullable
    private List<String> f65810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final transient Boolean f65811g;

    public g0() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    @Nullable
    public final String a() {
        return this.f65808d;
    }

    @Nullable
    public final String b() {
        return this.f65809e;
    }

    @Nullable
    public final String c() {
        return this.f65806b;
    }

    @Nullable
    public final String d() {
        return this.f65805a;
    }

    @Nullable
    public final List<String> e() {
        return this.f65810f;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.areEqual(this.f65805a, g0Var.f65805a) && Intrinsics.areEqual(this.f65806b, g0Var.f65806b) && Intrinsics.areEqual(this.f65807c, g0Var.f65807c) && Intrinsics.areEqual(this.f65808d, g0Var.f65808d) && Intrinsics.areEqual(this.f65809e, g0Var.f65809e) && Intrinsics.areEqual(this.f65810f, g0Var.f65810f) && Intrinsics.areEqual(this.f65811g, g0Var.f65811g);
    }

    @Nullable
    public final String f() {
        return this.f65807c;
    }

    @Nullable
    public final Boolean g() {
        return this.f65811g;
    }

    public int hashCode() {
        String str = this.f65805a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f65806b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65807c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65808d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f65809e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.f65810f;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.f65811g;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConfigPurpose(id=" + this.f65805a + ", iabId=" + this.f65806b + ", name=" + this.f65807c + ", description=" + this.f65808d + ", descriptionLegal=" + this.f65809e + ", illustrations=" + this.f65810f + ", isSpecialFeature=" + this.f65811g + ")";
    }

    public g0(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable List<String> list, @Nullable Boolean bool) {
        this.f65805a = str;
        this.f65806b = str2;
        this.f65807c = str3;
        this.f65808d = str4;
        this.f65809e = str5;
        this.f65810f = list;
        this.f65811g = bool;
    }

    public /* synthetic */ g0(String str, String str2, String str3, String str4, String str5, List list, Boolean bool, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : list, (i10 & 64) != 0 ? null : bool);
    }
}
