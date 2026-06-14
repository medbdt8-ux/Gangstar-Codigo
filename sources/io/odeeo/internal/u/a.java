package io.odeeo.internal.u;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C1017a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b[] f75278a;

    /* JADX INFO: renamed from: io.odeeo.internal.u.a$a, reason: collision with other inner class name */
    public class C1017a implements Parcelable.Creator<a> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public interface b extends Parcelable {
        @Nullable
        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        @Nullable
        default t getWrappedMetadataFormat() {
            return null;
        }

        default void populateMediaMetadata(a0.b bVar) {
        }
    }

    public a(b... bVarArr) {
        this.f75278a = bVarArr;
    }

    public a copyWithAppendedEntries(b... bVarArr) {
        return bVarArr.length == 0 ? this : new a((b[]) g0.nullSafeArrayConcatenation(this.f75278a, bVarArr));
    }

    public a copyWithAppendedEntriesFrom(@Nullable a aVar) {
        return aVar == null ? this : copyWithAppendedEntries(aVar.f75278a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f75278a, ((a) obj).f75278a);
    }

    public b get(int i10) {
        return this.f75278a[i10];
    }

    public int hashCode() {
        return Arrays.hashCode(this.f75278a);
    }

    public int length() {
        return this.f75278a.length;
    }

    public String toString() {
        return "entries=" + Arrays.toString(this.f75278a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f75278a.length);
        for (b bVar : this.f75278a) {
            parcel.writeParcelable(bVar, 0);
        }
    }

    public a(List<? extends b> list) {
        this.f75278a = (b[]) list.toArray(new b[0]);
    }

    public a(Parcel parcel) {
        this.f75278a = new b[parcel.readInt()];
        int i10 = 0;
        while (true) {
            b[] bVarArr = this.f75278a;
            if (i10 >= bVarArr.length) {
                return;
            }
            bVarArr[i10] = (b) parcel.readParcelable(b.class.getClassLoader());
            i10++;
        }
    }
}
