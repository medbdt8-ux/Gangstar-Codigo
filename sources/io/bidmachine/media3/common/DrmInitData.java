package io.bidmachine.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SchemeData[] f57261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f57262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57263c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57264e;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f57265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f57266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f57267c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f57268e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f57269f;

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
            return hasData() && !schemeData.hasData() && matches(schemeData.f57266b);
        }

        @CheckResult
        public SchemeData copyWithData(@Nullable byte[] bArr) {
            return new SchemeData(this.f57266b, this.f57267c, this.f57268e, bArr);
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
            return Objects.equals(this.f57267c, schemeData.f57267c) && Objects.equals(this.f57268e, schemeData.f57268e) && Objects.equals(this.f57266b, schemeData.f57266b) && Arrays.equals(this.f57269f, schemeData.f57269f);
        }

        public boolean hasData() {
            return this.f57269f != null;
        }

        public int hashCode() {
            if (this.f57265a == 0) {
                int iHashCode = this.f57266b.hashCode() * 31;
                String str = this.f57267c;
                this.f57265a = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f57268e.hashCode()) * 31) + Arrays.hashCode(this.f57269f);
            }
            return this.f57265a;
        }

        public boolean matches(UUID uuid) {
            return C.f57222a.equals(this.f57266b) || uuid.equals(this.f57266b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f57266b.getMostSignificantBits());
            parcel.writeLong(this.f57266b.getLeastSignificantBits());
            parcel.writeString(this.f57267c);
            parcel.writeString(this.f57268e);
            parcel.writeByteArray(this.f57269f);
        }

        public SchemeData(UUID uuid, @Nullable String str, String str2, @Nullable byte[] bArr) {
            this.f57266b = (UUID) Assertions.checkNotNull(uuid);
            this.f57267c = str;
            this.f57268e = MimeTypes.normalizeMimeType((String) Assertions.checkNotNull(str2));
            this.f57269f = bArr;
        }

        SchemeData(Parcel parcel) {
            this.f57266b = new UUID(parcel.readLong(), parcel.readLong());
            this.f57267c = parcel.readString();
            this.f57268e = (String) Util.castNonNull(parcel.readString());
            this.f57269f = parcel.createByteArray();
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
            if (((SchemeData) arrayList.get(i11)).f57266b.equals(uuid)) {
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
            str = drmInitData.f57263c;
            for (SchemeData schemeData : drmInitData.f57261a) {
                if (schemeData.hasData()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f57263c;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f57261a) {
                if (schemeData2.hasData() && !c(arrayList, size, schemeData2.f57266b)) {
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
        return Objects.equals(this.f57263c, str) ? this : new DrmInitData(str, false, this.f57261a);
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
        return Objects.equals(this.f57263c, drmInitData.f57263c) && Arrays.equals(this.f57261a, drmInitData.f57261a);
    }

    public SchemeData get(int i10) {
        return this.f57261a[i10];
    }

    public int hashCode() {
        if (this.f57262b == 0) {
            String str = this.f57263c;
            this.f57262b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f57261a);
        }
        return this.f57262b;
    }

    public DrmInitData merge(DrmInitData drmInitData) {
        String str;
        String str2 = this.f57263c;
        Assertions.checkState(str2 == null || (str = drmInitData.f57263c) == null || TextUtils.equals(str2, str));
        String str3 = this.f57263c;
        if (str3 == null) {
            str3 = drmInitData.f57263c;
        }
        return new DrmInitData(str3, (SchemeData[]) Util.nullSafeArrayConcatenation(this.f57261a, drmInitData.f57261a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f57263c);
        parcel.writeTypedArray(this.f57261a, 0);
    }

    public DrmInitData(@Nullable String str, List<SchemeData> list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    @Override // java.util.Comparator
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = C.f57222a;
        return uuid.equals(schemeData.f57266b) ? uuid.equals(schemeData2.f57266b) ? 0 : 1 : schemeData.f57266b.compareTo(schemeData2.f57266b);
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this((String) null, schemeDataArr);
    }

    public DrmInitData(@Nullable String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    private DrmInitData(String str, boolean z10, SchemeData... schemeDataArr) {
        this.f57263c = str;
        schemeDataArr = z10 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f57261a = schemeDataArr;
        this.f57264e = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    DrmInitData(Parcel parcel) {
        this.f57263c = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) Util.castNonNull((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f57261a = schemeDataArr;
        this.f57264e = schemeDataArr.length;
    }
}
