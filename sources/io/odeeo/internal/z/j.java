package io.odeeo.internal.z;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.s0.g0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class j extends h {
    public static final Parcelable.Creator<j> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f76426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f76427f;

    public class a implements Parcelable.Creator<j> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public j createFromParcel(Parcel parcel) {
            return new j(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public j[] newArray(int i10) {
            return new j[i10];
        }
    }

    public j(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super(MlltFrame.ID);
        this.f76423b = i10;
        this.f76424c = i11;
        this.f76425d = i12;
        this.f76426e = iArr;
        this.f76427f = iArr2;
    }

    @Override // io.odeeo.internal.z.h, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f76423b == jVar.f76423b && this.f76424c == jVar.f76424c && this.f76425d == jVar.f76425d && Arrays.equals(this.f76426e, jVar.f76426e) && Arrays.equals(this.f76427f, jVar.f76427f);
    }

    public int hashCode() {
        return ((((((((this.f76423b + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f76424c) * 31) + this.f76425d) * 31) + Arrays.hashCode(this.f76426e)) * 31) + Arrays.hashCode(this.f76427f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f76423b);
        parcel.writeInt(this.f76424c);
        parcel.writeInt(this.f76425d);
        parcel.writeIntArray(this.f76426e);
        parcel.writeIntArray(this.f76427f);
    }

    public j(Parcel parcel) {
        super(MlltFrame.ID);
        this.f76423b = parcel.readInt();
        this.f76424c = parcel.readInt();
        this.f76425d = parcel.readInt();
        this.f76426e = (int[]) g0.castNonNull(parcel.createIntArray());
        this.f76427f = (int[]) g0.castNonNull(parcel.createIntArray());
    }
}
