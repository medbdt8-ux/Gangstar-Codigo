package com.explorestack.protobuf;

import com.facebook.appevents.integrity.IntegrityManager;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
abstract class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f14806a = J();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f14807b = com.explorestack.protobuf.d.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f14808c = r(Long.TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f14809d = r(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f14810e = G();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f14811f = b0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f14812g = a0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final long f14813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f14814i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f14815j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f14816k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f14817l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f14818m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f14819n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f14820o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f14821p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f14822q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f14823r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f14824s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f14825t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f14826u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f14827v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f14828w;

    static class a implements PrivilegedExceptionAction {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        public Unsafe run() throws Exception {
            for (java.lang.reflect.Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.explorestack.protobuf.y1.e
        public void copyMemory(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public boolean getBoolean(Object obj, long j10) {
            return y1.f14828w ? y1.v(obj, j10) : y1.w(obj, j10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public byte getByte(Object obj, long j10) {
            return y1.f14828w ? y1.z(obj, j10) : y1.A(obj, j10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public double getDouble(Object obj, long j10) {
            return Double.longBitsToDouble(getLong(obj, j10));
        }

        @Override // com.explorestack.protobuf.y1.e
        public float getFloat(Object obj, long j10) {
            return Float.intBitsToFloat(getInt(obj, j10));
        }

        @Override // com.explorestack.protobuf.y1.e
        public int getInt(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public long getLong(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public Object getStaticObject(java.lang.reflect.Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putBoolean(Object obj, long j10, boolean z10) {
            if (y1.f14828w) {
                y1.P(obj, j10, z10);
            } else {
                y1.Q(obj, j10, z10);
            }
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putByte(Object obj, long j10, byte b10) {
            if (y1.f14828w) {
                y1.T(obj, j10, b10);
            } else {
                y1.U(obj, j10, b10);
            }
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putDouble(Object obj, long j10, double d10) {
            putLong(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putFloat(Object obj, long j10, float f10) {
            putInt(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putInt(long j10, int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putLong(long j10, long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // com.explorestack.protobuf.y1.e
        public void copyMemory(byte[] bArr, long j10, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public byte getByte(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putByte(long j10, byte b10) {
            throw new UnsupportedOperationException();
        }
    }

    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.explorestack.protobuf.y1.e
        public void copyMemory(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public boolean getBoolean(Object obj, long j10) {
            return y1.f14828w ? y1.v(obj, j10) : y1.w(obj, j10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public byte getByte(Object obj, long j10) {
            return y1.f14828w ? y1.z(obj, j10) : y1.A(obj, j10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public double getDouble(Object obj, long j10) {
            return Double.longBitsToDouble(getLong(obj, j10));
        }

        @Override // com.explorestack.protobuf.y1.e
        public float getFloat(Object obj, long j10) {
            return Float.intBitsToFloat(getInt(obj, j10));
        }

        @Override // com.explorestack.protobuf.y1.e
        public int getInt(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public long getLong(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public Object getStaticObject(java.lang.reflect.Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putBoolean(Object obj, long j10, boolean z10) {
            if (y1.f14828w) {
                y1.P(obj, j10, z10);
            } else {
                y1.Q(obj, j10, z10);
            }
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putByte(Object obj, long j10, byte b10) {
            if (y1.f14828w) {
                y1.T(obj, j10, b10);
            } else {
                y1.U(obj, j10, b10);
            }
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putDouble(Object obj, long j10, double d10) {
            putLong(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putFloat(Object obj, long j10, float f10) {
            putInt(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putInt(long j10, int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putLong(long j10, long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // com.explorestack.protobuf.y1.e
        public void copyMemory(byte[] bArr, long j10, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public byte getByte(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putByte(long j10, byte b10) {
            throw new UnsupportedOperationException();
        }
    }

    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.explorestack.protobuf.y1.e
        public void copyMemory(long j10, byte[] bArr, long j11, long j12) {
            this.f14829a.copyMemory((Object) null, j10, bArr, y1.f14813h + j11, j12);
        }

        @Override // com.explorestack.protobuf.y1.e
        public boolean getBoolean(Object obj, long j10) {
            return this.f14829a.getBoolean(obj, j10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public byte getByte(Object obj, long j10) {
            return this.f14829a.getByte(obj, j10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public double getDouble(Object obj, long j10) {
            return this.f14829a.getDouble(obj, j10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public float getFloat(Object obj, long j10) {
            return this.f14829a.getFloat(obj, j10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public int getInt(long j10) {
            return this.f14829a.getInt(j10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public long getLong(long j10) {
            return this.f14829a.getLong(j10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public Object getStaticObject(java.lang.reflect.Field field) {
            return getObject(this.f14829a.staticFieldBase(field), this.f14829a.staticFieldOffset(field));
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putBoolean(Object obj, long j10, boolean z10) {
            this.f14829a.putBoolean(obj, j10, z10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putByte(Object obj, long j10, byte b10) {
            this.f14829a.putByte(obj, j10, b10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putDouble(Object obj, long j10, double d10) {
            this.f14829a.putDouble(obj, j10, d10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putFloat(Object obj, long j10, float f10) {
            this.f14829a.putFloat(obj, j10, f10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putInt(long j10, int i10) {
            this.f14829a.putInt(j10, i10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putLong(long j10, long j11) {
            this.f14829a.putLong(j10, j11);
        }

        @Override // com.explorestack.protobuf.y1.e
        public boolean supportsUnsafeArrayOperations() {
            if (!super.supportsUnsafeArrayOperations()) {
                return false;
            }
            try {
                Class<?> cls = this.f14829a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                y1.M(th);
                return false;
            }
        }

        @Override // com.explorestack.protobuf.y1.e
        public boolean supportsUnsafeByteBufferOperations() {
            if (!super.supportsUnsafeByteBufferOperations()) {
                return false;
            }
            try {
                Class<?> cls = this.f14829a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                y1.M(th);
                return false;
            }
        }

        @Override // com.explorestack.protobuf.y1.e
        public void copyMemory(byte[] bArr, long j10, long j11, long j12) {
            this.f14829a.copyMemory(bArr, y1.f14813h + j10, (Object) null, j11, j12);
        }

        @Override // com.explorestack.protobuf.y1.e
        public byte getByte(long j10) {
            return this.f14829a.getByte(j10);
        }

        @Override // com.explorestack.protobuf.y1.e
        public void putByte(long j10, byte b10) {
            this.f14829a.putByte(j10, b10);
        }
    }

    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f14829a;

        e(Unsafe unsafe) {
            this.f14829a = unsafe;
        }

        public final int arrayBaseOffset(Class<?> cls) {
            return this.f14829a.arrayBaseOffset(cls);
        }

        public final int arrayIndexScale(Class<?> cls) {
            return this.f14829a.arrayIndexScale(cls);
        }

        public abstract void copyMemory(long j10, byte[] bArr, long j11, long j12);

        public abstract void copyMemory(byte[] bArr, long j10, long j11, long j12);

        public abstract boolean getBoolean(Object obj, long j10);

        public abstract byte getByte(long j10);

        public abstract byte getByte(Object obj, long j10);

        public abstract double getDouble(Object obj, long j10);

        public abstract float getFloat(Object obj, long j10);

        public abstract int getInt(long j10);

        public final int getInt(Object obj, long j10) {
            return this.f14829a.getInt(obj, j10);
        }

        public abstract long getLong(long j10);

        public final long getLong(Object obj, long j10) {
            return this.f14829a.getLong(obj, j10);
        }

        public final Object getObject(Object obj, long j10) {
            return this.f14829a.getObject(obj, j10);
        }

        public abstract Object getStaticObject(java.lang.reflect.Field field);

        public final long objectFieldOffset(java.lang.reflect.Field field) {
            return this.f14829a.objectFieldOffset(field);
        }

        public abstract void putBoolean(Object obj, long j10, boolean z10);

        public abstract void putByte(long j10, byte b10);

        public abstract void putByte(Object obj, long j10, byte b10);

        public abstract void putDouble(Object obj, long j10, double d10);

        public abstract void putFloat(Object obj, long j10, float f10);

        public abstract void putInt(long j10, int i10);

        public final void putInt(Object obj, long j10, int i10) {
            this.f14829a.putInt(obj, j10, i10);
        }

        public abstract void putLong(long j10, long j11);

        public final void putLong(Object obj, long j10, long j11) {
            this.f14829a.putLong(obj, j10, j11);
        }

        public final void putObject(Object obj, long j10, Object obj2) {
            this.f14829a.putObject(obj, j10, obj2);
        }

        public boolean supportsUnsafeArrayOperations() {
            Unsafe unsafe = this.f14829a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                y1.M(th);
                return false;
            }
        }

        public boolean supportsUnsafeByteBufferOperations() {
            Unsafe unsafe = this.f14829a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return y1.o() != null;
            } catch (Throwable th) {
                y1.M(th);
                return false;
            }
        }
    }

    static {
        long jM = m(byte[].class);
        f14813h = jM;
        f14814i = m(boolean[].class);
        f14815j = n(boolean[].class);
        f14816k = m(int[].class);
        f14817l = n(int[].class);
        f14818m = m(long[].class);
        f14819n = n(long[].class);
        f14820o = m(float[].class);
        f14821p = n(float[].class);
        f14822q = m(double[].class);
        f14823r = n(double[].class);
        f14824s = m(Object[].class);
        f14825t = n(Object[].class);
        f14826u = t(o());
        f14827v = (int) (jM & 7);
        f14828w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte A(Object obj, long j10) {
        return (byte) ((D(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    static double B(Object obj, long j10) {
        return f14810e.getDouble(obj, j10);
    }

    static float C(Object obj, long j10) {
        return f14810e.getFloat(obj, j10);
    }

    static int D(Object obj, long j10) {
        return f14810e.getInt(obj, j10);
    }

    static long E(long j10) {
        return f14810e.getLong(j10);
    }

    static long F(Object obj, long j10) {
        return f14810e.getLong(obj, j10);
    }

    private static e G() {
        Unsafe unsafe = f14806a;
        if (unsafe == null) {
            return null;
        }
        if (!com.explorestack.protobuf.d.c()) {
            return new d(unsafe);
        }
        if (f14808c) {
            return new c(unsafe);
        }
        if (f14809d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object H(Object obj, long j10) {
        return f14810e.getObject(obj, j10);
    }

    static Object I(java.lang.reflect.Field field) {
        return f14810e.getStaticObject(field);
    }

    static Unsafe J() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean K() {
        return f14812g;
    }

    static boolean L() {
        return f14811f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void M(Throwable th) {
        Logger.getLogger(y1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static long N(java.lang.reflect.Field field) {
        return f14810e.objectFieldOffset(field);
    }

    static void O(Object obj, long j10, boolean z10) {
        f14810e.putBoolean(obj, j10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void P(Object obj, long j10, boolean z10) {
        T(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Q(Object obj, long j10, boolean z10) {
        U(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    static void R(long j10, byte b10) {
        f14810e.putByte(j10, b10);
    }

    static void S(byte[] bArr, long j10, byte b10) {
        f14810e.putByte(bArr, f14813h + j10, b10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void T(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iD = D(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        X(obj, j11, ((255 & b10) << i10) | (iD & (~(255 << i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void U(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        X(obj, j11, ((255 & b10) << i10) | (D(obj, j11) & (~(255 << i10))));
    }

    static void V(Object obj, long j10, double d10) {
        f14810e.putDouble(obj, j10, d10);
    }

    static void W(Object obj, long j10, float f10) {
        f14810e.putFloat(obj, j10, f10);
    }

    static void X(Object obj, long j10, int i10) {
        f14810e.putInt(obj, j10, i10);
    }

    static void Y(Object obj, long j10, long j11) {
        f14810e.putLong(obj, j10, j11);
    }

    static void Z(Object obj, long j10, Object obj2) {
        f14810e.putObject(obj, j10, obj2);
    }

    private static boolean a0() {
        e eVar = f14810e;
        if (eVar == null) {
            return false;
        }
        return eVar.supportsUnsafeArrayOperations();
    }

    private static boolean b0() {
        e eVar = f14810e;
        if (eVar == null) {
            return false;
        }
        return eVar.supportsUnsafeByteBufferOperations();
    }

    static long k(ByteBuffer byteBuffer) {
        return f14810e.getLong(byteBuffer, f14826u);
    }

    static Object l(Class cls) {
        try {
            return f14806a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    private static int m(Class cls) {
        if (f14812g) {
            return f14810e.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int n(Class cls) {
        if (f14812g) {
            return f14810e.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Field o() {
        java.lang.reflect.Field fieldS;
        if (com.explorestack.protobuf.d.c() && (fieldS = s(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldS;
        }
        java.lang.reflect.Field fieldS2 = s(Buffer.class, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        if (fieldS2 == null || fieldS2.getType() != Long.TYPE) {
            return null;
        }
        return fieldS2;
    }

    static void p(long j10, byte[] bArr, long j11, long j12) {
        f14810e.copyMemory(j10, bArr, j11, j12);
    }

    static void q(byte[] bArr, long j10, long j11, long j12) {
        f14810e.copyMemory(bArr, j10, j11, j12);
    }

    static boolean r(Class cls) {
        if (!com.explorestack.protobuf.d.c()) {
            return false;
        }
        try {
            Class cls2 = f14807b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static java.lang.reflect.Field s(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long t(java.lang.reflect.Field field) {
        e eVar;
        if (field == null || (eVar = f14810e) == null) {
            return -1L;
        }
        return eVar.objectFieldOffset(field);
    }

    static boolean u(Object obj, long j10) {
        return f14810e.getBoolean(obj, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean v(Object obj, long j10) {
        return z(obj, j10) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean w(Object obj, long j10) {
        return A(obj, j10) != 0;
    }

    static byte x(long j10) {
        return f14810e.getByte(j10);
    }

    static byte y(byte[] bArr, long j10) {
        return f14810e.getByte(bArr, f14813h + j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte z(Object obj, long j10) {
        return (byte) ((D(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }
}
