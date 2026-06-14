package t;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.Util;
import com.ironsource.C3411b4;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class m implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f82573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f82574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f82575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f82576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f82577h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f82578a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f82579b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f82580c = new HashMap();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f82581a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f82581a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82581a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f82581a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f82581a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f82582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f82583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f82584c;

        public b(c cVar) {
            this.f82582a = cVar;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f82583b == bVar.f82583b && Util.bothNullOrEqual(this.f82584c, bVar.f82584c);
        }

        public int hashCode() {
            int i10 = this.f82583b * 31;
            Bitmap.Config config = this.f82584c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public void init(int i10, Bitmap.Config config) {
            this.f82583b = i10;
            this.f82584c = config;
        }

        @Override // t.l
        public void offer() {
            this.f82582a.offer(this);
        }

        public String toString() {
            return m.c(this.f82583b, this.f82584c);
        }
    }

    static class c extends t.c {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b get(int i10, Bitmap.Config config) {
            b bVar = (b) b();
            bVar.init(i10, config);
            return bVar;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f82573d = configArr;
        f82574e = configArr;
        f82575f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f82576g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f82577h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void a(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapE = e(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapE.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapE.remove(num);
                return;
            } else {
                navigableMapE.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + logBitmap(bitmap) + ", this: " + this);
    }

    private b b(int i10, Bitmap.Config config) {
        b bVar = this.f82578a.get(i10, config);
        for (Bitmap.Config config2 : d(config)) {
            Integer num = (Integer) e(config2).ceilingKey(Integer.valueOf(i10));
            if (num != null && num.intValue() <= i10 * 8) {
                if (num.intValue() == i10) {
                    if (config2 == null) {
                        if (config == null) {
                            return bVar;
                        }
                    } else if (config2.equals(config)) {
                        return bVar;
                    }
                }
                this.f82578a.offer(bVar);
                return this.f82578a.get(num.intValue(), config2);
            }
        }
        return bVar;
    }

    static String c(int i10, Bitmap.Config config) {
        return C3411b4.j.f36700d + i10 + "](" + config + ")";
    }

    private static Bitmap.Config[] d(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f82574e;
        }
        int i10 = a.f82581a[config.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? new Bitmap.Config[]{config} : f82577h : f82576g : f82575f : f82573d;
    }

    private NavigableMap e(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.f82580c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f82580c.put(config, treeMap);
        return treeMap;
    }

    @Override // t.k
    @Nullable
    public Bitmap get(int i10, int i11, Bitmap.Config config) {
        b bVarB = b(Util.getBitmapByteSize(i10, i11, config), config);
        Bitmap bitmap = (Bitmap) this.f82579b.get(bVarB);
        if (bitmap != null) {
            a(Integer.valueOf(bVarB.f82583b), bitmap);
            bitmap.reconfigure(i10, i11, config);
        }
        return bitmap;
    }

    @Override // t.k
    public int getSize(Bitmap bitmap) {
        return Util.getBitmapByteSize(bitmap);
    }

    @Override // t.k
    public String logBitmap(Bitmap bitmap) {
        return c(Util.getBitmapByteSize(bitmap), bitmap.getConfig());
    }

    @Override // t.k
    public void put(Bitmap bitmap) {
        b bVar = this.f82578a.get(Util.getBitmapByteSize(bitmap), bitmap.getConfig());
        this.f82579b.put(bVar, bitmap);
        NavigableMap navigableMapE = e(bitmap.getConfig());
        Integer num = (Integer) navigableMapE.get(Integer.valueOf(bVar.f82583b));
        navigableMapE.put(Integer.valueOf(bVar.f82583b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // t.k
    @Nullable
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f82579b.removeLast();
        if (bitmap != null) {
            a(Integer.valueOf(Util.getBitmapByteSize(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f82579b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry entry : this.f82580c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f82580c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }

    @Override // t.k
    public String logBitmap(int i10, int i11, Bitmap.Config config) {
        return c(Util.getBitmapByteSize(i10, i11, config), config);
    }
}
