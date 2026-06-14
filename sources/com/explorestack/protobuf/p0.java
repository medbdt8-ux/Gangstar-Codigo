package com.explorestack.protobuf;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.MapEntryLite;
import com.explorestack.protobuf.WireFormat;
import com.explorestack.protobuf.Writer;
import com.explorestack.protobuf.g;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class p0 implements h1 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f14762r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f14763s = y1.J();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f14764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f14765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f14767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MessageLite f14768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f14769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f14770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f14771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f14772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f14773j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f14774k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f14775l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final u0 f14776m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final e0 f14777n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final u1 f14778o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final r f14779p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h0 f14780q;

    private p0(int[] iArr, Object[] objArr, int i10, int i11, MessageLite messageLite, boolean z10, boolean z11, int[] iArr2, int i12, int i13, u0 u0Var, e0 e0Var, u1 u1Var, r rVar, h0 h0Var) {
        this.f14764a = iArr;
        this.f14765b = objArr;
        this.f14766c = i10;
        this.f14767d = i11;
        this.f14770g = messageLite instanceof GeneratedMessageLite;
        this.f14771h = z10;
        this.f14769f = rVar != null && rVar.d(messageLite);
        this.f14772i = z11;
        this.f14773j = iArr2;
        this.f14774k = i12;
        this.f14775l = i13;
        this.f14776m = u0Var;
        this.f14777n = e0Var;
        this.f14778o = u1Var;
        this.f14779p = rVar;
        this.f14768e = messageLite;
        this.f14780q = h0Var;
    }

    private static long A(Object obj, long j10) {
        return y1.F(obj, j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
    
        r0 = r16.f14774k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
    
        if (r0 >= r16.f14775l) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0081, code lost:
    
        r13 = f(r19, r16.f14773j[r0], r13, r17);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008c, code lost:
    
        if (r13 == null) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008e, code lost:
    
        r17.o(r19, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        return;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void B(com.explorestack.protobuf.u1 r17, com.explorestack.protobuf.r r18, java.lang.Object r19, com.explorestack.protobuf.e1 r20, com.explorestack.protobuf.ExtensionRegistryLite r21) {
        /*
            Method dump skipped, instruction units count: 1720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.p0.B(com.explorestack.protobuf.u1, com.explorestack.protobuf.r, java.lang.Object, com.explorestack.protobuf.e1, com.explorestack.protobuf.ExtensionRegistryLite):void");
    }

    private final void C(Object obj, int i10, Object obj2, ExtensionRegistryLite extensionRegistryLite, e1 e1Var) throws IOException {
        long J = J(g0(i10));
        Object objH = y1.H(obj, J);
        if (objH == null) {
            objH = this.f14780q.newMapField(obj2);
            y1.Z(obj, J, objH);
        } else if (this.f14780q.isImmutable(objH)) {
            Object objNewMapField = this.f14780q.newMapField(obj2);
            this.f14780q.mergeFrom(objNewMapField, objH);
            y1.Z(obj, J, objNewMapField);
            objH = objNewMapField;
        }
        e1Var.readMap(this.f14780q.forMutableMapData(objH), this.f14780q.forMapMetadata(obj2), extensionRegistryLite);
    }

    private void D(Object obj, Object obj2, int i10) {
        long J = J(g0(i10));
        if (r(obj2, i10)) {
            Object objH = y1.H(obj, J);
            Object objH2 = y1.H(obj2, J);
            if (objH != null && objH2 != null) {
                y1.Z(obj, J, Internal.d(objH, objH2));
                b0(obj, i10);
            } else if (objH2 != null) {
                y1.Z(obj, J, objH2);
                b0(obj, i10);
            }
        }
    }

    private void E(Object obj, Object obj2, int i10) {
        int iG0 = g0(i10);
        int I = I(i10);
        long J = J(iG0);
        if (x(obj2, I, i10)) {
            Object objH = x(obj, I, i10) ? y1.H(obj, J) : null;
            Object objH2 = y1.H(obj2, J);
            if (objH != null && objH2 != null) {
                y1.Z(obj, J, Internal.d(objH, objH2));
                c0(obj, I, i10);
            } else if (objH2 != null) {
                y1.Z(obj, J, objH2);
                c0(obj, I, i10);
            }
        }
    }

    private void F(Object obj, Object obj2, int i10) {
        int iG0 = g0(i10);
        long J = J(iG0);
        int I = I(i10);
        switch (f0(iG0)) {
            case 0:
                if (r(obj2, i10)) {
                    y1.V(obj, J, y1.B(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 1:
                if (r(obj2, i10)) {
                    y1.W(obj, J, y1.C(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 2:
                if (r(obj2, i10)) {
                    y1.Y(obj, J, y1.F(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 3:
                if (r(obj2, i10)) {
                    y1.Y(obj, J, y1.F(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 4:
                if (r(obj2, i10)) {
                    y1.X(obj, J, y1.D(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 5:
                if (r(obj2, i10)) {
                    y1.Y(obj, J, y1.F(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 6:
                if (r(obj2, i10)) {
                    y1.X(obj, J, y1.D(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 7:
                if (r(obj2, i10)) {
                    y1.O(obj, J, y1.u(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 8:
                if (r(obj2, i10)) {
                    y1.Z(obj, J, y1.H(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 9:
                D(obj, obj2, i10);
                break;
            case 10:
                if (r(obj2, i10)) {
                    y1.Z(obj, J, y1.H(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 11:
                if (r(obj2, i10)) {
                    y1.X(obj, J, y1.D(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 12:
                if (r(obj2, i10)) {
                    y1.X(obj, J, y1.D(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 13:
                if (r(obj2, i10)) {
                    y1.X(obj, J, y1.D(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 14:
                if (r(obj2, i10)) {
                    y1.Y(obj, J, y1.F(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 15:
                if (r(obj2, i10)) {
                    y1.X(obj, J, y1.D(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 16:
                if (r(obj2, i10)) {
                    y1.Y(obj, J, y1.F(obj2, J));
                    b0(obj, i10);
                }
                break;
            case 17:
                D(obj, obj2, i10);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f14777n.d(obj, obj2, J);
                break;
            case 50:
                SchemaUtil.G(this.f14780q, obj, obj2, J);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (x(obj2, I, i10)) {
                    y1.Z(obj, J, y1.H(obj2, J));
                    c0(obj, I, i10);
                }
                break;
            case 60:
                E(obj, obj2, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (x(obj2, I, i10)) {
                    y1.Z(obj, J, y1.H(obj2, J));
                    c0(obj, I, i10);
                }
                break;
            case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                E(obj, obj2, i10);
                break;
        }
    }

    static p0 G(Class cls, l0 l0Var, u0 u0Var, e0 e0Var, u1 u1Var, r rVar, h0 h0Var) {
        return H((StructuralMessageInfo) l0Var, u0Var, e0Var, u1Var, rVar, h0Var);
    }

    static p0 H(StructuralMessageInfo structuralMessageInfo, u0 u0Var, e0 e0Var, u1 u1Var, r rVar, h0 h0Var) {
        int fieldNumber;
        int fieldNumber2;
        int i10;
        boolean z10 = structuralMessageInfo.getSyntax() == ProtoSyntax.PROTO3;
        FieldInfo[] fields = structuralMessageInfo.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i11 = 0;
        int i12 = 0;
        for (FieldInfo fieldInfo : fields) {
            if (fieldInfo.getType() == FieldType.Z) {
                i11++;
            } else if (fieldInfo.getType().id() >= 18 && fieldInfo.getType().id() <= 49) {
                i12++;
            }
        }
        int[] iArr2 = i11 > 0 ? new int[i11] : null;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int[] checkInitialized = structuralMessageInfo.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = f14762r;
        }
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i13 < fields.length) {
            FieldInfo fieldInfo2 = fields[i13];
            int fieldNumber3 = fieldInfo2.getFieldNumber();
            e0(fieldInfo2, iArr, i14, objArr);
            if (i15 < checkInitialized.length && checkInitialized[i15] == fieldNumber3) {
                checkInitialized[i15] = i14;
                i15++;
            }
            if (fieldInfo2.getType() == FieldType.Z) {
                iArr2[i16] = i14;
                i16++;
            } else {
                if (fieldInfo2.getType().id() >= 18 && fieldInfo2.getType().id() <= 49) {
                    i10 = i14;
                    iArr3[i17] = (int) y1.N(fieldInfo2.getField());
                    i17++;
                }
                i13++;
                i14 = i10 + 3;
            }
            i10 = i14;
            i13++;
            i14 = i10 + 3;
        }
        if (iArr2 == null) {
            iArr2 = f14762r;
        }
        if (iArr3 == null) {
            iArr3 = f14762r;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr2.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr2, 0, iArr4, checkInitialized.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr2.length, iArr3.length);
        return new p0(iArr, objArr, fieldNumber, fieldNumber2, structuralMessageInfo.getDefaultInstance(), z10, true, iArr4, checkInitialized.length, checkInitialized.length + iArr2.length, u0Var, e0Var, u1Var, rVar, h0Var);
    }

    private int I(int i10) {
        return this.f14764a[i10];
    }

    private static long J(int i10) {
        return i10 & 1048575;
    }

    private static boolean K(Object obj, long j10) {
        return ((Boolean) y1.H(obj, j10)).booleanValue();
    }

    private static double L(Object obj, long j10) {
        return ((Double) y1.H(obj, j10)).doubleValue();
    }

    private static float M(Object obj, long j10) {
        return ((Float) y1.H(obj, j10)).floatValue();
    }

    private static int N(Object obj, long j10) {
        return ((Integer) y1.H(obj, j10)).intValue();
    }

    private static long O(Object obj, long j10) {
        return ((Long) y1.H(obj, j10)).longValue();
    }

    private int P(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, g.a aVar) {
        Unsafe unsafe = f14763s;
        Object objJ = j(i12);
        Object object = unsafe.getObject(obj, j10);
        if (this.f14780q.isImmutable(object)) {
            Object objNewMapField = this.f14780q.newMapField(objJ);
            this.f14780q.mergeFrom(objNewMapField, object);
            unsafe.putObject(obj, j10, objNewMapField);
            object = objNewMapField;
        }
        return c(bArr, i10, i11, this.f14780q.forMapMetadata(objJ), this.f14780q.forMutableMapData(object), aVar);
    }

    private int Q(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, g.a aVar) throws IOException {
        Unsafe unsafe = f14763s;
        long j11 = this.f14764a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Double.valueOf(g.d(bArr, i10)));
                int i18 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Float.valueOf(g.j(bArr, i10)));
                int i19 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                g.J(bArr, i10, aVar);
                throw null;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                g.G(bArr, i10, aVar);
                throw null;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Long.valueOf(g.h(bArr, i10)));
                int i20 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(g.f(bArr, i10)));
                int i21 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                g.J(bArr, i10, aVar);
                throw null;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                g.G(bArr, i10, aVar);
                throw null;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                g.n(k(i17), bArr, i10, i11, aVar);
                (unsafe.getInt(obj, j11) == i13 ? unsafe.getObject(obj, j10) : null).getClass();
                throw null;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                g.b(bArr, i10, aVar);
                throw null;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                g.G(bArr, i10, aVar);
                throw null;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                g.G(bArr, i10, aVar);
                throw null;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                g.J(bArr, i10, aVar);
                throw null;
            case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                if (i14 != 3) {
                    return i10;
                }
                g.l(k(i17), bArr, i10, i11, (i12 & (-8)) | 4, aVar);
                (unsafe.getInt(obj, j11) == i13 ? unsafe.getObject(obj, j10) : null).getClass();
                throw null;
            default:
                return i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f5, code lost:
    
        if (r6 != r4) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01f7, code lost:
    
        r15 = r32;
        r14 = r33;
        r12 = r34;
        r13 = r36;
        r11 = r37;
        r8 = r18;
        r0 = r20;
        r1 = r21;
        r5 = r28;
        r7 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x020f, code lost:
    
        r2 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0240, code lost:
    
        if (r6 != r15) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x025e, code lost:
    
        if (r6 != r15) goto L106;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int S(java.lang.Object r33, byte[] r34, int r35, int r36, com.explorestack.protobuf.g.a r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.p0.S(java.lang.Object, byte[], int, int, com.explorestack.protobuf.g$a):int");
    }

    private int T(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, g.a aVar) {
        int iH;
        Unsafe unsafe = f14763s;
        Internal.j jVarMutableCopyWithCapacity = (Internal.j) unsafe.getObject(obj, j11);
        if (!jVarMutableCopyWithCapacity.isModifiable()) {
            int size = jVarMutableCopyWithCapacity.size();
            jVarMutableCopyWithCapacity = jVarMutableCopyWithCapacity.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j11, jVarMutableCopyWithCapacity);
        }
        switch (i16) {
            case 18:
            case 35:
                return i14 == 2 ? g.q(bArr, i10, jVarMutableCopyWithCapacity, aVar) : i14 == 1 ? g.e(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 19:
            case 36:
                return i14 == 2 ? g.t(bArr, i10, jVarMutableCopyWithCapacity, aVar) : i14 == 5 ? g.k(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 20:
            case 21:
            case 37:
            case 38:
                return i14 == 2 ? g.x(bArr, i10, jVarMutableCopyWithCapacity, aVar) : i14 == 0 ? g.K(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 22:
            case 29:
            case 39:
            case 43:
                return i14 == 2 ? g.w(bArr, i10, jVarMutableCopyWithCapacity, aVar) : i14 == 0 ? g.H(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 23:
            case 32:
            case 40:
            case 46:
                return i14 == 2 ? g.s(bArr, i10, jVarMutableCopyWithCapacity, aVar) : i14 == 1 ? g.i(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 24:
            case 31:
            case 41:
            case 45:
                return i14 == 2 ? g.r(bArr, i10, jVarMutableCopyWithCapacity, aVar) : i14 == 5 ? g.g(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 25:
            case 42:
                return i14 == 2 ? g.p(bArr, i10, jVarMutableCopyWithCapacity, aVar) : i14 == 0 ? g.a(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 26:
                return i14 == 2 ? (j10 & 536870912) == 0 ? g.B(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : g.C(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 27:
                return i14 == 2 ? g.o(k(i15), i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 28:
                return i14 == 2 ? g.c(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 30:
            case 44:
                if (i14 == 2) {
                    iH = g.w(bArr, i10, jVarMutableCopyWithCapacity, aVar);
                } else {
                    if (i14 != 0) {
                        return i10;
                    }
                    iH = g.H(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar);
                }
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.f14204a;
                if (unknownFieldSetLite == UnknownFieldSetLite.getDefaultInstance()) {
                    unknownFieldSetLite = null;
                }
                UnknownFieldSetLite unknownFieldSetLite2 = (UnknownFieldSetLite) SchemaUtil.A(i13, jVarMutableCopyWithCapacity, i(i15), unknownFieldSetLite, this.f14778o);
                if (unknownFieldSetLite2 != null) {
                    generatedMessageLite.f14204a = unknownFieldSetLite2;
                }
                return iH;
            case 33:
            case 47:
                return i14 == 2 ? g.u(bArr, i10, jVarMutableCopyWithCapacity, aVar) : i14 == 0 ? g.y(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 34:
            case 48:
                return i14 == 2 ? g.v(bArr, i10, jVarMutableCopyWithCapacity, aVar) : i14 == 0 ? g.z(i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            case 49:
                return i14 == 3 ? g.m(k(i15), i12, bArr, i10, i11, jVarMutableCopyWithCapacity, aVar) : i10;
            default:
                return i10;
        }
    }

    private int U(int i10) {
        if (i10 < this.f14766c || i10 > this.f14767d) {
            return -1;
        }
        return d0(i10, 0);
    }

    private int V(int i10, int i11) {
        if (i10 < this.f14766c || i10 > this.f14767d) {
            return -1;
        }
        return d0(i10, i11);
    }

    private int W(int i10) {
        return this.f14764a[i10 + 2];
    }

    private void X(Object obj, long j10, e1 e1Var, h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        e1Var.readGroupList(this.f14777n.e(obj, j10), h1Var, extensionRegistryLite);
    }

    private void Y(Object obj, int i10, e1 e1Var, h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        e1Var.readMessageList(this.f14777n.e(obj, J(i10)), h1Var, extensionRegistryLite);
    }

    private void Z(Object obj, int i10, e1 e1Var) {
        if (q(i10)) {
            y1.Z(obj, J(i10), e1Var.readStringRequireUtf8());
        } else if (this.f14770g) {
            y1.Z(obj, J(i10), e1Var.readString());
        } else {
            y1.Z(obj, J(i10), e1Var.readBytes());
        }
    }

    private boolean a(Object obj, Object obj2, int i10) {
        return r(obj, i10) == r(obj2, i10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void a0(Object obj, int i10, e1 e1Var) throws IOException {
        if (q(i10)) {
            e1Var.readStringListRequireUtf8(this.f14777n.e(obj, J(i10)));
        } else {
            e1Var.readStringList(this.f14777n.e(obj, J(i10)));
        }
    }

    private static boolean b(Object obj, long j10) {
        return y1.u(obj, j10);
    }

    private void b0(Object obj, int i10) {
        int iW = W(i10);
        long j10 = 1048575 & iW;
        if (j10 == 1048575) {
            return;
        }
        y1.X(obj, j10, (1 << (iW >>> 20)) | y1.D(obj, j10));
    }

    private int c(byte[] bArr, int i10, int i11, MapEntryLite.b bVar, Map map, g.a aVar) {
        g.G(bArr, i10, aVar);
        throw null;
    }

    private void c0(Object obj, int i10, int i11) {
        y1.X(obj, W(i11) & 1048575, i10);
    }

    private static double d(Object obj, long j10) {
        return y1.B(obj, j10);
    }

    private int d0(int i10, int i11) {
        int length = (this.f14764a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int I = I(i13);
            if (i10 == I) {
                return i13;
            }
            if (i10 < I) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private boolean e(Object obj, Object obj2, int i10) {
        int iG0 = g0(i10);
        long J = J(iG0);
        switch (f0(iG0)) {
            case 0:
                if (a(obj, obj2, i10) && Double.doubleToLongBits(y1.B(obj, J)) == Double.doubleToLongBits(y1.B(obj2, J))) {
                    break;
                }
                break;
            case 1:
                if (a(obj, obj2, i10) && Float.floatToIntBits(y1.C(obj, J)) == Float.floatToIntBits(y1.C(obj2, J))) {
                    break;
                }
                break;
            case 2:
                if (a(obj, obj2, i10) && y1.F(obj, J) == y1.F(obj2, J)) {
                    break;
                }
                break;
            case 3:
                if (a(obj, obj2, i10) && y1.F(obj, J) == y1.F(obj2, J)) {
                    break;
                }
                break;
            case 4:
                if (a(obj, obj2, i10) && y1.D(obj, J) == y1.D(obj2, J)) {
                    break;
                }
                break;
            case 5:
                if (a(obj, obj2, i10) && y1.F(obj, J) == y1.F(obj2, J)) {
                    break;
                }
                break;
            case 6:
                if (a(obj, obj2, i10) && y1.D(obj, J) == y1.D(obj2, J)) {
                    break;
                }
                break;
            case 7:
                if (a(obj, obj2, i10) && y1.u(obj, J) == y1.u(obj2, J)) {
                    break;
                }
                break;
            case 8:
                if (a(obj, obj2, i10) && SchemaUtil.I(y1.H(obj, J), y1.H(obj2, J))) {
                    break;
                }
                break;
            case 9:
                if (a(obj, obj2, i10) && SchemaUtil.I(y1.H(obj, J), y1.H(obj2, J))) {
                    break;
                }
                break;
            case 10:
                if (a(obj, obj2, i10) && SchemaUtil.I(y1.H(obj, J), y1.H(obj2, J))) {
                    break;
                }
                break;
            case 11:
                if (a(obj, obj2, i10) && y1.D(obj, J) == y1.D(obj2, J)) {
                    break;
                }
                break;
            case 12:
                if (a(obj, obj2, i10) && y1.D(obj, J) == y1.D(obj2, J)) {
                    break;
                }
                break;
            case 13:
                if (a(obj, obj2, i10) && y1.D(obj, J) == y1.D(obj2, J)) {
                    break;
                }
                break;
            case 14:
                if (a(obj, obj2, i10) && y1.F(obj, J) == y1.F(obj2, J)) {
                    break;
                }
                break;
            case 15:
                if (a(obj, obj2, i10) && y1.D(obj, J) == y1.D(obj2, J)) {
                    break;
                }
                break;
            case 16:
                if (a(obj, obj2, i10) && y1.F(obj, J) == y1.F(obj2, J)) {
                    break;
                }
                break;
            case 17:
                if (a(obj, obj2, i10) && SchemaUtil.I(y1.H(obj, J), y1.H(obj2, J))) {
                    break;
                }
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                if (w(obj, obj2, i10) && SchemaUtil.I(y1.H(obj, J), y1.H(obj2, J))) {
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void e0(com.explorestack.protobuf.FieldInfo r8, int[] r9, int r10, java.lang.Object[] r11) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.p0.e0(com.explorestack.protobuf.FieldInfo, int[], int, java.lang.Object[]):void");
    }

    private final Object f(Object obj, int i10, Object obj2, u1 u1Var) {
        Internal.e eVarI;
        int I = I(i10);
        Object objH = y1.H(obj, J(g0(i10)));
        return (objH == null || (eVarI = i(i10)) == null) ? obj2 : g(i10, I, this.f14780q.forMutableMapData(objH), eVarI, obj2, u1Var);
    }

    private static int f0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    private final Object g(int i10, int i11, Map map, Internal.e eVar, Object obj, u1 u1Var) {
        MapEntryLite.b bVarForMapMetadata = this.f14780q.forMapMetadata(j(i10));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!eVar.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = u1Var.n();
                }
                ByteString.CodedBuilder codedBuilderNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.a(bVarForMapMetadata, entry.getKey(), entry.getValue()));
                try {
                    MapEntryLite.e(codedBuilderNewCodedBuilder.getCodedOutput(), bVarForMapMetadata, entry.getKey(), entry.getValue());
                    u1Var.d(obj, i11, codedBuilderNewCodedBuilder.build());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj;
    }

    private int g0(int i10) {
        return this.f14764a[i10 + 1];
    }

    private static float h(Object obj, long j10) {
        return y1.C(obj, j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void h0(java.lang.Object r18, com.explorestack.protobuf.Writer r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.p0.h0(java.lang.Object, com.explorestack.protobuf.Writer):void");
    }

    private Internal.e i(int i10) {
        return (Internal.e) this.f14765b[((i10 / 3) * 2) + 1];
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void i0(java.lang.Object r13, com.explorestack.protobuf.Writer r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.p0.i0(java.lang.Object, com.explorestack.protobuf.Writer):void");
    }

    private Object j(int i10) {
        return this.f14765b[(i10 / 3) * 2];
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j0(java.lang.Object r11, com.explorestack.protobuf.Writer r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.p0.j0(java.lang.Object, com.explorestack.protobuf.Writer):void");
    }

    private h1 k(int i10) {
        int i11 = (i10 / 3) * 2;
        h1 h1Var = (h1) this.f14765b[i11];
        if (h1Var != null) {
            return h1Var;
        }
        h1 h1VarSchemaFor = Protobuf.getInstance().schemaFor((Class) this.f14765b[i11 + 1]);
        this.f14765b[i11] = h1VarSchemaFor;
        return h1VarSchemaFor;
    }

    private void k0(Writer writer, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            writer.writeMap(i10, this.f14780q.forMapMetadata(j(i11)), this.f14780q.forMapData(obj));
        }
    }

    static UnknownFieldSetLite l(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.f14204a;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteF = UnknownFieldSetLite.f();
        generatedMessageLite.f14204a = unknownFieldSetLiteF;
        return unknownFieldSetLiteF;
    }

    private void l0(int i10, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.writeString(i10, (String) obj);
        } else {
            writer.writeBytes(i10, (ByteString) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int m(Object obj) {
        int i10;
        int i11;
        int iComputeDoubleSize;
        int iComputeBoolSize;
        int iComputeSFixed32Size;
        boolean z10;
        int iF;
        int i12;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        Unsafe unsafe = f14763s;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < this.f14764a.length) {
            int iG0 = g0(i15);
            int I = I(i15);
            int iF0 = f0(iG0);
            if (iF0 <= 17) {
                i10 = this.f14764a[i15 + 2];
                int i18 = i10 & i13;
                i11 = 1 << (i10 >>> 20);
                if (i18 != i14) {
                    i17 = unsafe.getInt(obj, i18);
                    i14 = i18;
                }
            } else {
                i10 = (!this.f14772i || iF0 < FieldType.K.id() || iF0 > FieldType.X.id()) ? 0 : this.f14764a[i15 + 2] & i13;
                i11 = 0;
            }
            long J = J(iG0);
            switch (iF0) {
                case 0:
                    if ((i17 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(I, 0.0d);
                        i16 += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if ((i17 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(I, 0.0f);
                        i16 += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if ((i17 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(I, unsafe.getLong(obj, J));
                        i16 += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if ((i17 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(I, unsafe.getLong(obj, J));
                        i16 += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if ((i17 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(I, unsafe.getInt(obj, J));
                        i16 += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if ((i17 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(I, 0L);
                        i16 += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if ((i17 & i11) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(I, 0);
                        i16 += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if ((i17 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(I, true);
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 8:
                    if ((i17 & i11) != 0) {
                        Object object = unsafe.getObject(obj, J);
                        iComputeBoolSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(I, (ByteString) object) : CodedOutputStream.computeStringSize(I, (String) object);
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 9:
                    if ((i17 & i11) != 0) {
                        iComputeBoolSize = SchemaUtil.o(I, unsafe.getObject(obj, J), k(i15));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 10:
                    if ((i17 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(I, (ByteString) unsafe.getObject(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 11:
                    if ((i17 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(I, unsafe.getInt(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 12:
                    if ((i17 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(I, unsafe.getInt(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 13:
                    if ((i17 & i11) != 0) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(I, 0);
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 14:
                    if ((i17 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(I, 0L);
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 15:
                    if ((i17 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(I, unsafe.getInt(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 16:
                    if ((i17 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(I, unsafe.getLong(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 17:
                    if ((i17 & i11) != 0) {
                        iComputeBoolSize = CodedOutputStream.b(I, (MessageLite) unsafe.getObject(obj, J), k(i15));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 18:
                    iComputeBoolSize = SchemaUtil.h(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iComputeBoolSize;
                    break;
                case 19:
                    z10 = false;
                    iF = SchemaUtil.f(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 20:
                    z10 = false;
                    iF = SchemaUtil.m(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 21:
                    z10 = false;
                    iF = SchemaUtil.x(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 22:
                    z10 = false;
                    iF = SchemaUtil.k(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 23:
                    z10 = false;
                    iF = SchemaUtil.h(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 24:
                    z10 = false;
                    iF = SchemaUtil.f(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 25:
                    z10 = false;
                    iF = SchemaUtil.a(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 26:
                    iComputeBoolSize = SchemaUtil.u(I, (List) unsafe.getObject(obj, J));
                    i16 += iComputeBoolSize;
                    break;
                case 27:
                    iComputeBoolSize = SchemaUtil.p(I, (List) unsafe.getObject(obj, J), k(i15));
                    i16 += iComputeBoolSize;
                    break;
                case 28:
                    iComputeBoolSize = SchemaUtil.c(I, (List) unsafe.getObject(obj, J));
                    i16 += iComputeBoolSize;
                    break;
                case 29:
                    iComputeBoolSize = SchemaUtil.v(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iComputeBoolSize;
                    break;
                case 30:
                    z10 = false;
                    iF = SchemaUtil.d(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 31:
                    z10 = false;
                    iF = SchemaUtil.f(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 32:
                    z10 = false;
                    iF = SchemaUtil.h(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 33:
                    z10 = false;
                    iF = SchemaUtil.q(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 34:
                    z10 = false;
                    iF = SchemaUtil.s(I, (List) unsafe.getObject(obj, J), false);
                    i16 += iF;
                    break;
                case 35:
                    i12 = SchemaUtil.i((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 36:
                    i12 = SchemaUtil.g((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 37:
                    i12 = SchemaUtil.n((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 38:
                    i12 = SchemaUtil.y((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 39:
                    i12 = SchemaUtil.l((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 40:
                    i12 = SchemaUtil.i((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 41:
                    i12 = SchemaUtil.g((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 42:
                    i12 = SchemaUtil.b((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 43:
                    i12 = SchemaUtil.w((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 44:
                    i12 = SchemaUtil.e((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 45:
                    i12 = SchemaUtil.g((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 46:
                    i12 = SchemaUtil.i((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 47:
                    i12 = SchemaUtil.r((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 48:
                    i12 = SchemaUtil.t((List) unsafe.getObject(obj, J));
                    if (i12 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i12);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + i12;
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 49:
                    iComputeBoolSize = SchemaUtil.j(I, (List) unsafe.getObject(obj, J), k(i15));
                    i16 += iComputeBoolSize;
                    break;
                case 50:
                    iComputeBoolSize = this.f14780q.getSerializedSize(I, unsafe.getObject(obj, J), j(i15));
                    i16 += iComputeBoolSize;
                    break;
                case 51:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeDoubleSize(I, 0.0d);
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 52:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeFloatSize(I, 0.0f);
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 53:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeInt64Size(I, O(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 54:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt64Size(I, O(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 55:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeInt32Size(I, N(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 56:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeFixed64Size(I, 0L);
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 57:
                    if (x(obj, I, i15)) {
                        iComputeSFixed32Size = CodedOutputStream.computeFixed32Size(I, 0);
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 58:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(I, true);
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 59:
                    if (x(obj, I, i15)) {
                        Object object2 = unsafe.getObject(obj, J);
                        iComputeBoolSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(I, (ByteString) object2) : CodedOutputStream.computeStringSize(I, (String) object2);
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 60:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = SchemaUtil.o(I, unsafe.getObject(obj, J), k(i15));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 61:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(I, (ByteString) unsafe.getObject(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 62:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(I, N(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 63:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(I, N(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 64:
                    if (x(obj, I, i15)) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(I, 0);
                        i16 += iComputeSFixed32Size;
                    }
                    break;
                case 65:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(I, 0L);
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 66:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(I, N(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case 67:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(I, O(obj, J));
                        i16 += iComputeBoolSize;
                    }
                    break;
                case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                    if (x(obj, I, i15)) {
                        iComputeBoolSize = CodedOutputStream.b(I, (MessageLite) unsafe.getObject(obj, J), k(i15));
                        i16 += iComputeBoolSize;
                    }
                    break;
            }
            i15 += 3;
            i13 = 1048575;
        }
        int iO = i16 + o(this.f14778o, obj);
        return this.f14769f ? iO + this.f14779p.getExtensions(obj).getSerializedSize() : iO;
    }

    private void m0(u1 u1Var, Object obj, Writer writer) {
        u1Var.t(u1Var.g(obj), writer);
    }

    private int n(Object obj) {
        int iComputeDoubleSize;
        int i10;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        Unsafe unsafe = f14763s;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f14764a.length; i12 += 3) {
            int iG0 = g0(i12);
            int iF0 = f0(iG0);
            int I = I(i12);
            long J = J(iG0);
            int i13 = (iF0 < FieldType.K.id() || iF0 > FieldType.X.id()) ? 0 : this.f14764a[i12 + 2] & 1048575;
            switch (iF0) {
                case 0:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(I, 0.0d);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(I, 0.0f);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(I, y1.F(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(I, y1.F(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(I, y1.D(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(I, 0L);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(I, 0);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(I, true);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 8:
                    if (r(obj, i12)) {
                        Object objH = y1.H(obj, J);
                        iComputeDoubleSize = objH instanceof ByteString ? CodedOutputStream.computeBytesSize(I, (ByteString) objH) : CodedOutputStream.computeStringSize(I, (String) objH);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 9:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = SchemaUtil.o(I, y1.H(obj, J), k(i12));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 10:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(I, (ByteString) y1.H(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 11:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(I, y1.D(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 12:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(I, y1.D(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 13:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(I, 0);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 14:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(I, 0L);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 15:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(I, y1.D(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 16:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(I, y1.F(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 17:
                    if (r(obj, i12)) {
                        iComputeDoubleSize = CodedOutputStream.b(I, (MessageLite) y1.H(obj, J), k(i12));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 18:
                    iComputeDoubleSize = SchemaUtil.h(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 19:
                    iComputeDoubleSize = SchemaUtil.f(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 20:
                    iComputeDoubleSize = SchemaUtil.m(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 21:
                    iComputeDoubleSize = SchemaUtil.x(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 22:
                    iComputeDoubleSize = SchemaUtil.k(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 23:
                    iComputeDoubleSize = SchemaUtil.h(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 24:
                    iComputeDoubleSize = SchemaUtil.f(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 25:
                    iComputeDoubleSize = SchemaUtil.a(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 26:
                    iComputeDoubleSize = SchemaUtil.u(I, z(obj, J));
                    i11 += iComputeDoubleSize;
                    break;
                case 27:
                    iComputeDoubleSize = SchemaUtil.p(I, z(obj, J), k(i12));
                    i11 += iComputeDoubleSize;
                    break;
                case 28:
                    iComputeDoubleSize = SchemaUtil.c(I, z(obj, J));
                    i11 += iComputeDoubleSize;
                    break;
                case 29:
                    iComputeDoubleSize = SchemaUtil.v(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 30:
                    iComputeDoubleSize = SchemaUtil.d(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 31:
                    iComputeDoubleSize = SchemaUtil.f(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 32:
                    iComputeDoubleSize = SchemaUtil.h(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 33:
                    iComputeDoubleSize = SchemaUtil.q(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 34:
                    iComputeDoubleSize = SchemaUtil.s(I, z(obj, J), false);
                    i11 += iComputeDoubleSize;
                    break;
                case 35:
                    i10 = SchemaUtil.i((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 36:
                    i10 = SchemaUtil.g((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 37:
                    i10 = SchemaUtil.n((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 38:
                    i10 = SchemaUtil.y((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 39:
                    i10 = SchemaUtil.l((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 40:
                    i10 = SchemaUtil.i((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 41:
                    i10 = SchemaUtil.g((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 42:
                    i10 = SchemaUtil.b((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 43:
                    i10 = SchemaUtil.w((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 44:
                    i10 = SchemaUtil.e((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 45:
                    i10 = SchemaUtil.g((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 46:
                    i10 = SchemaUtil.i((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 47:
                    i10 = SchemaUtil.r((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 48:
                    i10 = SchemaUtil.t((List) unsafe.getObject(obj, J));
                    if (i10 > 0) {
                        if (this.f14772i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(I);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(i10);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + i10;
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 49:
                    iComputeDoubleSize = SchemaUtil.j(I, z(obj, J), k(i12));
                    i11 += iComputeDoubleSize;
                    break;
                case 50:
                    iComputeDoubleSize = this.f14780q.getSerializedSize(I, y1.H(obj, J), j(i12));
                    i11 += iComputeDoubleSize;
                    break;
                case 51:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(I, 0.0d);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 52:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(I, 0.0f);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 53:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(I, O(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 54:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(I, O(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 55:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(I, N(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 56:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(I, 0L);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 57:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(I, 0);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 58:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(I, true);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 59:
                    if (x(obj, I, i12)) {
                        Object objH2 = y1.H(obj, J);
                        iComputeDoubleSize = objH2 instanceof ByteString ? CodedOutputStream.computeBytesSize(I, (ByteString) objH2) : CodedOutputStream.computeStringSize(I, (String) objH2);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 60:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = SchemaUtil.o(I, y1.H(obj, J), k(i12));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 61:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(I, (ByteString) y1.H(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 62:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(I, N(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 63:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(I, N(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 64:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(I, 0);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 65:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(I, 0L);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 66:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(I, N(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 67:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(I, O(obj, J));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                    if (x(obj, I, i12)) {
                        iComputeDoubleSize = CodedOutputStream.b(I, (MessageLite) y1.H(obj, J), k(i12));
                        i11 += iComputeDoubleSize;
                    }
                    break;
            }
        }
        return i11 + o(this.f14778o, obj);
    }

    private int o(u1 u1Var, Object obj) {
        return u1Var.h(u1Var.g(obj));
    }

    private static int p(Object obj, long j10) {
        return y1.D(obj, j10);
    }

    private static boolean q(int i10) {
        return (i10 & 536870912) != 0;
    }

    private boolean r(Object obj, int i10) {
        int iW = W(i10);
        long j10 = 1048575 & iW;
        if (j10 != 1048575) {
            return (y1.D(obj, j10) & (1 << (iW >>> 20))) != 0;
        }
        int iG0 = g0(i10);
        long J = J(iG0);
        switch (f0(iG0)) {
            case 0:
                return y1.B(obj, J) != 0.0d;
            case 1:
                return y1.C(obj, J) != 0.0f;
            case 2:
                return y1.F(obj, J) != 0;
            case 3:
                return y1.F(obj, J) != 0;
            case 4:
                return y1.D(obj, J) != 0;
            case 5:
                return y1.F(obj, J) != 0;
            case 6:
                return y1.D(obj, J) != 0;
            case 7:
                return y1.u(obj, J);
            case 8:
                Object objH = y1.H(obj, J);
                if (objH instanceof String) {
                    return !((String) objH).isEmpty();
                }
                if (objH instanceof ByteString) {
                    return !ByteString.EMPTY.equals(objH);
                }
                throw new IllegalArgumentException();
            case 9:
                return y1.H(obj, J) != null;
            case 10:
                return !ByteString.EMPTY.equals(y1.H(obj, J));
            case 11:
                return y1.D(obj, J) != 0;
            case 12:
                return y1.D(obj, J) != 0;
            case 13:
                return y1.D(obj, J) != 0;
            case 14:
                return y1.F(obj, J) != 0;
            case 15:
                return y1.D(obj, J) != 0;
            case 16:
                return y1.F(obj, J) != 0;
            case 17:
                return y1.H(obj, J) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean s(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? r(obj, i10) : (i12 & i13) != 0;
    }

    private static boolean t(Object obj, int i10, h1 h1Var) {
        return h1Var.isInitialized(y1.H(obj, J(i10)));
    }

    private boolean u(Object obj, int i10, int i11) {
        List list = (List) y1.H(obj, J(i10));
        if (list.isEmpty()) {
            return true;
        }
        h1 h1VarK = k(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!h1VarK.isInitialized(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    private boolean v(Object obj, int i10, int i11) {
        Map<?, ?> mapForMapData = this.f14780q.forMapData(y1.H(obj, J(i10)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.f14780q.forMapMetadata(j(i11)).f14354c.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        h1 h1VarSchemaFor = null;
        for (Object obj2 : mapForMapData.values()) {
            if (h1VarSchemaFor == null) {
                h1VarSchemaFor = Protobuf.getInstance().schemaFor((Class) obj2.getClass());
            }
            if (!h1VarSchemaFor.isInitialized(obj2)) {
                return false;
            }
        }
        return true;
    }

    private boolean w(Object obj, Object obj2, int i10) {
        long jW = W(i10) & 1048575;
        return y1.D(obj, jW) == y1.D(obj2, jW);
    }

    private boolean x(Object obj, int i10, int i11) {
        return y1.D(obj, (long) (W(i11) & 1048575)) == i10;
    }

    private static boolean y(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static List z(Object obj, long j10) {
        return (List) y1.H(obj, j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x0324, code lost:
    
        if (r5 == r0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0326, code lost:
    
        r3 = r30;
        r27.putInt(r3, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x032f, code lost:
    
        r3 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0331, code lost:
    
        r0 = r7.f14774k;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0337, code lost:
    
        if (r0 >= r7.f14775l) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0339, code lost:
    
        r1 = (com.explorestack.protobuf.UnknownFieldSetLite) r7.f(r3, r7.f14773j[r0], r1, r7.f14778o);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0348, code lost:
    
        if (r1 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x034a, code lost:
    
        r7.f14778o.o(r3, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x034f, code lost:
    
        if (r8 != 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0353, code lost:
    
        if (r6 != r33) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x035a, code lost:
    
        throw com.explorestack.protobuf.InvalidProtocolBufferException.parseFailure();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x035d, code lost:
    
        if (r6 > r33) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x035f, code lost:
    
        if (r2 != r8) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0361, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0366, code lost:
    
        throw com.explorestack.protobuf.InvalidProtocolBufferException.parseFailure();
     */
    /* JADX WARN: Type update failed for variable: r29v0 'this'  ??, new type: com.explorestack.protobuf.p0
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9121. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.ifListener(TypeUpdate.java:640)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.ifListener(TypeUpdate.java:640)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.suggestAllSameListener(TypeUpdate.java:513)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.arithListener(TypeUpdate.java:497)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.suggestAllSameListener(TypeUpdate.java:513)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.arithListener(TypeUpdate.java:497)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.ifListener(TypeUpdate.java:640)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:381)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:72)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int R(java.lang.Object r30, byte[] r31, int r32, int r33, int r34, com.explorestack.protobuf.g.a r35) {
        /*
            Method dump skipped, instruction units count: 912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.p0.R(java.lang.Object, byte[], int, int, int, com.explorestack.protobuf.g$a):int");
    }

    @Override // com.explorestack.protobuf.h1
    public boolean equals(Object obj, Object obj2) {
        int length = this.f14764a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!e(obj, obj2, i10)) {
                return false;
            }
        }
        if (!this.f14778o.g(obj).equals(this.f14778o.g(obj2))) {
            return false;
        }
        if (this.f14769f) {
            return this.f14779p.getExtensions(obj).equals(this.f14779p.getExtensions(obj2));
        }
        return true;
    }

    @Override // com.explorestack.protobuf.h1
    public int getSerializedSize(Object obj) {
        return this.f14771h ? n(obj) : m(obj);
    }

    @Override // com.explorestack.protobuf.h1
    public int hashCode(Object obj) {
        int i10;
        int iHashLong;
        int length = this.f14764a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iG0 = g0(i12);
            int I = I(i12);
            long J = J(iG0);
            int iHashCode = 37;
            switch (f0(iG0)) {
                case 0:
                    i10 = i11 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(y1.B(obj, J)));
                    i11 = i10 + iHashLong;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iHashLong = Float.floatToIntBits(y1.C(obj, J));
                    i11 = i10 + iHashLong;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iHashLong = Internal.hashLong(y1.F(obj, J));
                    i11 = i10 + iHashLong;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iHashLong = Internal.hashLong(y1.F(obj, J));
                    i11 = i10 + iHashLong;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iHashLong = y1.D(obj, J);
                    i11 = i10 + iHashLong;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iHashLong = Internal.hashLong(y1.F(obj, J));
                    i11 = i10 + iHashLong;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iHashLong = y1.D(obj, J);
                    i11 = i10 + iHashLong;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iHashLong = Internal.hashBoolean(y1.u(obj, J));
                    i11 = i10 + iHashLong;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iHashLong = ((String) y1.H(obj, J)).hashCode();
                    i11 = i10 + iHashLong;
                    break;
                case 9:
                    Object objH = y1.H(obj, J);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iHashLong = y1.H(obj, J).hashCode();
                    i11 = i10 + iHashLong;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iHashLong = y1.D(obj, J);
                    i11 = i10 + iHashLong;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iHashLong = y1.D(obj, J);
                    i11 = i10 + iHashLong;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iHashLong = y1.D(obj, J);
                    i11 = i10 + iHashLong;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iHashLong = Internal.hashLong(y1.F(obj, J));
                    i11 = i10 + iHashLong;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iHashLong = y1.D(obj, J);
                    i11 = i10 + iHashLong;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iHashLong = Internal.hashLong(y1.F(obj, J));
                    i11 = i10 + iHashLong;
                    break;
                case 17:
                    Object objH2 = y1.H(obj, J);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i11 * 53;
                    iHashLong = y1.H(obj, J).hashCode();
                    i11 = i10 + iHashLong;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iHashLong = y1.H(obj, J).hashCode();
                    i11 = i10 + iHashLong;
                    break;
                case 51:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(L(obj, J)));
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 52:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = Float.floatToIntBits(M(obj, J));
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 53:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = Internal.hashLong(O(obj, J));
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 54:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = Internal.hashLong(O(obj, J));
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 55:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = N(obj, J);
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 56:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = Internal.hashLong(O(obj, J));
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 57:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = N(obj, J);
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 58:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = Internal.hashBoolean(K(obj, J));
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 59:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = ((String) y1.H(obj, J)).hashCode();
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 60:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = y1.H(obj, J).hashCode();
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 61:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = y1.H(obj, J).hashCode();
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 62:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = N(obj, J);
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 63:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = N(obj, J);
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 64:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = N(obj, J);
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 65:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = Internal.hashLong(O(obj, J));
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 66:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = N(obj, J);
                        i11 = i10 + iHashLong;
                    }
                    break;
                case 67:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = Internal.hashLong(O(obj, J));
                        i11 = i10 + iHashLong;
                    }
                    break;
                case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                    if (x(obj, I, i12)) {
                        i10 = i11 * 53;
                        iHashLong = y1.H(obj, J).hashCode();
                        i11 = i10 + iHashLong;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f14778o.g(obj).hashCode();
        return this.f14769f ? (iHashCode2 * 53) + this.f14779p.getExtensions(obj).hashCode() : iHashCode2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    @Override // com.explorestack.protobuf.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isInitialized(java.lang.Object r18) {
        /*
            r17 = this;
            r6 = r17
            r7 = r18
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r9 = 0
            r0 = r8
            r1 = r9
            r10 = r1
        Lb:
            int r2 = r6.f14774k
            r3 = 1
            if (r10 >= r2) goto Lb1
            int[] r2 = r6.f14773j
            r11 = r2[r10]
            int r12 = r6.I(r11)
            int r13 = r6.g0(r11)
            int[] r2 = r6.f14764a
            int r4 = r11 + 2
            r2 = r2[r4]
            r4 = r2 & r8
            int r2 = r2 >>> 20
            int r14 = r3 << r2
            if (r4 == r0) goto L37
            if (r4 == r8) goto L33
            sun.misc.Unsafe r0 = com.explorestack.protobuf.p0.f14763s
            long r1 = (long) r4
            int r1 = r0.getInt(r7, r1)
        L33:
            r16 = r1
            r15 = r4
            goto L3a
        L37:
            r15 = r0
            r16 = r1
        L3a:
            boolean r0 = y(r13)
            if (r0 == 0) goto L50
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r15
            r4 = r16
            r5 = r14
            boolean r0 = r0.s(r1, r2, r3, r4, r5)
            if (r0 != 0) goto L50
            return r9
        L50:
            int r0 = f0(r13)
            r1 = 9
            if (r0 == r1) goto L90
            r1 = 17
            if (r0 == r1) goto L90
            r1 = 27
            if (r0 == r1) goto L89
            r1 = 60
            if (r0 == r1) goto L78
            r1 = 68
            if (r0 == r1) goto L78
            r1 = 49
            if (r0 == r1) goto L89
            r1 = 50
            if (r0 == r1) goto L71
            goto Laa
        L71:
            boolean r0 = r6.v(r7, r13, r11)
            if (r0 != 0) goto Laa
            return r9
        L78:
            boolean r0 = r6.x(r7, r12, r11)
            if (r0 == 0) goto Laa
            com.explorestack.protobuf.h1 r0 = r6.k(r11)
            boolean r0 = t(r7, r13, r0)
            if (r0 != 0) goto Laa
            return r9
        L89:
            boolean r0 = r6.u(r7, r13, r11)
            if (r0 != 0) goto Laa
            return r9
        L90:
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r15
            r4 = r16
            r5 = r14
            boolean r0 = r0.s(r1, r2, r3, r4, r5)
            if (r0 == 0) goto Laa
            com.explorestack.protobuf.h1 r0 = r6.k(r11)
            boolean r0 = t(r7, r13, r0)
            if (r0 != 0) goto Laa
            return r9
        Laa:
            int r10 = r10 + 1
            r0 = r15
            r1 = r16
            goto Lb
        Lb1:
            boolean r0 = r6.f14769f
            if (r0 == 0) goto Lc2
            com.explorestack.protobuf.r r0 = r6.f14779p
            com.explorestack.protobuf.FieldSet r0 = r0.getExtensions(r7)
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto Lc2
            return r9
        Lc2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.p0.isInitialized(java.lang.Object):boolean");
    }

    @Override // com.explorestack.protobuf.h1
    public void makeImmutable(Object obj) {
        int i10;
        int i11 = this.f14774k;
        while (true) {
            i10 = this.f14775l;
            if (i11 >= i10) {
                break;
            }
            long J = J(g0(this.f14773j[i11]));
            Object objH = y1.H(obj, J);
            if (objH != null) {
                y1.Z(obj, J, this.f14780q.toImmutable(objH));
            }
            i11++;
        }
        int length = this.f14773j.length;
        while (i10 < length) {
            this.f14777n.c(obj, this.f14773j[i10]);
            i10++;
        }
        this.f14778o.j(obj);
        if (this.f14769f) {
            this.f14779p.e(obj);
        }
    }

    @Override // com.explorestack.protobuf.h1
    public void mergeFrom(Object obj, Object obj2) {
        obj2.getClass();
        for (int i10 = 0; i10 < this.f14764a.length; i10 += 3) {
            F(obj, obj2, i10);
        }
        SchemaUtil.H(this.f14778o, obj, obj2);
        if (this.f14769f) {
            SchemaUtil.F(this.f14779p, obj, obj2);
        }
    }

    @Override // com.explorestack.protobuf.h1
    public Object newInstance() {
        return this.f14776m.newInstance(this.f14768e);
    }

    @Override // com.explorestack.protobuf.h1
    public void writeTo(Object obj, Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            j0(obj, writer);
        } else if (this.f14771h) {
            i0(obj, writer);
        } else {
            h0(obj, writer);
        }
    }

    @Override // com.explorestack.protobuf.h1
    public void mergeFrom(Object obj, e1 e1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        extensionRegistryLite.getClass();
        B(this.f14778o, this.f14779p, obj, e1Var, extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.h1
    public void mergeFrom(Object obj, byte[] bArr, int i10, int i11, g.a aVar) throws IOException {
        if (this.f14771h) {
            S(obj, bArr, i10, i11, aVar);
        } else {
            R(obj, bArr, i10, i11, 0, aVar);
        }
    }
}
