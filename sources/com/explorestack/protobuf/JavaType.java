package com.explorestack.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class JavaType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JavaType f14317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JavaType f14318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JavaType f14319c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JavaType f14320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JavaType f14321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JavaType f14322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final JavaType f14323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final JavaType f14324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final JavaType f14325j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final JavaType f14326k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ JavaType[] f14327l;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        JavaType javaType = new JavaType("VOID", 0, Void.class, Void.class, null);
        f14317a = javaType;
        Class cls = Integer.TYPE;
        JavaType javaType2 = new JavaType("INT", 1, cls, Integer.class, 0);
        f14318b = javaType2;
        JavaType javaType3 = new JavaType("LONG", 2, Long.TYPE, Long.class, 0L);
        f14319c = javaType3;
        JavaType javaType4 = new JavaType("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f14320e = javaType4;
        JavaType javaType5 = new JavaType("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f14321f = javaType5;
        JavaType javaType6 = new JavaType("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f14322g = javaType6;
        JavaType javaType7 = new JavaType("STRING", 6, String.class, String.class, "");
        f14323h = javaType7;
        JavaType javaType8 = new JavaType("BYTE_STRING", 7, ByteString.class, ByteString.class, ByteString.EMPTY);
        f14324i = javaType8;
        JavaType javaType9 = new JavaType("ENUM", 8, cls, Integer.class, null);
        f14325j = javaType9;
        JavaType javaType10 = new JavaType("MESSAGE", 9, Object.class, Object.class, null);
        f14326k = javaType10;
        f14327l = new JavaType[]{javaType, javaType2, javaType3, javaType4, javaType5, javaType6, javaType7, javaType8, javaType9, javaType10};
    }

    private JavaType(String str, int i10, Class cls, Class cls2, Object obj) {
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = obj;
    }

    public static JavaType valueOf(String str) {
        return (JavaType) java.lang.Enum.valueOf(JavaType.class, str);
    }

    public static JavaType[] values() {
        return (JavaType[]) f14327l.clone();
    }

    public Class<?> getBoxedType() {
        return this.boxedType;
    }

    public Object getDefaultDefault() {
        return this.defaultDefault;
    }

    public Class<?> getType() {
        return this.type;
    }

    public boolean isValidType(Class<?> cls) {
        return this.type.isAssignableFrom(cls);
    }
}
