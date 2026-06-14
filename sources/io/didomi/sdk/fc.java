package io.didomi.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class fc implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<fc> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f65732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f65733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f65734c;

    public static final class a implements Parcelable.Creator<fc> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final fc createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new fc(parcel.readLong(), parcel.readString(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final fc[] newArray(int i10) {
            return new fc[i10];
        }
    }

    public fc(long j10, @NotNull String label, boolean z10) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.f65732a = j10;
        this.f65733b = label;
        this.f65734c = z10;
    }

    public final long a() {
        return this.f65732a;
    }

    @NotNull
    public final String b() {
        return this.f65733b;
    }

    public final boolean c() {
        return this.f65734c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc)) {
            return false;
        }
        fc fcVar = (fc) obj;
        return this.f65732a == fcVar.f65732a && Intrinsics.areEqual(this.f65733b, fcVar.f65733b) && this.f65734c == fcVar.f65734c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f65732a) * 31) + this.f65733b.hashCode()) * 31) + Boolean.hashCode(this.f65734c);
    }

    @NotNull
    public String toString() {
        return "PurposeVendorDisplay(id=" + this.f65732a + ", label=" + this.f65733b + ", isIab=" + this.f65734c + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeLong(this.f65732a);
        out.writeString(this.f65733b);
        out.writeInt(this.f65734c ? 1 : 0);
    }
}
