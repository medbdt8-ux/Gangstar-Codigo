package com.explorestack.protobuf;

import com.explorestack.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
final class FieldInfo implements Comparable<FieldInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final java.lang.reflect.Field f14043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FieldType f14044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f14045c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f14046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final java.lang.reflect.Field f14047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f14048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f14049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f14050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final y0 f14051j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final java.lang.reflect.Field f14052k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Class f14053l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f14054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Internal.e f14055n;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14056a;

        static {
            int[] iArr = new int[FieldType.values().length];
            f14056a = iArr;
            try {
                iArr[FieldType.f14098k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14056a[FieldType.f14106s.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14056a[FieldType.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14056a[FieldType.Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private java.lang.reflect.Field f14057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private FieldType f14058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private java.lang.reflect.Field f14060d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f14061e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f14062f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f14063g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private y0 f14064h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Class f14065i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f14066j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Internal.e f14067k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private java.lang.reflect.Field f14068l;

        /* synthetic */ b(a aVar) {
            this();
        }

        public FieldInfo build() {
            y0 y0Var = this.f14064h;
            if (y0Var != null) {
                return FieldInfo.forOneofMemberField(this.f14059c, this.f14058b, y0Var, this.f14065i, this.f14063g, this.f14067k);
            }
            Object obj = this.f14066j;
            if (obj != null) {
                return FieldInfo.forMapField(this.f14057a, this.f14059c, obj, this.f14067k);
            }
            java.lang.reflect.Field field = this.f14060d;
            if (field != null) {
                return this.f14062f ? FieldInfo.forProto2RequiredField(this.f14057a, this.f14059c, this.f14058b, field, this.f14061e, this.f14063g, this.f14067k) : FieldInfo.forProto2OptionalField(this.f14057a, this.f14059c, this.f14058b, field, this.f14061e, this.f14063g, this.f14067k);
            }
            Internal.e eVar = this.f14067k;
            if (eVar != null) {
                java.lang.reflect.Field field2 = this.f14068l;
                return field2 == null ? FieldInfo.forFieldWithEnumVerifier(this.f14057a, this.f14059c, this.f14058b, eVar) : FieldInfo.forPackedFieldWithEnumVerifier(this.f14057a, this.f14059c, this.f14058b, eVar, field2);
            }
            java.lang.reflect.Field field3 = this.f14068l;
            return field3 == null ? FieldInfo.forField(this.f14057a, this.f14059c, this.f14058b, this.f14063g) : FieldInfo.forPackedField(this.f14057a, this.f14059c, this.f14058b, field3);
        }

        public b withCachedSizeField(java.lang.reflect.Field field) {
            this.f14068l = field;
            return this;
        }

        public b withEnforceUtf8(boolean z10) {
            this.f14063g = z10;
            return this;
        }

        public b withEnumVerifier(Internal.e eVar) {
            this.f14067k = eVar;
            return this;
        }

        public b withField(java.lang.reflect.Field field) {
            if (this.f14064h != null) {
                throw new IllegalStateException("Cannot set field when building a oneof.");
            }
            this.f14057a = field;
            return this;
        }

        public b withFieldNumber(int i10) {
            this.f14059c = i10;
            return this;
        }

        public b withMapDefaultEntry(Object obj) {
            this.f14066j = obj;
            return this;
        }

        public b withOneof(y0 y0Var, Class<?> cls) {
            if (this.f14057a != null || this.f14060d != null) {
                throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
            }
            this.f14064h = y0Var;
            this.f14065i = cls;
            return this;
        }

        public b withPresence(java.lang.reflect.Field field, int i10) {
            this.f14060d = (java.lang.reflect.Field) Internal.b(field, "presenceField");
            this.f14061e = i10;
            return this;
        }

        public b withRequired(boolean z10) {
            this.f14062f = z10;
            return this;
        }

        public b withType(FieldType fieldType) {
            this.f14058b = fieldType;
            return this;
        }

        private b() {
        }
    }

    private FieldInfo(java.lang.reflect.Field field, int i10, FieldType fieldType, Class cls, java.lang.reflect.Field field2, int i11, boolean z10, boolean z11, y0 y0Var, Class cls2, Object obj, Internal.e eVar, java.lang.reflect.Field field3) {
        this.f14043a = field;
        this.f14044b = fieldType;
        this.f14045c = cls;
        this.f14046e = i10;
        this.f14047f = field2;
        this.f14048g = i11;
        this.f14049h = z10;
        this.f14050i = z11;
        this.f14051j = y0Var;
        this.f14053l = cls2;
        this.f14054m = obj;
        this.f14055n = eVar;
        this.f14052k = field3;
    }

    private static void a(int i10) {
        if (i10 > 0) {
            return;
        }
        throw new IllegalArgumentException("fieldNumber must be positive: " + i10);
    }

    private static boolean b(int i10) {
        return i10 != 0 && (i10 & (i10 + (-1))) == 0;
    }

    public static FieldInfo forField(java.lang.reflect.Field field, int i10, FieldType fieldType, boolean z10) {
        a(i10);
        Internal.b(field, "field");
        Internal.b(fieldType, "fieldType");
        if (fieldType == FieldType.C || fieldType == FieldType.Y) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new FieldInfo(field, i10, fieldType, null, null, 0, false, z10, null, null, null, null, null);
    }

    public static FieldInfo forFieldWithEnumVerifier(java.lang.reflect.Field field, int i10, FieldType fieldType, Internal.e eVar) {
        a(i10);
        Internal.b(field, "field");
        return new FieldInfo(field, i10, fieldType, null, null, 0, false, false, null, null, null, eVar, null);
    }

    public static FieldInfo forMapField(java.lang.reflect.Field field, int i10, Object obj, Internal.e eVar) {
        Internal.b(obj, "mapDefaultEntry");
        a(i10);
        Internal.b(field, "field");
        return new FieldInfo(field, i10, FieldType.Z, null, null, 0, false, true, null, null, obj, eVar, null);
    }

    public static FieldInfo forOneofMemberField(int i10, FieldType fieldType, y0 y0Var, Class<?> cls, boolean z10, Internal.e eVar) {
        a(i10);
        Internal.b(fieldType, "fieldType");
        Internal.b(y0Var, "oneof");
        Internal.b(cls, "oneofStoredType");
        if (fieldType.isScalar()) {
            return new FieldInfo(null, i10, fieldType, null, null, 0, false, z10, y0Var, cls, null, eVar, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i10 + " is of type " + fieldType);
    }

    public static FieldInfo forPackedField(java.lang.reflect.Field field, int i10, FieldType fieldType, java.lang.reflect.Field field2) {
        a(i10);
        Internal.b(field, "field");
        Internal.b(fieldType, "fieldType");
        if (fieldType == FieldType.C || fieldType == FieldType.Y) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new FieldInfo(field, i10, fieldType, null, null, 0, false, false, null, null, null, null, field2);
    }

    public static FieldInfo forPackedFieldWithEnumVerifier(java.lang.reflect.Field field, int i10, FieldType fieldType, Internal.e eVar, java.lang.reflect.Field field2) {
        a(i10);
        Internal.b(field, "field");
        return new FieldInfo(field, i10, fieldType, null, null, 0, false, false, null, null, null, eVar, field2);
    }

    public static FieldInfo forProto2OptionalField(java.lang.reflect.Field field, int i10, FieldType fieldType, java.lang.reflect.Field field2, int i11, boolean z10, Internal.e eVar) {
        a(i10);
        Internal.b(field, "field");
        Internal.b(fieldType, "fieldType");
        Internal.b(field2, "presenceField");
        if (field2 == null || b(i11)) {
            return new FieldInfo(field, i10, fieldType, null, field2, i11, false, z10, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i11);
    }

    public static FieldInfo forProto2RequiredField(java.lang.reflect.Field field, int i10, FieldType fieldType, java.lang.reflect.Field field2, int i11, boolean z10, Internal.e eVar) {
        a(i10);
        Internal.b(field, "field");
        Internal.b(fieldType, "fieldType");
        Internal.b(field2, "presenceField");
        if (field2 == null || b(i11)) {
            return new FieldInfo(field, i10, fieldType, null, field2, i11, true, z10, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i11);
    }

    public static FieldInfo forRepeatedMessageField(java.lang.reflect.Field field, int i10, FieldType fieldType, Class<?> cls) {
        a(i10);
        Internal.b(field, "field");
        Internal.b(fieldType, "fieldType");
        Internal.b(cls, "messageClass");
        return new FieldInfo(field, i10, fieldType, cls, null, 0, false, false, null, null, null, null, null);
    }

    public static b newBuilder() {
        return new b(null);
    }

    public java.lang.reflect.Field getCachedSizeField() {
        return this.f14052k;
    }

    public Internal.e getEnumVerifier() {
        return this.f14055n;
    }

    public java.lang.reflect.Field getField() {
        return this.f14043a;
    }

    public int getFieldNumber() {
        return this.f14046e;
    }

    public Class<?> getListElementType() {
        return this.f14045c;
    }

    public Object getMapDefaultEntry() {
        return this.f14054m;
    }

    public Class<?> getMessageFieldClass() {
        int i10 = a.f14056a[this.f14044b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            java.lang.reflect.Field field = this.f14043a;
            return field != null ? field.getType() : this.f14053l;
        }
        if (i10 == 3 || i10 == 4) {
            return this.f14045c;
        }
        return null;
    }

    public y0 getOneof() {
        return this.f14051j;
    }

    public Class<?> getOneofStoredType() {
        return this.f14053l;
    }

    public java.lang.reflect.Field getPresenceField() {
        return this.f14047f;
    }

    public int getPresenceMask() {
        return this.f14048g;
    }

    public FieldType getType() {
        return this.f14044b;
    }

    public boolean isEnforceUtf8() {
        return this.f14050i;
    }

    public boolean isRequired() {
        return this.f14049h;
    }

    @Override // java.lang.Comparable
    public int compareTo(FieldInfo fieldInfo) {
        return this.f14046e - fieldInfo.f14046e;
    }
}
