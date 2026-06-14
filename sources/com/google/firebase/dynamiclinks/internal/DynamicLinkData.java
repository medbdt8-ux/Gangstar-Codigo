package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "DynamicLinkDataCreator")
public class DynamicLinkData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DynamicLinkData> CREATOR = new DynamicLinkDataCreator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f29601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f29602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29603c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f29604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bundle f29605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Uri f29606g;

    @SafeParcelable.Constructor
    public DynamicLinkData(@Nullable @SafeParcelable.Param(id = 1) String str, @Nullable @SafeParcelable.Param(id = 2) String str2, @SafeParcelable.Param(id = 3) int i10, @SafeParcelable.Param(id = 4) long j10, @Nullable @SafeParcelable.Param(id = 5) Bundle bundle, @Nullable @SafeParcelable.Param(id = 6) Uri uri) {
        this.f29601a = str;
        this.f29602b = str2;
        this.f29603c = i10;
        this.f29604e = j10;
        this.f29605f = bundle;
        this.f29606g = uri;
    }

    public long getClickTimestamp() {
        return this.f29604e;
    }

    @Nullable
    public String getDeepLink() {
        return this.f29602b;
    }

    @Nullable
    public String getDynamicLink() {
        return this.f29601a;
    }

    public Bundle getExtensionBundle() {
        Bundle bundle = this.f29605f;
        return bundle == null ? new Bundle() : bundle;
    }

    public int getMinVersion() {
        return this.f29603c;
    }

    @Nullable
    public Uri getRedirectUrl() {
        return this.f29606g;
    }

    public void setClickTimestamp(long j10) {
        this.f29604e = j10;
    }

    public void setDeepLink(String str) {
        this.f29602b = str;
    }

    public void setDynamicLink(String str) {
        this.f29601a = str;
    }

    public void setExtensionData(Bundle bundle) {
        this.f29605f = bundle;
    }

    public void setMinVersion(int i10) {
        this.f29603c = i10;
    }

    public void setRedirectUrl(Uri uri) {
        this.f29606g = uri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        DynamicLinkDataCreator.a(this, parcel, i10);
    }
}
