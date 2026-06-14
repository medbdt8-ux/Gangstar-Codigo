package com.moloco.sdk.internal.publisher.nativead.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f48776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f48777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f48778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f48779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f48780f;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.model.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0608a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f48781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f48782b;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.model.a$a$a, reason: collision with other inner class name */
        public static final class C0609a extends AbstractC0608a {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Integer f48783c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final Integer f48784d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final String f48785e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0609a(int i10, boolean z10, @Nullable Integer num, @Nullable Integer num2, @NotNull String value) {
                super(i10, z10, null);
                Intrinsics.checkNotNullParameter(value, "value");
                this.f48783c = num;
                this.f48784d = num2;
                this.f48785e = value;
            }

            @Nullable
            public final Integer c() {
                return this.f48784d;
            }

            @Nullable
            public final Integer d() {
                return this.f48783c;
            }

            @NotNull
            public final String e() {
                return this.f48785e;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.model.a$a$b */
        public static final class b extends AbstractC0608a {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Integer f48786c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f48787d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final Integer f48788e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Integer f48789f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10, boolean z10, @Nullable Integer num, @NotNull String url, @Nullable Integer num2, @Nullable Integer num3) {
                super(i10, z10, null);
                Intrinsics.checkNotNullParameter(url, "url");
                this.f48786c = num;
                this.f48787d = url;
                this.f48788e = num2;
                this.f48789f = num3;
            }

            @Nullable
            public final Integer c() {
                return this.f48789f;
            }

            @Nullable
            public final Integer d() {
                return this.f48786c;
            }

            @NotNull
            public final String e() {
                return this.f48787d;
            }

            @Nullable
            public final Integer f() {
                return this.f48788e;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.model.a$a$c */
        public static final class c extends AbstractC0608a {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f48790c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final Integer f48791d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10, boolean z10, @NotNull String text, @Nullable Integer num) {
                super(i10, z10, null);
                Intrinsics.checkNotNullParameter(text, "text");
                this.f48790c = text;
                this.f48791d = num;
            }

            @Nullable
            public final Integer c() {
                return this.f48791d;
            }

            @NotNull
            public final String d() {
                return this.f48790c;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.model.a$a$d */
        public static final class d extends AbstractC0608a {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f48792c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(int i10, boolean z10, @NotNull String vastTag) {
                super(i10, z10, null);
                Intrinsics.checkNotNullParameter(vastTag, "vastTag");
                this.f48792c = vastTag;
            }

            @NotNull
            public final String c() {
                return this.f48792c;
            }
        }

        public /* synthetic */ AbstractC0608a(int i10, boolean z10, l lVar) {
            this(i10, z10);
        }

        public final int a() {
            return this.f48781a;
        }

        public final boolean b() {
            return this.f48782b;
        }

        public AbstractC0608a(int i10, boolean z10) {
            this.f48781a = i10;
            this.f48782b = z10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f48793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f48794b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f48795c;

        public b(int i10, int i11, @Nullable String str) {
            this.f48793a = i10;
            this.f48794b = i11;
            this.f48795c = str;
        }

        public final int a() {
            return this.f48793a;
        }

        public final int b() {
            return this.f48794b;
        }

        @Nullable
        public final String c() {
            return this.f48795c;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f48797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f48798c;

        public c(@NotNull String url, @NotNull List<String> clickTrackerUrls, @Nullable String str) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(clickTrackerUrls, "clickTrackerUrls");
            this.f48796a = url;
            this.f48797b = clickTrackerUrls;
            this.f48798c = str;
        }

        @NotNull
        public final List<String> a() {
            return this.f48797b;
        }

        @Nullable
        public final String b() {
            return this.f48798c;
        }

        @NotNull
        public final String c() {
            return this.f48796a;
        }
    }

    public a(@Nullable String str, @NotNull List<? extends AbstractC0608a> assets, @Nullable c cVar, @NotNull List<String> impressionTrackerUrls, @NotNull List<b> eventTrackers, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(impressionTrackerUrls, "impressionTrackerUrls");
        Intrinsics.checkNotNullParameter(eventTrackers, "eventTrackers");
        this.f48775a = str;
        this.f48776b = assets;
        this.f48777c = cVar;
        this.f48778d = impressionTrackerUrls;
        this.f48779e = eventTrackers;
        this.f48780f = str2;
    }

    @NotNull
    public final List<AbstractC0608a> a() {
        return this.f48776b;
    }

    @NotNull
    public final List<b> b() {
        return this.f48779e;
    }

    @NotNull
    public final List<String> c() {
        return this.f48778d;
    }

    @Nullable
    public final c d() {
        return this.f48777c;
    }

    @Nullable
    public final String e() {
        return this.f48780f;
    }

    @Nullable
    public final String f() {
        return this.f48775a;
    }
}
