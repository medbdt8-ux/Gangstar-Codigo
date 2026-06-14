package com.explorestack.protobuf;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'a' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class FieldType {
    public static final FieldType A;
    public static final FieldType B;
    public static final FieldType C;
    public static final FieldType D;
    public static final FieldType E;
    public static final FieldType F;
    public static final FieldType G;
    public static final FieldType H;
    public static final FieldType I;
    public static final FieldType J;
    public static final FieldType K;
    public static final FieldType L;
    public static final FieldType M;
    public static final FieldType N;
    public static final FieldType O;
    public static final FieldType P;
    public static final FieldType Q;
    public static final FieldType R;
    public static final FieldType S;
    public static final FieldType T;
    public static final FieldType U;
    public static final FieldType V;
    public static final FieldType W;
    public static final FieldType X;
    public static final FieldType Y;
    public static final FieldType Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FieldType f14086a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final FieldType[] f14087a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FieldType f14088b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final java.lang.reflect.Type[] f14089b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldType f14090c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final /* synthetic */ FieldType[] f14091c0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FieldType f14092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FieldType f14093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final FieldType f14094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final FieldType f14095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FieldType f14096i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final FieldType f14097j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final FieldType f14098k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final FieldType f14099l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final FieldType f14100m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final FieldType f14101n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final FieldType f14102o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final FieldType f14103p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final FieldType f14104q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final FieldType f14105r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final FieldType f14106s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final FieldType f14107t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final FieldType f14108u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final FieldType f14109v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final FieldType f14110w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final FieldType f14111x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final FieldType f14112y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final FieldType f14113z;
    private final Collection collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f14114id;
    private final JavaType javaType;
    private final boolean primitiveScalar;

    enum Collection {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean isList;

        Collection(boolean z10) {
            this.isList = z10;
        }

        public boolean isList() {
            return this.isList;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f14121b;

        static {
            int[] iArr = new int[JavaType.values().length];
            f14121b = iArr;
            try {
                iArr[JavaType.f14324i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14121b[JavaType.f14326k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14121b[JavaType.f14323h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Collection.values().length];
            f14120a = iArr2;
            try {
                iArr2[Collection.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14120a[Collection.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14120a[Collection.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        Collection collection = Collection.SCALAR;
        JavaType javaType = JavaType.f14321f;
        FieldType fieldType = new FieldType("DOUBLE", 0, 0, collection, javaType);
        f14086a = fieldType;
        JavaType javaType2 = JavaType.f14320e;
        FieldType fieldType2 = new FieldType("FLOAT", 1, 1, collection, javaType2);
        f14088b = fieldType2;
        JavaType javaType3 = JavaType.f14319c;
        FieldType fieldType3 = new FieldType("INT64", 2, 2, collection, javaType3);
        f14090c = fieldType3;
        FieldType fieldType4 = new FieldType("UINT64", 3, 3, collection, javaType3);
        f14092e = fieldType4;
        JavaType javaType4 = JavaType.f14318b;
        FieldType fieldType5 = new FieldType("INT32", 4, 4, collection, javaType4);
        f14093f = fieldType5;
        FieldType fieldType6 = new FieldType("FIXED64", 5, 5, collection, javaType3);
        f14094g = fieldType6;
        FieldType fieldType7 = new FieldType("FIXED32", 6, 6, collection, javaType4);
        f14095h = fieldType7;
        JavaType javaType5 = JavaType.f14322g;
        FieldType fieldType8 = new FieldType("BOOL", 7, 7, collection, javaType5);
        f14096i = fieldType8;
        JavaType javaType6 = JavaType.f14323h;
        FieldType fieldType9 = new FieldType("STRING", 8, 8, collection, javaType6);
        f14097j = fieldType9;
        JavaType javaType7 = JavaType.f14326k;
        FieldType fieldType10 = new FieldType("MESSAGE", 9, 9, collection, javaType7);
        f14098k = fieldType10;
        JavaType javaType8 = JavaType.f14324i;
        FieldType fieldType11 = new FieldType("BYTES", 10, 10, collection, javaType8);
        f14099l = fieldType11;
        FieldType fieldType12 = new FieldType("UINT32", 11, 11, collection, javaType4);
        f14100m = fieldType12;
        JavaType javaType9 = JavaType.f14325j;
        FieldType fieldType13 = new FieldType("ENUM", 12, 12, collection, javaType9);
        f14101n = fieldType13;
        FieldType fieldType14 = new FieldType("SFIXED32", 13, 13, collection, javaType4);
        f14102o = fieldType14;
        FieldType fieldType15 = new FieldType("SFIXED64", 14, 14, collection, javaType3);
        f14103p = fieldType15;
        FieldType fieldType16 = new FieldType("SINT32", 15, 15, collection, javaType4);
        f14104q = fieldType16;
        FieldType fieldType17 = new FieldType("SINT64", 16, 16, collection, javaType3);
        f14105r = fieldType17;
        FieldType fieldType18 = new FieldType("GROUP", 17, 17, collection, javaType7);
        f14106s = fieldType18;
        Collection collection2 = Collection.VECTOR;
        FieldType fieldType19 = new FieldType("DOUBLE_LIST", 18, 18, collection2, javaType);
        f14107t = fieldType19;
        FieldType fieldType20 = new FieldType("FLOAT_LIST", 19, 19, collection2, javaType2);
        f14108u = fieldType20;
        FieldType fieldType21 = new FieldType("INT64_LIST", 20, 20, collection2, javaType3);
        f14109v = fieldType21;
        FieldType fieldType22 = new FieldType("UINT64_LIST", 21, 21, collection2, javaType3);
        f14110w = fieldType22;
        FieldType fieldType23 = new FieldType("INT32_LIST", 22, 22, collection2, javaType4);
        f14111x = fieldType23;
        FieldType fieldType24 = new FieldType("FIXED64_LIST", 23, 23, collection2, javaType3);
        f14112y = fieldType24;
        FieldType fieldType25 = new FieldType("FIXED32_LIST", 24, 24, collection2, javaType4);
        f14113z = fieldType25;
        FieldType fieldType26 = new FieldType("BOOL_LIST", 25, 25, collection2, javaType5);
        A = fieldType26;
        FieldType fieldType27 = new FieldType("STRING_LIST", 26, 26, collection2, javaType6);
        B = fieldType27;
        FieldType fieldType28 = new FieldType("MESSAGE_LIST", 27, 27, collection2, javaType7);
        C = fieldType28;
        FieldType fieldType29 = new FieldType("BYTES_LIST", 28, 28, collection2, javaType8);
        D = fieldType29;
        FieldType fieldType30 = new FieldType("UINT32_LIST", 29, 29, collection2, javaType4);
        E = fieldType30;
        FieldType fieldType31 = new FieldType("ENUM_LIST", 30, 30, collection2, javaType9);
        F = fieldType31;
        FieldType fieldType32 = new FieldType("SFIXED32_LIST", 31, 31, collection2, javaType4);
        G = fieldType32;
        FieldType fieldType33 = new FieldType("SFIXED64_LIST", 32, 32, collection2, javaType3);
        H = fieldType33;
        FieldType fieldType34 = new FieldType("SINT32_LIST", 33, 33, collection2, javaType4);
        I = fieldType34;
        FieldType fieldType35 = new FieldType("SINT64_LIST", 34, 34, collection2, javaType3);
        J = fieldType35;
        Collection collection3 = Collection.PACKED_VECTOR;
        FieldType fieldType36 = new FieldType("DOUBLE_LIST_PACKED", 35, 35, collection3, javaType);
        K = fieldType36;
        FieldType fieldType37 = new FieldType("FLOAT_LIST_PACKED", 36, 36, collection3, javaType2);
        L = fieldType37;
        FieldType fieldType38 = new FieldType("INT64_LIST_PACKED", 37, 37, collection3, javaType3);
        M = fieldType38;
        FieldType fieldType39 = new FieldType("UINT64_LIST_PACKED", 38, 38, collection3, javaType3);
        N = fieldType39;
        FieldType fieldType40 = new FieldType("INT32_LIST_PACKED", 39, 39, collection3, javaType4);
        O = fieldType40;
        FieldType fieldType41 = new FieldType("FIXED64_LIST_PACKED", 40, 40, collection3, javaType3);
        P = fieldType41;
        FieldType fieldType42 = new FieldType("FIXED32_LIST_PACKED", 41, 41, collection3, javaType4);
        Q = fieldType42;
        FieldType fieldType43 = new FieldType("BOOL_LIST_PACKED", 42, 42, collection3, javaType5);
        R = fieldType43;
        FieldType fieldType44 = new FieldType("UINT32_LIST_PACKED", 43, 43, collection3, javaType4);
        S = fieldType44;
        FieldType fieldType45 = new FieldType("ENUM_LIST_PACKED", 44, 44, collection3, javaType9);
        T = fieldType45;
        FieldType fieldType46 = new FieldType("SFIXED32_LIST_PACKED", 45, 45, collection3, javaType4);
        U = fieldType46;
        FieldType fieldType47 = new FieldType("SFIXED64_LIST_PACKED", 46, 46, collection3, javaType3);
        V = fieldType47;
        FieldType fieldType48 = new FieldType("SINT32_LIST_PACKED", 47, 47, collection3, javaType4);
        W = fieldType48;
        FieldType fieldType49 = new FieldType("SINT64_LIST_PACKED", 48, 48, collection3, javaType3);
        X = fieldType49;
        FieldType fieldType50 = new FieldType("GROUP_LIST", 49, 49, collection2, javaType7);
        Y = fieldType50;
        FieldType fieldType51 = new FieldType("MAP", 50, 50, Collection.MAP, JavaType.f14317a);
        Z = fieldType51;
        f14091c0 = new FieldType[]{fieldType, fieldType2, fieldType3, fieldType4, fieldType5, fieldType6, fieldType7, fieldType8, fieldType9, fieldType10, fieldType11, fieldType12, fieldType13, fieldType14, fieldType15, fieldType16, fieldType17, fieldType18, fieldType19, fieldType20, fieldType21, fieldType22, fieldType23, fieldType24, fieldType25, fieldType26, fieldType27, fieldType28, fieldType29, fieldType30, fieldType31, fieldType32, fieldType33, fieldType34, fieldType35, fieldType36, fieldType37, fieldType38, fieldType39, fieldType40, fieldType41, fieldType42, fieldType43, fieldType44, fieldType45, fieldType46, fieldType47, fieldType48, fieldType49, fieldType50, fieldType51};
        f14089b0 = new java.lang.reflect.Type[0];
        FieldType[] fieldTypeArrValues = values();
        f14087a0 = new FieldType[fieldTypeArrValues.length];
        for (FieldType fieldType52 : fieldTypeArrValues) {
            f14087a0[fieldType52.f14114id] = fieldType52;
        }
    }

    private FieldType(String str, int i10, int i11, Collection collection, JavaType javaType) {
        int i12;
        this.f14114id = i11;
        this.collection = collection;
        this.javaType = javaType;
        int i13 = a.f14120a[collection.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = javaType.getBoxedType();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (collection != Collection.SCALAR || (i12 = a.f14121b[javaType.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    private static java.lang.reflect.Type a(Class cls) {
        for (java.lang.reflect.Type type : cls.getGenericInterfaces()) {
            if ((type instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
                return type;
            }
        }
        java.lang.reflect.Type genericSuperclass = cls.getGenericSuperclass();
        if ((genericSuperclass instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) genericSuperclass).getRawType())) {
            return genericSuperclass;
        }
        return null;
    }

    private static java.lang.reflect.Type b(Class cls, java.lang.reflect.Type[] typeArr) {
        while (true) {
            int i10 = 0;
            if (cls == List.class) {
                if (typeArr.length == 1) {
                    return typeArr[0];
                }
                throw new RuntimeException("Unable to identify parameter type for List<T>");
            }
            java.lang.reflect.Type typeA = a(cls);
            if (!(typeA instanceof ParameterizedType)) {
                typeArr = f14089b0;
                Class<?>[] interfaces = cls.getInterfaces();
                int length = interfaces.length;
                while (true) {
                    if (i10 >= length) {
                        cls = cls.getSuperclass();
                        break;
                    }
                    Class<?> cls2 = interfaces[i10];
                    if (List.class.isAssignableFrom(cls2)) {
                        cls = cls2;
                        break;
                    }
                    i10++;
                }
            } else {
                ParameterizedType parameterizedType = (ParameterizedType) typeA;
                java.lang.reflect.Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
                    java.lang.reflect.Type type = actualTypeArguments[i11];
                    if (type instanceof TypeVariable) {
                        TypeVariable[] typeParameters = cls.getTypeParameters();
                        if (typeArr.length != typeParameters.length) {
                            throw new RuntimeException("Type array mismatch");
                        }
                        for (int i12 = 0; i12 < typeParameters.length; i12++) {
                            if (type == typeParameters[i12]) {
                                actualTypeArguments[i11] = typeArr[i12];
                            }
                        }
                        throw new RuntimeException("Unable to find replacement for " + type);
                    }
                }
                cls = (Class) parameterizedType.getRawType();
                typeArr = actualTypeArguments;
            }
        }
    }

    private boolean c(java.lang.reflect.Field field) {
        Class<?> type = field.getType();
        if (!this.javaType.getType().isAssignableFrom(type)) {
            return false;
        }
        java.lang.reflect.Type[] actualTypeArguments = f14089b0;
        if (field.getGenericType() instanceof ParameterizedType) {
            actualTypeArguments = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
        }
        java.lang.reflect.Type typeB = b(type, actualTypeArguments);
        if (typeB instanceof Class) {
            return this.elementType.isAssignableFrom((Class) typeB);
        }
        return true;
    }

    public static FieldType forId(int i10) {
        if (i10 < 0) {
            return null;
        }
        FieldType[] fieldTypeArr = f14087a0;
        if (i10 >= fieldTypeArr.length) {
            return null;
        }
        return fieldTypeArr[i10];
    }

    public static FieldType valueOf(String str) {
        return (FieldType) java.lang.Enum.valueOf(FieldType.class, str);
    }

    public static FieldType[] values() {
        return (FieldType[]) f14091c0.clone();
    }

    public JavaType getJavaType() {
        return this.javaType;
    }

    public int id() {
        return this.f14114id;
    }

    public boolean isList() {
        return this.collection.isList();
    }

    public boolean isMap() {
        return this.collection == Collection.MAP;
    }

    public boolean isPacked() {
        return Collection.PACKED_VECTOR.equals(this.collection);
    }

    public boolean isPrimitiveScalar() {
        return this.primitiveScalar;
    }

    public boolean isScalar() {
        return this.collection == Collection.SCALAR;
    }

    public boolean isValidForField(java.lang.reflect.Field field) {
        return Collection.VECTOR.equals(this.collection) ? c(field) : this.javaType.getType().isAssignableFrom(field.getType());
    }
}
