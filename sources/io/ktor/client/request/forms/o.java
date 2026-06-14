package io.ktor.client.request.forms;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f69203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f69204b;

    public static final class a extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final oc.a f69205c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull byte[] headers, @NotNull oc.a provider, @Nullable Long l10) {
            super(headers, l10, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.f69205c = provider;
        }

        @NotNull
        public final oc.a getProvider() {
            return this.f69205c;
        }
    }

    public static final class b extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final oc.a f69206c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull byte[] headers, @NotNull oc.a provider, @Nullable Long l10) {
            super(headers, l10, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.f69206c = provider;
        }

        @NotNull
        public final oc.a getProvider() {
            return this.f69206c;
        }
    }

    public /* synthetic */ o(byte[] bArr, Long l10, kotlin.jvm.internal.l lVar) {
        this(bArr, l10);
    }

    @NotNull
    public final byte[] getHeaders() {
        return this.f69203a;
    }

    @Nullable
    public final Long getSize() {
        return this.f69204b;
    }

    private o(byte[] bArr, Long l10) {
        this.f69203a = bArr;
        this.f69204b = l10;
    }
}
