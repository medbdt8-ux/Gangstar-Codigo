package com.google.android.datatransport;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class a extends Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f20500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f20501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f20502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ProductData f20503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EventContext f20504e;

    a(Integer num, Object obj, Priority priority, ProductData productData, EventContext eventContext) {
        this.f20500a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f20501b = obj;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.f20502c = priority;
        this.f20503d = productData;
        this.f20504e = eventContext;
    }

    public boolean equals(Object obj) {
        ProductData productData;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Event)) {
            return false;
        }
        Event event = (Event) obj;
        Integer num = this.f20500a;
        if (num != null ? num.equals(event.getCode()) : event.getCode() == null) {
            if (this.f20501b.equals(event.getPayload()) && this.f20502c.equals(event.getPriority()) && ((productData = this.f20503d) != null ? productData.equals(event.getProductData()) : event.getProductData() == null)) {
                EventContext eventContext = this.f20504e;
                if (eventContext == null) {
                    if (event.getEventContext() == null) {
                        return true;
                    }
                } else if (eventContext.equals(event.getEventContext())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.Event
    @Nullable
    public Integer getCode() {
        return this.f20500a;
    }

    @Override // com.google.android.datatransport.Event
    @Nullable
    public EventContext getEventContext() {
        return this.f20504e;
    }

    @Override // com.google.android.datatransport.Event
    public Object getPayload() {
        return this.f20501b;
    }

    @Override // com.google.android.datatransport.Event
    public Priority getPriority() {
        return this.f20502c;
    }

    @Override // com.google.android.datatransport.Event
    @Nullable
    public ProductData getProductData() {
        return this.f20503d;
    }

    public int hashCode() {
        Integer num = this.f20500a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f20501b.hashCode()) * 1000003) ^ this.f20502c.hashCode()) * 1000003;
        ProductData productData = this.f20503d;
        int iHashCode2 = (iHashCode ^ (productData == null ? 0 : productData.hashCode())) * 1000003;
        EventContext eventContext = this.f20504e;
        return iHashCode2 ^ (eventContext != null ? eventContext.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.f20500a + ", payload=" + this.f20501b + ", priority=" + this.f20502c + ", productData=" + this.f20503d + ", eventContext=" + this.f20504e + "}";
    }
}
