package io.bidmachine.rendering.model;

import io.bidmachine.rendering.model.MediaSource;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class UrlMediaSource extends MediaSource {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f64682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MediaSource.DeliveryType f64683d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UrlMediaSource(@NotNull List<String> urls, @NotNull MediaSource.DeliveryType deliveryType) {
        super(deliveryType, null);
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(deliveryType, "deliveryType");
        this.f64682c = urls;
        this.f64683d = deliveryType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UrlMediaSource copy$default(UrlMediaSource urlMediaSource, List list, MediaSource.DeliveryType deliveryType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = urlMediaSource.f64682c;
        }
        if ((i10 & 2) != 0) {
            deliveryType = urlMediaSource.getDeliveryType();
        }
        return urlMediaSource.copy(list, deliveryType);
    }

    @NotNull
    public final List<String> component1() {
        return this.f64682c;
    }

    @NotNull
    public final MediaSource.DeliveryType component2() {
        return getDeliveryType();
    }

    @NotNull
    public final UrlMediaSource copy(@NotNull List<String> urls, @NotNull MediaSource.DeliveryType deliveryType) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(deliveryType, "deliveryType");
        return new UrlMediaSource(urls, deliveryType);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlMediaSource)) {
            return false;
        }
        UrlMediaSource urlMediaSource = (UrlMediaSource) obj;
        return Intrinsics.areEqual(this.f64682c, urlMediaSource.f64682c) && getDeliveryType() == urlMediaSource.getDeliveryType();
    }

    @Override // io.bidmachine.rendering.model.MediaSource
    @NotNull
    public MediaSource.DeliveryType getDeliveryType() {
        return this.f64683d;
    }

    @NotNull
    public final List<String> getUrls() {
        return this.f64682c;
    }

    public int hashCode() {
        return (this.f64682c.hashCode() * 31) + getDeliveryType().hashCode();
    }

    @NotNull
    public String toString() {
        return "UrlMediaSource(urls=" + this.f64682c + ", deliveryType=" + getDeliveryType() + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UrlMediaSource(@NotNull String url, @NotNull MediaSource.DeliveryType deliveryType) {
        this((List<String>) b0.listOf(url), deliveryType);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(deliveryType, "deliveryType");
    }
}
