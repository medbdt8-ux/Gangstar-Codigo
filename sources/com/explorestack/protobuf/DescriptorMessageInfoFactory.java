package com.explorestack.protobuf;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.StructuralMessageInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
final class DescriptorMessageInfoFactory implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final DescriptorMessageInfoFactory f13667a = new DescriptorMessageInfoFactory();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f13668b = new HashSet(Arrays.asList("cached_size", "serialized_size", "class"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static d f13669c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f13670d = 0;

    static class a implements Internal.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Descriptors.FieldDescriptor f13671a;

        a(Descriptors.FieldDescriptor fieldDescriptor) {
            this.f13671a = fieldDescriptor;
        }

        @Override // com.explorestack.protobuf.Internal.e
        public boolean isInRange(int i10) {
            return this.f13671a.getEnumType().findValueByNumber(i10) != null;
        }
    }

    static class b implements Internal.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Descriptors.FieldDescriptor f13672a;

        b(Descriptors.FieldDescriptor fieldDescriptor) {
            this.f13672a = fieldDescriptor;
        }

        @Override // com.explorestack.protobuf.Internal.e
        public boolean isInRange(int i10) {
            return this.f13672a.getEnumType().findValueByNumber(i10) != null;
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f13674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f13675c;

        static {
            int[] iArr = new int[Descriptors.FieldDescriptor.Type.values().length];
            f13675c = iArr;
            try {
                iArr[Descriptors.FieldDescriptor.Type.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.INT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.INT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.SFIXED32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.SFIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.SINT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.SINT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.UINT32.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f13675c[Descriptors.FieldDescriptor.Type.UINT64.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[JavaType.values().length];
            f13674b = iArr2;
            try {
                iArr2[JavaType.f14322g.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f13674b[JavaType.f14324i.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f13674b[JavaType.f14321f.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f13674b[JavaType.f14320e.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f13674b[JavaType.f14325j.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f13674b[JavaType.f14318b.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f13674b[JavaType.f14319c.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f13674b[JavaType.f14323h.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f13674b[JavaType.f14326k.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
            int[] iArr3 = new int[Descriptors.FileDescriptor.Syntax.values().length];
            f13673a = iArr3;
            try {
                iArr3[Descriptors.FileDescriptor.Syntax.PROTO2.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f13673a[Descriptors.FileDescriptor.Syntax.PROTO3.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
        }
    }

    private DescriptorMessageInfoFactory() {
    }

    private static java.lang.reflect.Field c(Class cls, int i10) {
        return k(cls, "bitField" + i10 + "_");
    }

    private static FieldInfo d(Class cls, Descriptors.FieldDescriptor fieldDescriptor, e eVar, boolean z10, Internal.e eVar2) {
        y0 y0VarA = eVar.a(cls, fieldDescriptor.getContainingOneof());
        FieldType fieldTypeO = o(fieldDescriptor);
        return FieldInfo.forOneofMemberField(fieldDescriptor.getNumber(), fieldTypeO, y0VarA, p(cls, fieldDescriptor, fieldTypeO), z10, eVar2);
    }

    private static java.lang.reflect.Field e(Class cls, Descriptors.FieldDescriptor fieldDescriptor) {
        return k(cls, l(fieldDescriptor));
    }

    private static l0 f(Class cls, Descriptors.Descriptor descriptor) {
        int i10 = c.f13673a[descriptor.getFile().getSyntax().ordinal()];
        if (i10 == 1) {
            return g(cls, descriptor);
        }
        if (i10 == 2) {
            return h(cls, descriptor);
        }
        throw new IllegalArgumentException("Unsupported syntax: " + descriptor.getFile().getSyntax());
    }

    private static StructuralMessageInfo g(Class cls, Descriptors.Descriptor descriptor) {
        List<Descriptors.FieldDescriptor> fields = descriptor.getFields();
        StructuralMessageInfo.a aVarNewBuilder = StructuralMessageInfo.newBuilder(fields.size());
        aVarNewBuilder.withDefaultInstance(m(cls));
        aVarNewBuilder.withSyntax(ProtoSyntax.PROTO2);
        aVarNewBuilder.withMessageSetWireFormat(descriptor.getOptions().getMessageSetWireFormat());
        a aVar = null;
        e eVar = new e(aVar);
        java.lang.reflect.Field fieldC = null;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1;
        while (i10 < fields.size()) {
            Descriptors.FieldDescriptor fieldDescriptor = fields.get(i10);
            boolean javaStringCheckUtf8 = fieldDescriptor.getFile().getOptions().getJavaStringCheckUtf8();
            Descriptors.FieldDescriptor.JavaType javaType = fieldDescriptor.getJavaType();
            Descriptors.FieldDescriptor.JavaType javaType2 = Descriptors.FieldDescriptor.JavaType.ENUM;
            Internal.e aVar2 = javaType == javaType2 ? new a(fieldDescriptor) : aVar;
            if (fieldDescriptor.getContainingOneof() != null) {
                aVarNewBuilder.withField(d(cls, fieldDescriptor, eVar, javaStringCheckUtf8, aVar2));
            } else {
                java.lang.reflect.Field fieldJ = j(cls, fieldDescriptor);
                int number = fieldDescriptor.getNumber();
                FieldType fieldTypeO = o(fieldDescriptor);
                if (fieldDescriptor.isMapField()) {
                    Descriptors.FieldDescriptor fieldDescriptorFindFieldByNumber = fieldDescriptor.getMessageType().findFieldByNumber(2);
                    if (fieldDescriptorFindFieldByNumber.getJavaType() == javaType2) {
                        aVar2 = new b(fieldDescriptorFindFieldByNumber);
                    }
                    aVarNewBuilder.withField(FieldInfo.forMapField(fieldJ, number, SchemaUtil.C(cls, fieldDescriptor.getName()), aVar2));
                } else if (!fieldDescriptor.isRepeated()) {
                    if (fieldC == null) {
                        fieldC = c(cls, i11);
                    }
                    if (fieldDescriptor.isRequired()) {
                        aVarNewBuilder.withField(FieldInfo.forProto2RequiredField(fieldJ, number, fieldTypeO, fieldC, i12, javaStringCheckUtf8, aVar2));
                    } else {
                        aVarNewBuilder.withField(FieldInfo.forProto2OptionalField(fieldJ, number, fieldTypeO, fieldC, i12, javaStringCheckUtf8, aVar2));
                    }
                } else if (aVar2 != null) {
                    if (fieldDescriptor.isPacked()) {
                        aVarNewBuilder.withField(FieldInfo.forPackedFieldWithEnumVerifier(fieldJ, number, fieldTypeO, aVar2, e(cls, fieldDescriptor)));
                    } else {
                        aVarNewBuilder.withField(FieldInfo.forFieldWithEnumVerifier(fieldJ, number, fieldTypeO, aVar2));
                    }
                } else if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    aVarNewBuilder.withField(FieldInfo.forRepeatedMessageField(fieldJ, number, fieldTypeO, r(cls, fieldDescriptor)));
                } else if (fieldDescriptor.isPacked()) {
                    aVarNewBuilder.withField(FieldInfo.forPackedField(fieldJ, number, fieldTypeO, e(cls, fieldDescriptor)));
                } else {
                    aVarNewBuilder.withField(FieldInfo.forField(fieldJ, number, fieldTypeO, javaStringCheckUtf8));
                }
                i10++;
                aVar = null;
            }
            i12 <<= 1;
            if (i12 == 0) {
                i11++;
                i12 = 1;
                fieldC = null;
            }
            i10++;
            aVar = null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i13 = 0; i13 < fields.size(); i13++) {
            Descriptors.FieldDescriptor fieldDescriptor2 = fields.get(i13);
            if (fieldDescriptor2.isRequired() || (fieldDescriptor2.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE && t(fieldDescriptor2.getMessageType()))) {
                arrayList.add(Integer.valueOf(fieldDescriptor2.getNumber()));
            }
        }
        int[] iArr = new int[arrayList.size()];
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            iArr[i14] = ((Integer) arrayList.get(i14)).intValue();
        }
        aVarNewBuilder.withCheckInitialized(iArr);
        return aVarNewBuilder.build();
    }

    public static DescriptorMessageInfoFactory getInstance() {
        return f13667a;
    }

    private static StructuralMessageInfo h(Class cls, Descriptors.Descriptor descriptor) {
        List<Descriptors.FieldDescriptor> fields = descriptor.getFields();
        StructuralMessageInfo.a aVarNewBuilder = StructuralMessageInfo.newBuilder(fields.size());
        aVarNewBuilder.withDefaultInstance(m(cls));
        aVarNewBuilder.withSyntax(ProtoSyntax.PROTO3);
        e eVar = new e(null);
        for (int i10 = 0; i10 < fields.size(); i10++) {
            Descriptors.FieldDescriptor fieldDescriptor = fields.get(i10);
            if (fieldDescriptor.getContainingOneof() != null) {
                aVarNewBuilder.withField(d(cls, fieldDescriptor, eVar, true, null));
            } else if (fieldDescriptor.isMapField()) {
                aVarNewBuilder.withField(FieldInfo.forMapField(j(cls, fieldDescriptor), fieldDescriptor.getNumber(), SchemaUtil.C(cls, fieldDescriptor.getName()), null));
            } else if (fieldDescriptor.isRepeated() && fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                aVarNewBuilder.withField(FieldInfo.forRepeatedMessageField(j(cls, fieldDescriptor), fieldDescriptor.getNumber(), o(fieldDescriptor), r(cls, fieldDescriptor)));
            } else if (fieldDescriptor.isPacked()) {
                aVarNewBuilder.withField(FieldInfo.forPackedField(j(cls, fieldDescriptor), fieldDescriptor.getNumber(), o(fieldDescriptor), e(cls, fieldDescriptor)));
            } else {
                aVarNewBuilder.withField(FieldInfo.forField(j(cls, fieldDescriptor), fieldDescriptor.getNumber(), o(fieldDescriptor), true));
            }
        }
        return aVarNewBuilder.build();
    }

    private static Descriptors.Descriptor i(Class cls) {
        return m(cls).getDescriptorForType();
    }

    private static java.lang.reflect.Field j(Class cls, Descriptors.FieldDescriptor fieldDescriptor) {
        return k(cls, n(fieldDescriptor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Field k(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Unable to find field " + str + " in message class " + cls.getName());
        }
    }

    private static String l(Descriptors.FieldDescriptor fieldDescriptor) {
        return u(fieldDescriptor.getName()) + "MemoizedSerializedSize";
    }

    private static Message m(Class cls) {
        try {
            return (Message) cls.getDeclaredMethod("getDefaultInstance", null).invoke(null, null);
        } catch (Exception e10) {
            throw new IllegalArgumentException("Unable to get default instance for message class " + cls.getName(), e10);
        }
    }

    static String n(Descriptors.FieldDescriptor fieldDescriptor) {
        String name = fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.GROUP ? fieldDescriptor.getMessageType().getName() : fieldDescriptor.getName();
        return u(name) + (f13668b.contains(name) ? "__" : "_");
    }

    private static FieldType o(Descriptors.FieldDescriptor fieldDescriptor) {
        switch (c.f13675c[fieldDescriptor.getType().ordinal()]) {
            case 1:
                return !fieldDescriptor.isRepeated() ? FieldType.f14096i : fieldDescriptor.isPacked() ? FieldType.R : FieldType.A;
            case 2:
                return fieldDescriptor.isRepeated() ? FieldType.D : FieldType.f14099l;
            case 3:
                return !fieldDescriptor.isRepeated() ? FieldType.f14086a : fieldDescriptor.isPacked() ? FieldType.K : FieldType.f14107t;
            case 4:
                return !fieldDescriptor.isRepeated() ? FieldType.f14101n : fieldDescriptor.isPacked() ? FieldType.T : FieldType.F;
            case 5:
                return !fieldDescriptor.isRepeated() ? FieldType.f14095h : fieldDescriptor.isPacked() ? FieldType.Q : FieldType.f14113z;
            case 6:
                return !fieldDescriptor.isRepeated() ? FieldType.f14094g : fieldDescriptor.isPacked() ? FieldType.P : FieldType.f14112y;
            case 7:
                return !fieldDescriptor.isRepeated() ? FieldType.f14088b : fieldDescriptor.isPacked() ? FieldType.L : FieldType.f14108u;
            case 8:
                return fieldDescriptor.isRepeated() ? FieldType.Y : FieldType.f14106s;
            case 9:
                return !fieldDescriptor.isRepeated() ? FieldType.f14093f : fieldDescriptor.isPacked() ? FieldType.O : FieldType.f14111x;
            case 10:
                return !fieldDescriptor.isRepeated() ? FieldType.f14090c : fieldDescriptor.isPacked() ? FieldType.M : FieldType.f14109v;
            case 11:
                return fieldDescriptor.isMapField() ? FieldType.Z : fieldDescriptor.isRepeated() ? FieldType.C : FieldType.f14098k;
            case 12:
                return !fieldDescriptor.isRepeated() ? FieldType.f14102o : fieldDescriptor.isPacked() ? FieldType.U : FieldType.G;
            case 13:
                return !fieldDescriptor.isRepeated() ? FieldType.f14103p : fieldDescriptor.isPacked() ? FieldType.V : FieldType.H;
            case 14:
                return !fieldDescriptor.isRepeated() ? FieldType.f14104q : fieldDescriptor.isPacked() ? FieldType.W : FieldType.I;
            case 15:
                return !fieldDescriptor.isRepeated() ? FieldType.f14105r : fieldDescriptor.isPacked() ? FieldType.X : FieldType.J;
            case 16:
                return fieldDescriptor.isRepeated() ? FieldType.B : FieldType.f14097j;
            case 17:
                return !fieldDescriptor.isRepeated() ? FieldType.f14100m : fieldDescriptor.isPacked() ? FieldType.S : FieldType.E;
            case 18:
                return !fieldDescriptor.isRepeated() ? FieldType.f14092e : fieldDescriptor.isPacked() ? FieldType.N : FieldType.f14110w;
            default:
                throw new IllegalArgumentException("Unsupported field type: " + fieldDescriptor.getType());
        }
    }

    private static Class p(Class cls, Descriptors.FieldDescriptor fieldDescriptor, FieldType fieldType) {
        switch (c.f13674b[fieldType.getJavaType().ordinal()]) {
            case 1:
                return Boolean.class;
            case 2:
                return ByteString.class;
            case 3:
                return Double.class;
            case 4:
                return Float.class;
            case 5:
            case 6:
                return Integer.class;
            case 7:
                return Long.class;
            case 8:
                return String.class;
            case 9:
                return q(cls, fieldDescriptor);
            default:
                throw new IllegalArgumentException("Invalid type for oneof: " + fieldType);
        }
    }

    private static Class q(Class cls, Descriptors.FieldDescriptor fieldDescriptor) {
        try {
            return cls.getDeclaredMethod(s(fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.GROUP ? fieldDescriptor.getMessageType().getName() : fieldDescriptor.getName()), null).getReturnType();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    private static Class r(Class cls, Descriptors.FieldDescriptor fieldDescriptor) {
        try {
            return cls.getDeclaredMethod(s(fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.GROUP ? fieldDescriptor.getMessageType().getName() : fieldDescriptor.getName()), Integer.TYPE).getReturnType();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    private static String s(String str) {
        String strU = u(str);
        return "get" + Character.toUpperCase(strU.charAt(0)) + strU.substring(1, strU.length());
    }

    private static boolean t(Descriptors.Descriptor descriptor) {
        return f13669c.needsIsInitializedCheck(descriptor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String u(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() + 1);
        boolean z10 = false;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '_') {
                z10 = true;
            } else if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
                z10 = true;
            } else if (z10) {
                sb2.append(Character.toUpperCase(cCharAt));
                z10 = false;
            } else if (i10 == 0) {
                sb2.append(Character.toLowerCase(cCharAt));
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    @Override // com.explorestack.protobuf.m0
    public boolean isSupported(Class<?> cls) {
        return GeneratedMessageV3.class.isAssignableFrom(cls);
    }

    @Override // com.explorestack.protobuf.m0
    public l0 messageInfoFor(Class<?> cls) {
        if (GeneratedMessageV3.class.isAssignableFrom(cls)) {
            return f(cls, i(cls));
        }
        throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f13676a = new ConcurrentHashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f13677b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Stack f13678c = new Stack();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f13679d = new HashMap();

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Descriptors.Descriptor f13680a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final int f13681b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f13682c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            b f13683d = null;

            a(Descriptors.Descriptor descriptor, int i10) {
                this.f13680a = descriptor;
                this.f13681b = i10;
                this.f13682c = i10;
            }
        }

        d() {
        }

        private void a(b bVar) {
            boolean z10;
            b bVar2;
            Iterator it = bVar.f13684a.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                Descriptors.Descriptor descriptor = (Descriptors.Descriptor) it.next();
                z10 = true;
                if (descriptor.isExtendable()) {
                    break;
                }
                for (Descriptors.FieldDescriptor fieldDescriptor : descriptor.getFields()) {
                    if (fieldDescriptor.isRequired() || (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE && (bVar2 = ((a) this.f13679d.get(fieldDescriptor.getMessageType())).f13683d) != bVar && bVar2.f13685b)) {
                        break loop0;
                    }
                }
            }
            bVar.f13685b = z10;
            Iterator it2 = bVar.f13684a.iterator();
            while (it2.hasNext()) {
                this.f13676a.put((Descriptors.Descriptor) it2.next(), Boolean.valueOf(bVar.f13685b));
            }
        }

        private a b(Descriptors.Descriptor descriptor) {
            a aVar;
            int i10 = this.f13677b;
            this.f13677b = i10 + 1;
            a aVar2 = new a(descriptor, i10);
            this.f13678c.push(aVar2);
            this.f13679d.put(descriptor, aVar2);
            for (Descriptors.FieldDescriptor fieldDescriptor : descriptor.getFields()) {
                if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    a aVar3 = (a) this.f13679d.get(fieldDescriptor.getMessageType());
                    if (aVar3 == null) {
                        aVar2.f13682c = Math.min(aVar2.f13682c, b(fieldDescriptor.getMessageType()).f13682c);
                    } else if (aVar3.f13683d == null) {
                        aVar2.f13682c = Math.min(aVar2.f13682c, aVar3.f13682c);
                    }
                }
            }
            if (aVar2.f13681b == aVar2.f13682c) {
                b bVar = new b(null);
                do {
                    aVar = (a) this.f13678c.pop();
                    aVar.f13683d = bVar;
                    bVar.f13684a.add(aVar.f13680a);
                } while (aVar != aVar2);
                a(bVar);
            }
            return aVar2;
        }

        public boolean needsIsInitializedCheck(Descriptors.Descriptor descriptor) {
            Boolean bool = (Boolean) this.f13676a.get(descriptor);
            if (bool != null) {
                return bool.booleanValue();
            }
            synchronized (this) {
                try {
                    Boolean bool2 = (Boolean) this.f13676a.get(descriptor);
                    if (bool2 != null) {
                        return bool2.booleanValue();
                    }
                    return b(descriptor).f13683d.f13685b;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List f13684a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            boolean f13685b;

            private b() {
                this.f13684a = new ArrayList();
                this.f13685b = false;
            }

            /* synthetic */ b(a aVar) {
                this();
            }
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private y0[] f13686a;

        private e() {
            this.f13686a = new y0[2];
        }

        private static y0 b(Class cls, Descriptors.OneofDescriptor oneofDescriptor) {
            String strU = DescriptorMessageInfoFactory.u(oneofDescriptor.getName());
            return new y0(oneofDescriptor.getIndex(), DescriptorMessageInfoFactory.k(cls, strU + "Case_"), DescriptorMessageInfoFactory.k(cls, strU + "_"));
        }

        y0 a(Class cls, Descriptors.OneofDescriptor oneofDescriptor) {
            int index = oneofDescriptor.getIndex();
            y0[] y0VarArr = this.f13686a;
            if (index >= y0VarArr.length) {
                this.f13686a = (y0[]) Arrays.copyOf(y0VarArr, index * 2);
            }
            y0 y0Var = this.f13686a[index];
            if (y0Var != null) {
                return y0Var;
            }
            y0 y0VarB = b(cls, oneofDescriptor);
            this.f13686a[index] = y0VarB;
            return y0VarB;
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }
}
