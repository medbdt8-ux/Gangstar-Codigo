package io.ktor.client.statement;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpResponseContainer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ua.a f69212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f69213b;

    public HttpResponseContainer(@NotNull ua.a expectedType, @NotNull Object response) {
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        Intrinsics.checkNotNullParameter(response, "response");
        this.f69212a = expectedType;
        this.f69213b = response;
    }

    public static /* synthetic */ HttpResponseContainer copy$default(HttpResponseContainer httpResponseContainer, ua.a aVar, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            aVar = httpResponseContainer.f69212a;
        }
        if ((i10 & 2) != 0) {
            obj = httpResponseContainer.f69213b;
        }
        return httpResponseContainer.copy(aVar, obj);
    }

    @NotNull
    public final ua.a component1() {
        return this.f69212a;
    }

    @NotNull
    public final Object component2() {
        return this.f69213b;
    }

    @NotNull
    public final HttpResponseContainer copy(@NotNull ua.a expectedType, @NotNull Object response) {
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        Intrinsics.checkNotNullParameter(response, "response");
        return new HttpResponseContainer(expectedType, response);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpResponseContainer)) {
            return false;
        }
        HttpResponseContainer httpResponseContainer = (HttpResponseContainer) obj;
        return Intrinsics.areEqual(this.f69212a, httpResponseContainer.f69212a) && Intrinsics.areEqual(this.f69213b, httpResponseContainer.f69213b);
    }

    @NotNull
    public final ua.a getExpectedType() {
        return this.f69212a;
    }

    @NotNull
    public final Object getResponse() {
        return this.f69213b;
    }

    public int hashCode() {
        return (this.f69212a.hashCode() * 31) + this.f69213b.hashCode();
    }

    @NotNull
    public String toString() {
        return "HttpResponseContainer(expectedType=" + this.f69212a + ", response=" + this.f69213b + ')';
    }
}
