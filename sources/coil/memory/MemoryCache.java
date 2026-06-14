package coil.memory;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.FloatRange;
import coil.util.Utils;
import com.google.android.material.color.utilities.Contrast;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import k.b;
import k.c;
import k.d;
import k.e;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface MemoryCache {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f5593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f5594b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f5595c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5596d = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5597e = true;

        public a(@NotNull Context context) {
            this.f5593a = context;
            this.f5594b = Utils.defaultMemoryCacheSizePercent(context);
        }

        @NotNull
        public final MemoryCache build() {
            d aVar;
            e realWeakMemoryCache = this.f5597e ? new RealWeakMemoryCache() : new b();
            if (this.f5596d) {
                double d10 = this.f5594b;
                int iCalculateMemoryCacheSize = d10 > 0.0d ? Utils.calculateMemoryCacheSize(this.f5593a, d10) : this.f5595c;
                aVar = iCalculateMemoryCacheSize > 0 ? new RealStrongMemoryCache(iCalculateMemoryCacheSize, realWeakMemoryCache) : new k.a(realWeakMemoryCache);
            } else {
                aVar = new k.a(realWeakMemoryCache);
            }
            return new c(aVar, realWeakMemoryCache);
        }

        @NotNull
        public final a maxSizeBytes(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("size must be >= 0.");
            }
            this.f5594b = 0.0d;
            this.f5595c = i10;
            return this;
        }

        @NotNull
        public final a maxSizePercent(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) double d10) {
            if (0.0d > d10 || d10 > 1.0d) {
                throw new IllegalArgumentException("size must be in the range [0.0, 1.0].");
            }
            this.f5595c = 0;
            this.f5594b = d10;
            return this;
        }

        @NotNull
        public final a strongReferencesEnabled(boolean z10) {
            this.f5596d = z10;
            return this;
        }

        @NotNull
        public final a weakReferencesEnabled(boolean z10) {
            this.f5597e = z10;
            return this;
        }
    }

    void clear();

    @Nullable
    Value get(@NotNull Key key);

    @NotNull
    Set<Key> getKeys();

    int getMaxSize();

    int getSize();

    boolean remove(@NotNull Key key);

    void set(@NotNull Key key, @NotNull Value value);

    void trimMemory(int i10);

    public static final class Key implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f5590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f5588c = new b(null);

        @Deprecated
        @NotNull
        public static final Parcelable.Creator<Key> CREATOR = new a();

        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            public Key createFromParcel(@NotNull Parcel parcel) {
                String string = parcel.readString();
                Intrinsics.checkNotNull(string);
                int i10 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
                for (int i11 = 0; i11 < i10; i11++) {
                    String string2 = parcel.readString();
                    Intrinsics.checkNotNull(string2);
                    String string3 = parcel.readString();
                    Intrinsics.checkNotNull(string3);
                    linkedHashMap.put(string2, string3);
                }
                return new Key(string, linkedHashMap);
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            public Key[] newArray(int i10) {
                return new Key[i10];
            }
        }

        private static final class b {
            public /* synthetic */ b(l lVar) {
                this();
            }

            private b() {
            }
        }

        public Key(@NotNull String str, @NotNull Map<String, String> map) {
            this.f5589a = str;
            this.f5590b = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Key copy$default(Key key, String str, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = key.f5589a;
            }
            if ((i10 & 2) != 0) {
                map = key.f5590b;
            }
            return key.copy(str, map);
        }

        @NotNull
        public final Key copy(@NotNull String str, @NotNull Map<String, String> map) {
            return new Key(str, map);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Key) {
                Key key = (Key) obj;
                if (Intrinsics.areEqual(this.f5589a, key.f5589a) && Intrinsics.areEqual(this.f5590b, key.f5590b)) {
                    return true;
                }
            }
            return false;
        }

        @NotNull
        public final Map<String, String> getExtras() {
            return this.f5590b;
        }

        @NotNull
        public final String getKey() {
            return this.f5589a;
        }

        public int hashCode() {
            return (this.f5589a.hashCode() * 31) + this.f5590b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Key(key=" + this.f5589a + ", extras=" + this.f5590b + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f5589a);
            parcel.writeInt(this.f5590b.size());
            for (Map.Entry entry : this.f5590b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                parcel.writeString(str);
                parcel.writeString(str2);
            }
        }

        public /* synthetic */ Key(String str, Map map, int i10, l lVar) {
            this(str, (i10 & 2) != 0 ? o0.emptyMap() : map);
        }
    }

    public static final class Value {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f5591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f5592b;

        public Value(@NotNull Bitmap bitmap, @NotNull Map<String, ? extends Object> map) {
            this.f5591a = bitmap;
            this.f5592b = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Value copy$default(Value value, Bitmap bitmap, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bitmap = value.f5591a;
            }
            if ((i10 & 2) != 0) {
                map = value.f5592b;
            }
            return value.copy(bitmap, map);
        }

        @NotNull
        public final Value copy(@NotNull Bitmap bitmap, @NotNull Map<String, ? extends Object> map) {
            return new Value(bitmap, map);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Value) {
                Value value = (Value) obj;
                if (Intrinsics.areEqual(this.f5591a, value.f5591a) && Intrinsics.areEqual(this.f5592b, value.f5592b)) {
                    return true;
                }
            }
            return false;
        }

        @NotNull
        public final Bitmap getBitmap() {
            return this.f5591a;
        }

        @NotNull
        public final Map<String, Object> getExtras() {
            return this.f5592b;
        }

        public int hashCode() {
            return (this.f5591a.hashCode() * 31) + this.f5592b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Value(bitmap=" + this.f5591a + ", extras=" + this.f5592b + ')';
        }

        public /* synthetic */ Value(Bitmap bitmap, Map map, int i10, l lVar) {
            this(bitmap, (i10 & 2) != 0 ? o0.emptyMap() : map);
        }
    }
}
