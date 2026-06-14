package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.i.ho;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class hq {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private ho f2365;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private c f2366;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<Field> f2367;

    class c {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private ho f2369;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private int f2370;

        private c() {
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final void m6891(ho hoVar) {
            this.f2369 = hoVar;
            this.f2370 = hoVar.m6864();
        }

        /* JADX INFO: renamed from: ｋ */
        public boolean mo6890(Field field) {
            if (this.f2369 == null || (field.getModifiers() & this.f2369.m6879()) != this.f2369.m6879() || (field.getModifiers() & this.f2369.m6878()) != 0 || this.f2369.m6861().contains(field.getType())) {
                return false;
            }
            if (this.f2369.m6862() ? field.getType().equals(this.f2369.m6863()) : this.f2369.m6863().isAssignableFrom(field.getType())) {
                int i10 = this.f2370;
                if (i10 == 0) {
                    return true;
                }
                this.f2370 = i10 - 1;
            }
            return false;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final ho m6892() {
            return this.f2369;
        }

        /* synthetic */ c(hq hqVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static ho.a m6881() {
        return new ho.a();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Field m6888(Class cls, final String str) {
        c cVar = new c(this) { // from class: com.ironsource.adqualitysdk.sdk.i.hq.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.hq.c
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final boolean mo6890(Field field) {
                return field.getType().getName().toLowerCase().startsWith(str.toLowerCase());
            }
        };
        synchronized (hq.class) {
            try {
                if (this.f2367 == null) {
                    this.f2367 = new ArrayList();
                }
                this.f2367.clear();
                m6883(cls, cVar, this.f2367);
                if (this.f2367.isEmpty()) {
                    return null;
                }
                return this.f2367.get(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final List<Field> m6889(Class cls, ho hoVar) {
        ArrayList arrayList = new ArrayList();
        m6885(cls, hoVar, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Field[] m6882(Class cls, ho hoVar) {
        if (hoVar != null && hoVar.m6880()) {
            return m6884(cls, hoVar.m6880(), hoVar.m6877(), null);
        }
        try {
            return cls.getDeclaredFields();
        } catch (Error unused) {
            return cls.getFields();
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m6885(Class cls, ho hoVar, List<Field> list) {
        synchronized (hq.class) {
            try {
                if (this.f2366 == null) {
                    this.f2366 = new c(this);
                }
                this.f2366.m6891(hoVar);
                m6883(cls, this.f2366, list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final <T> Field m6887(Class cls, Class<T> cls2) {
        Field fieldM6886;
        synchronized (jy.class) {
            try {
                if (this.f2365 == null) {
                    this.f2365 = new ho();
                }
                this.f2365.m6865(cls2);
                fieldM6886 = m6886(cls, this.f2365);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fieldM6886;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Field m6886(Class cls, ho hoVar) {
        synchronized (jy.class) {
            try {
                if (this.f2367 == null) {
                    this.f2367 = new ArrayList();
                }
                this.f2367.clear();
                m6885(cls, hoVar, this.f2367);
                if (this.f2367.isEmpty()) {
                    return null;
                }
                return this.f2367.get(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Field[] m6884(Class cls, boolean z10, int i10, List<String> list) {
        while (cls != null && !kd.m7469(cls, list)) {
            cls = cls.getSuperclass();
        }
        Field[] fieldArrM7466 = new Field[0];
        if (cls != null) {
            Field[] declaredFields = new Field[0];
            Field[] fields = new Field[0];
            try {
                declaredFields = cls.getDeclaredFields();
            } catch (Error unused) {
            }
            try {
                fields = cls.getFields();
            } catch (Error unused2) {
            }
            fieldArrM7466 = kd.m7466(declaredFields, fields);
            if (!z10) {
                return fieldArrM7466;
            }
            Class superclass = cls.getSuperclass();
            for (int i11 = 0; superclass != null && i11 != i10; i11++) {
                try {
                    fieldArrM7466 = kd.m7466(fieldArrM7466, superclass.getDeclaredFields());
                } catch (Error unused3) {
                }
                try {
                    fieldArrM7466 = kd.m7466(fieldArrM7466, superclass.getFields());
                } catch (Error unused4) {
                }
                superclass = superclass.getSuperclass();
            }
        }
        return fieldArrM7466;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m6883(Class cls, c cVar, List<Field> list) {
        for (Field field : m6882(cls, cVar.m6892())) {
            if (cVar.mo6890(field)) {
                field.setAccessible(true);
                list.add(field);
            }
        }
    }
}
