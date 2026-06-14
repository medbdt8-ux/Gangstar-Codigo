package io.odeeo.internal.h;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import io.odeeo.internal.s0.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements Comparator<b>, Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b[] f72271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f72272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f72273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f72274d;

    public class a implements Parcelable.Creator<e> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f72275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f72276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f72277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f72278d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final byte[] f72279e;

        public class a implements Parcelable.Creator<b> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(UUID uuid, String str, @Nullable byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public boolean canReplace(b bVar) {
            return hasData() && !bVar.hasData() && matches(bVar.f72276b);
        }

        public b copyWithData(@Nullable byte[] bArr) {
            return new b(this.f72276b, this.f72277c, this.f72278d, bArr);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            return g0.areEqual(this.f72277c, bVar.f72277c) && g0.areEqual(this.f72278d, bVar.f72278d) && g0.areEqual(this.f72276b, bVar.f72276b) && Arrays.equals(this.f72279e, bVar.f72279e);
        }

        public boolean hasData() {
            return this.f72279e != null;
        }

        public int hashCode() {
            if (this.f72275a == 0) {
                int iHashCode = this.f72276b.hashCode() * 31;
                String str = this.f72277c;
                this.f72275a = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f72278d.hashCode()) * 31) + Arrays.hashCode(this.f72279e);
            }
            return this.f72275a;
        }

        public boolean matches(UUID uuid) {
            return io.odeeo.internal.d.h.f70986a.equals(this.f72276b) || uuid.equals(this.f72276b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f72276b.getMostSignificantBits());
            parcel.writeLong(this.f72276b.getLeastSignificantBits());
            parcel.writeString(this.f72277c);
            parcel.writeString(this.f72278d);
            parcel.writeByteArray(this.f72279e);
        }

        public b(UUID uuid, @Nullable String str, String str2, @Nullable byte[] bArr) {
            this.f72276b = (UUID) io.odeeo.internal.s0.a.checkNotNull(uuid);
            this.f72277c = str;
            this.f72278d = (String) io.odeeo.internal.s0.a.checkNotNull(str2);
            this.f72279e = bArr;
        }

        public b(Parcel parcel) {
            this.f72276b = new UUID(parcel.readLong(), parcel.readLong());
            this.f72277c = parcel.readString();
            this.f72278d = (String) g0.castNonNull(parcel.readString());
            this.f72279e = parcel.createByteArray();
        }
    }

    public e(List<b> list) {
        this(null, false, (b[]) list.toArray(new b[0]));
    }

    public static boolean a(ArrayList<b> arrayList, int i10, UUID uuid) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (arrayList.get(i11).f72276b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static e createSessionCreationData(@Nullable e eVar, @Nullable e eVar2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (eVar != null) {
            str = eVar.f72273c;
            for (b bVar : eVar.f72271a) {
                if (bVar.hasData()) {
                    arrayList.add(bVar);
                }
            }
        } else {
            str = null;
        }
        if (eVar2 != null) {
            if (str == null) {
                str = eVar2.f72273c;
            }
            int size = arrayList.size();
            for (b bVar2 : eVar2.f72271a) {
                if (bVar2.hasData() && !a(arrayList, size, bVar2.f72276b)) {
                    arrayList.add(bVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new e(str, arrayList);
    }

    public e copyWithSchemeType(@Nullable String str) {
        return g0.areEqual(this.f72273c, str) ? this : new e(str, false, this.f72271a);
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
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return g0.areEqual(this.f72273c, eVar.f72273c) && Arrays.equals(this.f72271a, eVar.f72271a);
    }

    public b get(int i10) {
        return this.f72271a[i10];
    }

    public int hashCode() {
        if (this.f72272b == 0) {
            String str = this.f72273c;
            this.f72272b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f72271a);
        }
        return this.f72272b;
    }

    public e merge(e eVar) {
        String str;
        String str2 = this.f72273c;
        io.odeeo.internal.s0.a.checkState(str2 == null || (str = eVar.f72273c) == null || TextUtils.equals(str2, str));
        String str3 = this.f72273c;
        if (str3 == null) {
            str3 = eVar.f72273c;
        }
        return new e(str3, (b[]) g0.nullSafeArrayConcatenation(this.f72271a, eVar.f72271a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72273c);
        parcel.writeTypedArray(this.f72271a, 0);
    }

    public e(@Nullable String str, List<b> list) {
        this(str, false, (b[]) list.toArray(new b[0]));
    }

    @Override // java.util.Comparator
    public int compare(b bVar, b bVar2) {
        UUID uuid = io.odeeo.internal.d.h.f70986a;
        return uuid.equals(bVar.f72276b) ? uuid.equals(bVar2.f72276b) ? 0 : 1 : bVar.f72276b.compareTo(bVar2.f72276b);
    }

    public e(b... bVarArr) {
        this((String) null, bVarArr);
    }

    public e(@Nullable String str, b... bVarArr) {
        this(str, true, bVarArr);
    }

    public e(@Nullable String str, boolean z10, b... bVarArr) {
        this.f72273c = str;
        bVarArr = z10 ? (b[]) bVarArr.clone() : bVarArr;
        this.f72271a = bVarArr;
        this.f72274d = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    public e(Parcel parcel) {
        this.f72273c = parcel.readString();
        b[] bVarArr = (b[]) g0.castNonNull((b[]) parcel.createTypedArray(b.CREATOR));
        this.f72271a = bVarArr;
        this.f72274d = bVarArr.length;
    }
}
