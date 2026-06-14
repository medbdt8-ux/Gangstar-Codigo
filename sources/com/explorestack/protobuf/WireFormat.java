package com.explorestack.protobuf;

/* JADX INFO: loaded from: classes4.dex */
public final class WireFormat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f14517a = a(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f14518b = a(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f14519c = a(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f14520d = a(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static class FieldType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final FieldType f14521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final FieldType f14522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final FieldType f14523c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final FieldType f14524e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final FieldType f14525f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final FieldType f14526g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final FieldType f14527h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final FieldType f14528i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final FieldType f14529j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final FieldType f14530k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final FieldType f14531l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final FieldType f14532m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final FieldType f14533n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final FieldType f14534o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final FieldType f14535p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final FieldType f14536q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final FieldType f14537r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final FieldType f14538s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ FieldType[] f14539t;
        private final JavaType javaType;
        private final int wireType;

        static {
            FieldType fieldType = new FieldType("DOUBLE", 0, JavaType.DOUBLE, 1);
            f14521a = fieldType;
            FieldType fieldType2 = new FieldType("FLOAT", 1, JavaType.FLOAT, 5);
            f14522b = fieldType2;
            JavaType javaType = JavaType.LONG;
            FieldType fieldType3 = new FieldType("INT64", 2, javaType, 0);
            f14523c = fieldType3;
            FieldType fieldType4 = new FieldType("UINT64", 3, javaType, 0);
            f14524e = fieldType4;
            JavaType javaType2 = JavaType.INT;
            FieldType fieldType5 = new FieldType("INT32", 4, javaType2, 0);
            f14525f = fieldType5;
            FieldType fieldType6 = new FieldType("FIXED64", 5, javaType, 1);
            f14526g = fieldType6;
            FieldType fieldType7 = new FieldType("FIXED32", 6, javaType2, 5);
            f14527h = fieldType7;
            FieldType fieldType8 = new FieldType("BOOL", 7, JavaType.BOOLEAN, 0);
            f14528i = fieldType8;
            FieldType fieldType9 = new FieldType("STRING", 8, JavaType.STRING, 2) { // from class: com.explorestack.protobuf.WireFormat.FieldType.1
                {
                    a aVar = null;
                }

                @Override // com.explorestack.protobuf.WireFormat.FieldType
                public boolean isPackable() {
                    return false;
                }
            };
            f14529j = fieldType9;
            JavaType javaType3 = JavaType.MESSAGE;
            FieldType fieldType10 = new FieldType("GROUP", 9, javaType3, 3) { // from class: com.explorestack.protobuf.WireFormat.FieldType.2
                {
                    a aVar = null;
                }

                @Override // com.explorestack.protobuf.WireFormat.FieldType
                public boolean isPackable() {
                    return false;
                }
            };
            f14530k = fieldType10;
            int i10 = 2;
            FieldType fieldType11 = new FieldType("MESSAGE", 10, javaType3, i10) { // from class: com.explorestack.protobuf.WireFormat.FieldType.3
                {
                    a aVar = null;
                }

                @Override // com.explorestack.protobuf.WireFormat.FieldType
                public boolean isPackable() {
                    return false;
                }
            };
            f14531l = fieldType11;
            FieldType fieldType12 = new FieldType("BYTES", 11, JavaType.BYTE_STRING, i10) { // from class: com.explorestack.protobuf.WireFormat.FieldType.4
                {
                    a aVar = null;
                }

                @Override // com.explorestack.protobuf.WireFormat.FieldType
                public boolean isPackable() {
                    return false;
                }
            };
            f14532m = fieldType12;
            FieldType fieldType13 = new FieldType("UINT32", 12, javaType2, 0);
            f14533n = fieldType13;
            FieldType fieldType14 = new FieldType("ENUM", 13, JavaType.ENUM, 0);
            f14534o = fieldType14;
            FieldType fieldType15 = new FieldType("SFIXED32", 14, javaType2, 5);
            f14535p = fieldType15;
            FieldType fieldType16 = new FieldType("SFIXED64", 15, javaType, 1);
            f14536q = fieldType16;
            FieldType fieldType17 = new FieldType("SINT32", 16, javaType2, 0);
            f14537r = fieldType17;
            FieldType fieldType18 = new FieldType("SINT64", 17, javaType, 0);
            f14538s = fieldType18;
            f14539t = new FieldType[]{fieldType, fieldType2, fieldType3, fieldType4, fieldType5, fieldType6, fieldType7, fieldType8, fieldType9, fieldType10, fieldType11, fieldType12, fieldType13, fieldType14, fieldType15, fieldType16, fieldType17, fieldType18};
        }

        /* synthetic */ FieldType(String str, int i10, JavaType javaType, int i11, a aVar) {
            this(str, i10, javaType, i11);
        }

        public static FieldType valueOf(String str) {
            return (FieldType) java.lang.Enum.valueOf(FieldType.class, str);
        }

        public static FieldType[] values() {
            return (FieldType[]) f14539t.clone();
        }

        public JavaType getJavaType() {
            return this.javaType;
        }

        public int getWireType() {
            return this.wireType;
        }

        public boolean isPackable() {
            return true;
        }

        private FieldType(String str, int i10, JavaType javaType, int i11) {
            this.javaType = javaType;
            this.wireType = i11;
        }
    }

    public enum JavaType {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(ByteString.EMPTY),
        ENUM(null),
        MESSAGE(null);

        private final Object defaultDefault;

        JavaType(Object obj) {
            this.defaultDefault = obj;
        }
    }

    enum Utf8Validation {
        LOOSE { // from class: com.explorestack.protobuf.WireFormat.Utf8Validation.1
            @Override // com.explorestack.protobuf.WireFormat.Utf8Validation
            Object a(CodedInputStream codedInputStream) {
                return codedInputStream.readString();
            }
        },
        STRICT { // from class: com.explorestack.protobuf.WireFormat.Utf8Validation.2
            @Override // com.explorestack.protobuf.WireFormat.Utf8Validation
            Object a(CodedInputStream codedInputStream) {
                return codedInputStream.readStringRequireUtf8();
            }
        },
        LAZY { // from class: com.explorestack.protobuf.WireFormat.Utf8Validation.3
            @Override // com.explorestack.protobuf.WireFormat.Utf8Validation
            Object a(CodedInputStream codedInputStream) {
                return codedInputStream.readBytes();
            }
        };

        abstract Object a(CodedInputStream codedInputStream);

        /* synthetic */ Utf8Validation(a aVar) {
            this();
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14554a;

        static {
            int[] iArr = new int[FieldType.values().length];
            f14554a = iArr;
            try {
                iArr[FieldType.f14521a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14554a[FieldType.f14522b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14554a[FieldType.f14523c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14554a[FieldType.f14524e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14554a[FieldType.f14525f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14554a[FieldType.f14526g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14554a[FieldType.f14527h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14554a[FieldType.f14528i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14554a[FieldType.f14532m.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14554a[FieldType.f14533n.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14554a[FieldType.f14535p.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14554a[FieldType.f14536q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14554a[FieldType.f14537r.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14554a[FieldType.f14538s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14554a[FieldType.f14529j.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14554a[FieldType.f14530k.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14554a[FieldType.f14531l.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14554a[FieldType.f14534o.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    static int a(int i10, int i11) {
        return (i10 << 3) | i11;
    }

    static Object b(CodedInputStream codedInputStream, FieldType fieldType, Utf8Validation utf8Validation) {
        switch (a.f14554a[fieldType.ordinal()]) {
            case 1:
                return Double.valueOf(codedInputStream.readDouble());
            case 2:
                return Float.valueOf(codedInputStream.readFloat());
            case 3:
                return Long.valueOf(codedInputStream.readInt64());
            case 4:
                return Long.valueOf(codedInputStream.readUInt64());
            case 5:
                return Integer.valueOf(codedInputStream.readInt32());
            case 6:
                return Long.valueOf(codedInputStream.readFixed64());
            case 7:
                return Integer.valueOf(codedInputStream.readFixed32());
            case 8:
                return Boolean.valueOf(codedInputStream.readBool());
            case 9:
                return codedInputStream.readBytes();
            case 10:
                return Integer.valueOf(codedInputStream.readUInt32());
            case 11:
                return Integer.valueOf(codedInputStream.readSFixed32());
            case 12:
                return Long.valueOf(codedInputStream.readSFixed64());
            case 13:
                return Integer.valueOf(codedInputStream.readSInt32());
            case 14:
                return Long.valueOf(codedInputStream.readSInt64());
            case 15:
                return utf8Validation.a(codedInputStream);
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int getTagFieldNumber(int i10) {
        return i10 >>> 3;
    }

    public static int getTagWireType(int i10) {
        return i10 & 7;
    }
}
