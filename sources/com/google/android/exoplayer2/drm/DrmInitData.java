package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SchemeData[] f21857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21859c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21860e;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f21861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f21862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f21863c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f21864e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f21865f;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SchemeData[] newArray(int i10) {
                return new SchemeData[i10];
            }
        }

        public SchemeData(UUID uuid, String str, @Nullable byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public boolean canReplace(SchemeData schemeData) {
            return hasData() && !schemeData.hasData() && matches(schemeData.f21862b);
        }

        @CheckResult
        public SchemeData copyWithData(@Nullable byte[] bArr) {
            return new SchemeData(this.f21862b, this.f21863c, this.f21864e, bArr);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return Util.areEqual(this.f21863c, schemeData.f21863c) && Util.areEqual(this.f21864e, schemeData.f21864e) && Util.areEqual(this.f21862b, schemeData.f21862b) && Arrays.equals(this.f21865f, schemeData.f21865f);
        }

        public boolean hasData() {
            return this.f21865f != null;
        }

        public int hashCode() {
            if (this.f21861a == 0) {
                int iHashCode = this.f21862b.hashCode() * 31;
                String str = this.f21863c;
                this.f21861a = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f21864e.hashCode()) * 31) + Arrays.hashCode(this.f21865f);
            }
            return this.f21861a;
        }

        public boolean matches(UUID uuid) {
            return C.f21022a.equals(this.f21862b) || uuid.equals(this.f21862b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f21862b.getMostSignificantBits());
            parcel.writeLong(this.f21862b.getLeastSignificantBits());
            parcel.writeString(this.f21863c);
            parcel.writeString(this.f21864e);
            parcel.writeByteArray(this.f21865f);
        }

        public SchemeData(UUID uuid, @Nullable String str, String str2, @Nullable byte[] bArr) {
            this.f21862b = (UUID) Assertions.checkNotNull(uuid);
            this.f21863c = str;
            this.f21864e = (String) Assertions.checkNotNull(str2);
            this.f21865f = bArr;
        }

        SchemeData(Parcel parcel) {
            this.f21862b = new UUID(parcel.readLong(), parcel.readLong());
            this.f21863c = parcel.readString();
            this.f21864e = (String) Util.castNonNull(parcel.readString());
            this.f21865f = parcel.createByteArray();
        }
    }

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public DrmInitData[] newArray(int i10) {
            return new DrmInitData[i10];
        }
    }

    public DrmInitData(List<SchemeData> list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    private static boolean c(ArrayList arrayList, int i10, UUID uuid) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (((SchemeData) arrayList.get(i11)).f21862b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static DrmInitData createSessionCreationData(@Nullable DrmInitData drmInitData, @Nullable DrmInitData drmInitData2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f21859c;
            for (SchemeData schemeData : drmInitData.f21857a) {
                if (schemeData.hasData()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f21859c;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f21857a) {
                if (schemeData2.hasData() && !c(arrayList, size, schemeData2.f21862b)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    @CheckResult
    public DrmInitData copyWithSchemeType(@Nullable String str) {
        return Util.areEqual(this.f21859c, str) ? this : new DrmInitData(str, false, this.f21857a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DrmInitData.class != obj.getClass()) {
            return false;
        }
        DrmInitData drmInitData = (DrmInitData) obj;
        return Util.areEqual(this.f21859c, drmInitData.f21859c) && Arrays.equals(this.f21857a, drmInitData.f21857a);
    }

    public SchemeData get(int i10) {
        return this.f21857a[i10];
    }

    public int hashCode() {
        if (this.f21858b == 0) {
            String str = this.f21859c;
            this.f21858b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f21857a);
        }
        return this.f21858b;
    }

    public DrmInitData merge(DrmInitData drmInitData) {
        String str;
        String str2 = this.f21859c;
        Assertions.checkState(str2 == null || (str = drmInitData.f21859c) == null || TextUtils.equals(str2, str));
        String str3 = this.f21859c;
        if (str3 == null) {
            str3 = drmInitData.f21859c;
        }
        return new DrmInitData(str3, (SchemeData[]) Util.nullSafeArrayConcatenation(this.f21857a, drmInitData.f21857a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f21859c);
        parcel.writeTypedArray(this.f21857a, 0);
    }

    public DrmInitData(@Nullable String str, List<SchemeData> list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    @Override // java.util.Comparator
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = C.f21022a;
        return uuid.equals(schemeData.f21862b) ? uuid.equals(schemeData2.f21862b) ? 0 : 1 : schemeData.f21862b.compareTo(schemeData2.f21862b);
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this((String) null, schemeDataArr);
    }

    public DrmInitData(@Nullable String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    private DrmInitData(String str, boolean z10, SchemeData... schemeDataArr) {
        this.f21859c = str;
        schemeDataArr = z10 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f21857a = schemeDataArr;
        this.f21860e = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    DrmInitData(Parcel parcel) {
        this.f21859c = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) Util.castNonNull((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f21857a = schemeDataArr;
        this.f21860e = schemeDataArr.length;
    }
}
