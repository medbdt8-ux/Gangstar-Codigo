package com.ironsource.mediationsdk.demandOnly;

import android.app.Activity;
import com.ironsource.InterfaceC3541j;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.q;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface h extends q {

    public static abstract class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f37971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f37972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f37973c;

        public a(@Nullable String str, @Nullable String str2, boolean z10) {
            this.f37971a = str;
            this.f37972b = str2;
            this.f37973c = z10;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.q
        @Nullable
        public abstract IronSourceError a();

        @Override // com.ironsource.mediationsdk.demandOnly.h
        @Nullable
        public String b() {
            return this.f37972b;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.h
        public boolean c() {
            return this.f37973c;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.h
        @Nullable
        public String e() {
            return this.f37971a;
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final String f37974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private final Activity f37975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        private final ISDemandOnlyBannerLayout f37976f;

        public /* synthetic */ b(String str, Activity activity, String str2, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str3, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
            this(str, activity, str2, iSDemandOnlyBannerLayout, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? false : z10);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.h.a, com.ironsource.mediationsdk.demandOnly.q
        @Nullable
        public IronSourceError a() {
            IronSourceError ironSourceErrorA = new q.a(this.f37974d).a(this);
            if (ironSourceErrorA != null) {
                return ironSourceErrorA;
            }
            return null;
        }

        @Nullable
        public final Activity f() {
            return this.f37975e;
        }

        @Nullable
        public final ISDemandOnlyBannerLayout g() {
            return this.f37976f;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String adFormat, @Nullable Activity activity, @Nullable String str, @Nullable ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, @Nullable String str2, boolean z10) {
            super(str, str2, z10);
            Intrinsics.checkNotNullParameter(adFormat, "adFormat");
            this.f37974d = adFormat;
            this.f37975e = activity;
            this.f37976f = iSDemandOnlyBannerLayout;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private String f37977a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private Activity f37978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private String f37979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f37980d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private String f37981e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        private ISDemandOnlyBannerLayout f37982f;

        @NotNull
        public final c a(@NotNull IronSource.a adFormat) {
            Intrinsics.checkNotNullParameter(adFormat, "adFormat");
            String string = adFormat.toString();
            Intrinsics.checkNotNullExpressionValue(string, "adFormat.toString()");
            this.f37977a = string;
            return this;
        }

        @NotNull
        public final c b(@Nullable String str) {
            this.f37979c = str;
            return this;
        }

        @NotNull
        public final c a(@Nullable Activity activity) {
            this.f37978b = activity;
            return this;
        }

        @NotNull
        public final d b() {
            return new d(this.f37977a, this.f37978b, this.f37979c, this.f37981e, this.f37980d);
        }

        @NotNull
        public final c a(@Nullable Activity activity, @Nullable Activity activity2) {
            if (activity == null) {
                activity = activity2;
            }
            this.f37978b = activity;
            return this;
        }

        @NotNull
        public final c a(boolean z10) {
            this.f37980d = z10;
            return this;
        }

        @NotNull
        public final c a(@Nullable String str) {
            this.f37981e = str;
            return this;
        }

        @NotNull
        public final c a(@Nullable ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout) {
            this.f37982f = iSDemandOnlyBannerLayout;
            return this;
        }

        @NotNull
        public final b a() {
            return new b(this.f37977a, this.f37978b, this.f37979c, this.f37982f, this.f37981e, this.f37980d);
        }
    }

    public static final class d extends a implements InterfaceC3541j {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final String f37983d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private final Activity f37984e;

        public /* synthetic */ d(String str, Activity activity, String str2, String str3, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
            this(str, activity, str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? false : z10);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.h.a, com.ironsource.mediationsdk.demandOnly.q
        @Nullable
        public IronSourceError a() {
            IronSourceError ironSourceErrorA = new q.b(this.f37983d).a(this);
            if (ironSourceErrorA != null) {
                return ironSourceErrorA;
            }
            return null;
        }

        @Override // com.ironsource.InterfaceC3541j
        @Nullable
        public Activity d() {
            return this.f37984e;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String adFormat, @Nullable Activity activity, @Nullable String str, @Nullable String str2, boolean z10) {
            super(str, str2, z10);
            Intrinsics.checkNotNullParameter(adFormat, "adFormat");
            this.f37983d = adFormat;
            this.f37984e = activity;
        }
    }

    @Nullable
    String b();

    boolean c();

    @Nullable
    String e();
}
