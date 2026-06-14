package com.moloco.sdk.internal.publisher.nativead.model;

import android.net.Uri;
import com.moloco.sdk.internal.publisher.nativead.model.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a.AbstractC0608a f48799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f48800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f48801c;

    public static final class a extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f48802d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull a.AbstractC0608a.C0609a originAsset) {
            super(originAsset, null);
            Intrinsics.checkNotNullParameter(originAsset, "originAsset");
            this.f48802d = originAsset.e();
        }

        @NotNull
        public final String d() {
            return this.f48802d;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.model.b$b, reason: collision with other inner class name */
    public static final class C0610b extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uri f48803d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0610b(@NotNull a.AbstractC0608a.b originAsset, @NotNull Uri precachedAssetUri) {
            super(originAsset, null);
            Intrinsics.checkNotNullParameter(originAsset, "originAsset");
            Intrinsics.checkNotNullParameter(precachedAssetUri, "precachedAssetUri");
            this.f48803d = precachedAssetUri;
        }

        @NotNull
        public final Uri d() {
            return this.f48803d;
        }
    }

    public static final class c extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f48804d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull a.AbstractC0608a.c originAsset) {
            super(originAsset, null);
            Intrinsics.checkNotNullParameter(originAsset, "originAsset");
            this.f48804d = originAsset.d();
        }

        @NotNull
        public final String d() {
            return this.f48804d;
        }
    }

    public static final class d extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a f48805d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull a.AbstractC0608a.d originAsset, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a vastAd) {
            super(originAsset, null);
            Intrinsics.checkNotNullParameter(originAsset, "originAsset");
            Intrinsics.checkNotNullParameter(vastAd, "vastAd");
            this.f48805d = vastAd;
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a d() {
            return this.f48805d;
        }
    }

    public /* synthetic */ b(a.AbstractC0608a abstractC0608a, l lVar) {
        this(abstractC0608a);
    }

    public final int a() {
        return this.f48800b;
    }

    @NotNull
    public final a.AbstractC0608a b() {
        return this.f48799a;
    }

    public final boolean c() {
        return this.f48801c;
    }

    public b(a.AbstractC0608a abstractC0608a) {
        this.f48799a = abstractC0608a;
        this.f48800b = abstractC0608a.a();
        this.f48801c = abstractC0608a.b();
    }
}
