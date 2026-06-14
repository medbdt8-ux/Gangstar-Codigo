package com.moloco.sdk.xenoss.sdkdevkit.android.core.services;

import androidx.compose.runtime.internal.StabilityInferred;
import com.fyber.inneractive.sdk.external.NativeAdContent;
import java.util.List;
import jc.c;
import kotlin.collections.b0;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a {

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0733a {

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$a, reason: collision with other inner class name */
        public static final class C0734a extends AbstractC0733a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0734a f52710a = new C0734a();

            public C0734a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$b */
        @StabilityInferred(parameters = 1)
        public static final class b extends AbstractC0733a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f52711a;

            public b(long j10) {
                super(null);
                this.f52711a = j10;
            }

            public final long a() {
                return this.f52711a;
            }

            public final long b() {
                return this.f52711a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.f52711a == ((b) obj).f52711a;
            }

            public int hashCode() {
                return Long.hashCode(this.f52711a);
            }

            @NotNull
            public String toString() {
                return "AppForeground(lastBgTimestamp=" + this.f52711a + ')';
            }

            @NotNull
            public final b a(long j10) {
                return new b(j10);
            }

            public static /* synthetic */ b a(b bVar, long j10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = bVar.f52711a;
                }
                return bVar.a(j10);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c */
        @StabilityInferred(parameters = 1)
        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final EnumC0735a f52712a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final f f52713b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final g f52714c;

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a, reason: collision with other inner class name */
            public static final class EnumC0735a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final EnumC0735a f52715a = new EnumC0735a("NONE", 0);

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final EnumC0735a f52716b = new EnumC0735a("CLOSE", 1);

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public static final EnumC0735a f52717c = new EnumC0735a("SKIP", 2);

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public static final EnumC0735a f52718e = new EnumC0735a("SKIP_DEC", 3);

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public static final EnumC0735a f52719f = new EnumC0735a("MUTE", 4);

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public static final EnumC0735a f52720g = new EnumC0735a("UNMUTE", 5);

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public static final EnumC0735a f52721h = new EnumC0735a(NativeAdContent.ViewTag.CTA, 6);

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public static final EnumC0735a f52722i = new EnumC0735a("REPLAY", 7);

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public static final EnumC0735a f52723j = new EnumC0735a("AD_BADGE", 8);

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public static final /* synthetic */ EnumC0735a[] f52724k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public static final /* synthetic */ kc.a f52725l;

                static {
                    EnumC0735a[] enumC0735aArrA = a();
                    f52724k = enumC0735aArrA;
                    f52725l = EnumEntriesKt.enumEntries(enumC0735aArrA);
                }

                public EnumC0735a(String str, int i10) {
                }

                public static final /* synthetic */ EnumC0735a[] a() {
                    return new EnumC0735a[]{f52715a, f52716b, f52717c, f52718e, f52719f, f52720g, f52721h, f52722i, f52723j};
                }

                @NotNull
                public static kc.a b() {
                    return f52725l;
                }

                public static EnumC0735a valueOf(String str) {
                    return (EnumC0735a) Enum.valueOf(EnumC0735a.class, str);
                }

                public static EnumC0735a[] values() {
                    return (EnumC0735a[]) f52724k.clone();
                }
            }

            public c(@NotNull EnumC0735a buttonType, @NotNull f position, @NotNull g size) {
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                Intrinsics.checkNotNullParameter(position, "position");
                Intrinsics.checkNotNullParameter(size, "size");
                this.f52712a = buttonType;
                this.f52713b = position;
                this.f52714c = size;
            }

            @NotNull
            public final EnumC0735a a() {
                return this.f52712a;
            }

            @NotNull
            public final f b() {
                return this.f52713b;
            }

            @NotNull
            public final g c() {
                return this.f52714c;
            }

            @NotNull
            public final EnumC0735a d() {
                return this.f52712a;
            }

            @NotNull
            public final f e() {
                return this.f52713b;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return this.f52712a == cVar.f52712a && Intrinsics.areEqual(this.f52713b, cVar.f52713b) && Intrinsics.areEqual(this.f52714c, cVar.f52714c);
            }

            @NotNull
            public final g f() {
                return this.f52714c;
            }

            public int hashCode() {
                return (((this.f52712a.hashCode() * 31) + this.f52713b.hashCode()) * 31) + this.f52714c.hashCode();
            }

            @NotNull
            public String toString() {
                return "Button(buttonType=" + this.f52712a + ", position=" + this.f52713b + ", size=" + this.f52714c + ')';
            }

            @NotNull
            public final c a(@NotNull EnumC0735a buttonType, @NotNull f position, @NotNull g size) {
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                Intrinsics.checkNotNullParameter(position, "position");
                Intrinsics.checkNotNullParameter(size, "size");
                return new c(buttonType, position, size);
            }

            public static /* synthetic */ c a(c cVar, EnumC0735a enumC0735a, f fVar, g gVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    enumC0735a = cVar.f52712a;
                }
                if ((i10 & 2) != 0) {
                    fVar = cVar.f52713b;
                }
                if ((i10 & 4) != 0) {
                    gVar = cVar.f52714c;
                }
                return cVar.a(enumC0735a, fVar, gVar);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$e */
        public static final class e extends AbstractC0733a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final e f52730a = new e();

            public e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$f */
        @StabilityInferred(parameters = 1)
        public static final class f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final float f52731a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final float f52732b;

            public f(float f10, float f11) {
                this.f52731a = f10;
                this.f52732b = f11;
            }

            public final float a() {
                return this.f52731a;
            }

            public final float b() {
                return this.f52732b;
            }

            public final float c() {
                return this.f52731a;
            }

            public final float d() {
                return this.f52732b;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof f)) {
                    return false;
                }
                f fVar = (f) obj;
                return Float.compare(this.f52731a, fVar.f52731a) == 0 && Float.compare(this.f52732b, fVar.f52732b) == 0;
            }

            public int hashCode() {
                return (Float.hashCode(this.f52731a) * 31) + Float.hashCode(this.f52732b);
            }

            @NotNull
            public String toString() {
                return "Position(topLeftXDp=" + this.f52731a + ", topLeftYDp=" + this.f52732b + ')';
            }

            @NotNull
            public final f a(float f10, float f11) {
                return new f(f10, f11);
            }

            public static /* synthetic */ f a(f fVar, float f10, float f11, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    f10 = fVar.f52731a;
                }
                if ((i10 & 2) != 0) {
                    f11 = fVar.f52732b;
                }
                return fVar.a(f10, f11);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$g */
        @StabilityInferred(parameters = 1)
        public static final class g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final float f52733a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final float f52734b;

            public g(float f10, float f11) {
                this.f52733a = f10;
                this.f52734b = f11;
            }

            public final float a() {
                return this.f52733a;
            }

            public final float b() {
                return this.f52734b;
            }

            public final float c() {
                return this.f52734b;
            }

            public final float d() {
                return this.f52733a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar = (g) obj;
                return Float.compare(this.f52733a, gVar.f52733a) == 0 && Float.compare(this.f52734b, gVar.f52734b) == 0;
            }

            public int hashCode() {
                return (Float.hashCode(this.f52733a) * 31) + Float.hashCode(this.f52734b);
            }

            @NotNull
            public String toString() {
                return "Size(widthDp=" + this.f52733a + ", heightDp=" + this.f52734b + ')';
            }

            @NotNull
            public final g a(float f10, float f11) {
                return new g(f10, f11);
            }

            public static /* synthetic */ g a(g gVar, float f10, float f11, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    f10 = gVar.f52733a;
                }
                if ((i10 & 2) != 0) {
                    f11 = gVar.f52734b;
                }
                return gVar.a(f10, f11);
            }
        }

        public /* synthetic */ AbstractC0733a(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$d */
        public static final class d extends AbstractC0733a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final f f52726a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final f f52727b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final g f52728c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final List f52729d;

            public /* synthetic */ d(f fVar, f fVar2, g gVar, List list, int i10, l lVar) {
                this(fVar, (i10 & 2) != 0 ? null : fVar2, (i10 & 4) != 0 ? null : gVar, (i10 & 8) != 0 ? b0.emptyList() : list);
            }

            @NotNull
            public final List<c> a() {
                return this.f52729d;
            }

            @NotNull
            public final f b() {
                return this.f52726a;
            }

            @Nullable
            public final f c() {
                return this.f52727b;
            }

            @Nullable
            public final g d() {
                return this.f52728c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull f clickPosition, @Nullable f fVar, @Nullable g gVar, @NotNull List<c> buttonLayout) {
                super(null);
                Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
                Intrinsics.checkNotNullParameter(buttonLayout, "buttonLayout");
                this.f52726a = clickPosition;
                this.f52727b = fVar;
                this.f52728c = gVar;
                this.f52729d = buttonLayout;
            }
        }

        public AbstractC0733a() {
        }
    }

    @Nullable
    Object a(long j10, @NotNull AbstractC0733a abstractC0733a, @NotNull String str, @NotNull c<? super String> cVar);
}
