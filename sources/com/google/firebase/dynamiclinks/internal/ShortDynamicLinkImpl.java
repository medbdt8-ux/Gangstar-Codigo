package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.dynamiclinks.ShortDynamicLink;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "ShortDynamicLinkImplCreator")
public final class ShortDynamicLinkImpl extends AbstractSafeParcelable implements ShortDynamicLink {
    public static final Parcelable.Creator<ShortDynamicLinkImpl> CREATOR = new ShortDynamicLinkImplCreator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f29623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f29624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f29625c;

    @SafeParcelable.Class(creator = "WarningImplCreator")
    public static class WarningImpl extends AbstractSafeParcelable implements ShortDynamicLink.Warning {
        public static final Parcelable.Creator<WarningImpl> CREATOR = new WarningImplCreator();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f29626a;

        @SafeParcelable.Constructor
        public WarningImpl(@SafeParcelable.Param(id = 2) String str) {
            this.f29626a = str;
        }

        @Override // com.google.firebase.dynamiclinks.ShortDynamicLink.Warning
        @Nullable
        public String getCode() {
            return null;
        }

        @Override // com.google.firebase.dynamiclinks.ShortDynamicLink.Warning
        public String getMessage() {
            return this.f29626a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            WarningImplCreator.a(this, parcel, i10);
        }
    }

    @SafeParcelable.Constructor
    public ShortDynamicLinkImpl(@Nullable @SafeParcelable.Param(id = 1) Uri uri, @Nullable @SafeParcelable.Param(id = 2) Uri uri2, @Nullable @SafeParcelable.Param(id = 3) List<WarningImpl> list) {
        this.f29623a = uri;
        this.f29624b = uri2;
        this.f29625c = list == null ? new ArrayList<>() : list;
    }

    @Override // com.google.firebase.dynamiclinks.ShortDynamicLink
    @Nullable
    public Uri getPreviewLink() {
        return this.f29624b;
    }

    @Override // com.google.firebase.dynamiclinks.ShortDynamicLink
    @Nullable
    public Uri getShortLink() {
        return this.f29623a;
    }

    @Override // com.google.firebase.dynamiclinks.ShortDynamicLink
    public List<WarningImpl> getWarnings() {
        return this.f29625c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ShortDynamicLinkImplCreator.a(this, parcel, i10);
    }
}
