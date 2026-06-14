package com.fyber.inneractive.sdk.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes5.dex */
public final class v3 extends w3 {
    public v3(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.w3
    public final boolean a() {
        if (!super.a()) {
            return false;
        }
        try {
            Class<?> cls = this.f18547a.getClass();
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
            x3.a(th);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038 A[PHI: r3
      0x0038: PHI (r3v9 java.lang.reflect.Field) = (r3v5 java.lang.reflect.Field), (r3v12 java.lang.reflect.Field) binds: [B:22:0x004c, B:12:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.fyber.inneractive.sdk.protobuf.w3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b() {
        /*
            r9 = this;
            java.lang.String r0 = "copyMemory"
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.lang.String r2 = "getLong"
            sun.misc.Unsafe r3 = r9.f18547a
            r4 = 0
            if (r3 != 0) goto Ld
            goto La8
        Ld:
            java.lang.Class r3 = r3.getClass()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r5 = "objectFieldOffset"
            java.lang.Class<java.lang.reflect.Field> r6 = java.lang.reflect.Field.class
            java.lang.Class[] r6 = new java.lang.Class[]{r6}     // Catch: java.lang.Throwable -> L3a
            r3.getMethod(r5, r6)     // Catch: java.lang.Throwable -> L3a
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L3a
            java.lang.Class[] r6 = new java.lang.Class[]{r1, r5}     // Catch: java.lang.Throwable -> L3a
            r3.getMethod(r2, r6)     // Catch: java.lang.Throwable -> L3a
            boolean r3 = com.fyber.inneractive.sdk.protobuf.d.a()     // Catch: java.lang.Throwable -> L3a
            java.lang.Class<java.nio.Buffer> r6 = java.nio.Buffer.class
            r7 = 0
            if (r3 == 0) goto L3c
            java.lang.String r3 = "effectiveDirectAddress"
            java.lang.reflect.Field r3 = r6.getDeclaredField(r3)     // Catch: java.lang.Throwable -> L35
            goto L36
        L35:
            r3 = r7
        L36:
            if (r3 == 0) goto L3c
        L38:
            r7 = r3
            goto L4f
        L3a:
            r0 = move-exception
            goto La5
        L3c:
            java.lang.String r3 = "address"
            java.lang.reflect.Field r3 = r6.getDeclaredField(r3)     // Catch: java.lang.Throwable -> L43
            goto L44
        L43:
            r3 = r7
        L44:
            if (r3 == 0) goto L4f
            java.lang.Class r6 = r3.getType()     // Catch: java.lang.Throwable -> L3a
            java.lang.Class r8 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L3a
            if (r6 != r8) goto L4f
            goto L38
        L4f:
            if (r7 != 0) goto L52
            goto La8
        L52:
            sun.misc.Unsafe r3 = r9.f18547a     // Catch: java.lang.Throwable -> La0
            java.lang.Class r3 = r3.getClass()     // Catch: java.lang.Throwable -> La0
            java.lang.String r6 = "getByte"
            java.lang.Class[] r7 = new java.lang.Class[]{r5}     // Catch: java.lang.Throwable -> La0
            r3.getMethod(r6, r7)     // Catch: java.lang.Throwable -> La0
            java.lang.String r6 = "putByte"
            java.lang.Class r7 = java.lang.Byte.TYPE     // Catch: java.lang.Throwable -> La0
            java.lang.Class[] r7 = new java.lang.Class[]{r5, r7}     // Catch: java.lang.Throwable -> La0
            r3.getMethod(r6, r7)     // Catch: java.lang.Throwable -> La0
            java.lang.String r6 = "getInt"
            java.lang.Class[] r7 = new java.lang.Class[]{r5}     // Catch: java.lang.Throwable -> La0
            r3.getMethod(r6, r7)     // Catch: java.lang.Throwable -> La0
            java.lang.String r6 = "putInt"
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> La0
            java.lang.Class[] r7 = new java.lang.Class[]{r5, r7}     // Catch: java.lang.Throwable -> La0
            r3.getMethod(r6, r7)     // Catch: java.lang.Throwable -> La0
            java.lang.Class[] r6 = new java.lang.Class[]{r5}     // Catch: java.lang.Throwable -> La0
            r3.getMethod(r2, r6)     // Catch: java.lang.Throwable -> La0
            java.lang.String r2 = "putLong"
            java.lang.Class[] r6 = new java.lang.Class[]{r5, r5}     // Catch: java.lang.Throwable -> La0
            r3.getMethod(r2, r6)     // Catch: java.lang.Throwable -> La0
            java.lang.Class[] r2 = new java.lang.Class[]{r5, r5, r5}     // Catch: java.lang.Throwable -> La0
            r3.getMethod(r0, r2)     // Catch: java.lang.Throwable -> La0
            java.lang.Class[] r1 = new java.lang.Class[]{r1, r5, r1, r5, r5}     // Catch: java.lang.Throwable -> La0
            r3.getMethod(r0, r1)     // Catch: java.lang.Throwable -> La0
            r0 = 1
            return r0
        La0:
            r0 = move-exception
            com.fyber.inneractive.sdk.protobuf.x3.a(r0)
            return r4
        La5:
            com.fyber.inneractive.sdk.protobuf.x3.a(r0)
        La8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.protobuf.v3.b():boolean");
    }

    @Override // com.fyber.inneractive.sdk.protobuf.w3
    public final double c(Object obj, long j10) {
        return this.f18547a.getDouble(obj, j10);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.w3
    public final float d(Object obj, long j10) {
        return this.f18547a.getFloat(obj, j10);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.w3
    public final void a(Object obj, long j10, byte b10) {
        this.f18547a.putByte(obj, j10, b10);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.w3
    public final boolean a(Object obj, long j10) {
        return this.f18547a.getBoolean(obj, j10);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.w3
    public final void a(Object obj, long j10, boolean z10) {
        this.f18547a.putBoolean(obj, j10, z10);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.w3
    public final void a(Object obj, long j10, float f10) {
        this.f18547a.putFloat(obj, j10, f10);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.w3
    public final void a(Object obj, long j10, double d10) {
        this.f18547a.putDouble(obj, j10, d10);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.w3
    public final byte a(long j10) {
        return this.f18547a.getByte(j10);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.w3
    public final void a(long j10, byte[] bArr, long j11) {
        this.f18547a.copyMemory((Object) null, j10, bArr, x3.f18564f, j11);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.w3
    public final byte b(Object obj, long j10) {
        return this.f18547a.getByte(obj, j10);
    }
}
