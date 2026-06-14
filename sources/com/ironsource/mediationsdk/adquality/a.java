package com.ironsource.mediationsdk.adquality;

import com.ironsource.C3433c9;
import com.ironsource.EnumC3573ke;
import com.ironsource.N6;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f37797a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static EnumC0451a f37798b = EnumC0451a.DONT_INITIALIZE;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.adquality.a$a, reason: collision with other inner class name */
    public enum EnumC0451a {
        DONT_INITIALIZE(0),
        LEVELPLAY_ONLY(1),
        ALL_MEDIATIONS(2),
        OTHER_ONLY(3);


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0452a f37799b = new C0452a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37805a;

        /* JADX INFO: renamed from: com.ironsource.mediationsdk.adquality.a$a$a, reason: collision with other inner class name */
        public static final class C0452a {
            public /* synthetic */ C0452a(l lVar) {
                this();
            }

            @NotNull
            public final EnumC0451a a(int i10) {
                EnumC0451a enumC0451a;
                EnumC0451a[] enumC0451aArrValues = EnumC0451a.values();
                int length = enumC0451aArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        enumC0451a = null;
                        break;
                    }
                    enumC0451a = enumC0451aArrValues[i11];
                    if (enumC0451a.b() == i10) {
                        break;
                    }
                    i11++;
                }
                return enumC0451a == null ? EnumC0451a.DONT_INITIALIZE : enumC0451a;
            }

            private C0452a() {
            }
        }

        EnumC0451a(int i10) {
            this.f37805a = i10;
        }

        public final int b() {
            return this.f37805a;
        }
    }

    public static final class b {
        public /* synthetic */ b(l lVar) {
            this();
        }

        @NotNull
        public final EnumC0451a a() {
            return a.f37798b;
        }

        private b() {
        }

        public final void a(@NotNull EnumC0451a enumC0451a) {
            Intrinsics.checkNotNullParameter(enumC0451a, "<set-?>");
            a.f37798b = enumC0451a;
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37806a;

        static {
            int[] iArr = new int[EnumC0451a.values().length];
            try {
                iArr[EnumC0451a.LEVELPLAY_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0451a.ALL_MEDIATIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0451a.OTHER_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37806a = iArr;
        }
    }

    public final boolean b() throws JSONException {
        EnumC3573ke enumC3573ke;
        JSONArray jSONArrayOptJSONArray = new C3433c9().a().optJSONArray(N6.f35398g0);
        if (jSONArrayOptJSONArray == null) {
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = jSONArrayOptJSONArray.getInt(i10);
            EnumC3573ke[] enumC3573keArrValues = EnumC3573ke.values();
            int length2 = enumC3573keArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length2) {
                    enumC3573ke = null;
                    break;
                }
                enumC3573ke = enumC3573keArrValues[i12];
                if (enumC3573ke.b() == i11) {
                    break;
                }
                i12++;
            }
            if (enumC3573ke != null) {
                linkedHashSet.add(enumC3573ke);
            }
        }
        int i13 = c.f37806a[f37798b.ordinal()];
        if (i13 == 1) {
            return linkedHashSet.contains(EnumC3573ke.LEVEL_PLAY_INIT);
        }
        if (i13 == 2) {
            return linkedHashSet.contains(EnumC3573ke.LEVEL_PLAY_INIT) || linkedHashSet.contains(EnumC3573ke.EXTERNAL_MEDIATION_INIT);
        }
        if (i13 != 3) {
            return false;
        }
        return linkedHashSet.contains(EnumC3573ke.EXTERNAL_MEDIATION_INIT);
    }

    public final void a(int i10) {
        f37798b = EnumC0451a.f37799b.a(i10);
    }
}
