package io.ktor.http;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HeaderValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f69361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f69362c;

    public HeaderValue(@NotNull String value, @NotNull List<HeaderValueParam> params) {
        Double d10;
        Object next;
        String value2;
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(params, "params");
        this.f69360a = value;
        this.f69361b = params;
        Iterator<T> it = params.iterator();
        while (true) {
            d10 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((HeaderValueParam) next).getName(), CampaignEx.JSON_KEY_AD_Q)) {
                    break;
                }
            }
        }
        HeaderValueParam headerValueParam = (HeaderValueParam) next;
        double dDoubleValue = 1.0d;
        if (headerValueParam != null && (value2 = headerValueParam.getValue()) != null && (doubleOrNull = j.toDoubleOrNull(value2)) != null) {
            double dDoubleValue2 = doubleOrNull.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                d10 = doubleOrNull;
            }
            if (d10 != null) {
                dDoubleValue = d10.doubleValue();
            }
        }
        this.f69362c = dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HeaderValue copy$default(HeaderValue headerValue, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = headerValue.f69360a;
        }
        if ((i10 & 2) != 0) {
            list = headerValue.f69361b;
        }
        return headerValue.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.f69360a;
    }

    @NotNull
    public final List<HeaderValueParam> component2() {
        return this.f69361b;
    }

    @NotNull
    public final HeaderValue copy(@NotNull String value, @NotNull List<HeaderValueParam> params) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(params, "params");
        return new HeaderValue(value, params);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderValue)) {
            return false;
        }
        HeaderValue headerValue = (HeaderValue) obj;
        return Intrinsics.areEqual(this.f69360a, headerValue.f69360a) && Intrinsics.areEqual(this.f69361b, headerValue.f69361b);
    }

    @NotNull
    public final List<HeaderValueParam> getParams() {
        return this.f69361b;
    }

    public final double getQuality() {
        return this.f69362c;
    }

    @NotNull
    public final String getValue() {
        return this.f69360a;
    }

    public int hashCode() {
        return (this.f69360a.hashCode() * 31) + this.f69361b.hashCode();
    }

    @NotNull
    public String toString() {
        return "HeaderValue(value=" + this.f69360a + ", params=" + this.f69361b + ')';
    }

    public /* synthetic */ HeaderValue(String str, List list, int i10, l lVar) {
        this(str, (i10 & 2) != 0 ? b0.emptyList() : list);
    }
}
