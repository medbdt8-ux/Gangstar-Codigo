package com.mbridge.msdk.config.component.common.express.operator.parts;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f40611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f40612b;

    private a(boolean z10, Object obj) {
        this.f40611a = z10;
        this.f40612b = obj;
    }

    public static a a(Object obj) {
        return new a(true, obj);
    }

    public static a c() {
        return new a(false, null);
    }

    public boolean b() {
        return this.f40611a;
    }

    public Object a() {
        Object obj = this.f40612b;
        return obj instanceof Boolean ? Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0) : obj instanceof Integer ? String.valueOf(obj) : obj;
    }
}
