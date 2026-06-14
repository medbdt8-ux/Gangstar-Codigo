package io.bidmachine.iab.vast.processor;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import f7.d;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.iab.vast.tags.AdVerificationsExtensionTag;
import io.bidmachine.iab.vast.tags.AppodealExtensionTag;
import io.bidmachine.iab.vast.tags.CompanionTag;
import io.bidmachine.iab.vast.tags.LinearCreativeTag;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import io.bidmachine.iab.vast.tags.VideoClicksTag;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class VastAd implements Parcelable {
    public static final Parcelable.Creator<VastAd> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearCreativeTag f56974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaFileTag f56975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private VastRequest f56976c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f56977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f56978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f56979g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f56980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f56981i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private EnumMap f56982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AppodealExtensionTag f56983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List f56984l = new ArrayList();

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VastAd createFromParcel(Parcel parcel) {
            return new VastAd(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VastAd[] newArray(int i10) {
            return new VastAd[i10];
        }
    }

    VastAd(LinearCreativeTag linearCreativeTag, MediaFileTag mediaFileTag) {
        this.f56974a = linearCreativeTag;
        this.f56975b = mediaFileTag;
    }

    void c(d dVar) {
        VastRequest vastRequest = this.f56976c;
        if (vastRequest != null) {
            vastRequest.sendVastSpecError(dVar);
        }
    }

    void d(AppodealExtensionTag appodealExtensionTag) {
        this.f56983k = appodealExtensionTag;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    void e(ArrayList arrayList) {
        this.f56980h = arrayList;
    }

    void f(EnumMap enumMap) {
        this.f56982j = enumMap;
    }

    void g(ArrayList arrayList) {
        this.f56977e = arrayList;
    }

    @Nullable
    public String getAdParameters() {
        return this.f56974a.getAdParameters();
    }

    @NonNull
    public List<AdVerificationsExtensionTag> getAdVerificationsExtensionList() {
        return this.f56984l;
    }

    @Nullable
    public AppodealExtensionTag getAppodealExtension() {
        return this.f56983k;
    }

    @Nullable
    public CompanionTag getBanner(@NonNull Context context) {
        ArrayList arrayList = this.f56977e;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (CompanionTag companionTag : this.f56977e) {
                int width = companionTag.getWidth();
                int height = companionTag.getHeight();
                if (width > -1 && height > -1) {
                    if (Utils.isTablet(context) && width == 728 && height == 90) {
                        return companionTag;
                    }
                    if (!Utils.isTablet(context) && width == 320 && height == 50) {
                        return companionTag;
                    }
                }
            }
        }
        return null;
    }

    @Nullable
    public String getClickThroughUrl() {
        VideoClicksTag videoClicksTag = this.f56974a.getVideoClicksTag();
        if (videoClicksTag != null) {
            return videoClicksTag.getClickThroughUrl();
        }
        return null;
    }

    @Nullable
    public List<String> getClickTrackingUrlList() {
        return this.f56980h;
    }

    @Nullable
    public CompanionTag getCompanion(int i10, int i11) {
        ArrayList arrayList = this.f56977e;
        if (arrayList != null && !arrayList.isEmpty()) {
            HashMap map = new HashMap();
            for (CompanionTag companionTag : this.f56977e) {
                int width = companionTag.getWidth();
                int height = companionTag.getHeight();
                if (width > -1 && height > -1) {
                    float fMax = Math.max(width, height) / Math.min(width, height);
                    if (Math.min(width, height) >= 250 && fMax <= 2.5d && companionTag.hasCreative()) {
                        map.put(Float.valueOf(width / height), companionTag);
                    }
                }
            }
            if (!map.isEmpty()) {
                float f10 = i10 / i11;
                Set setKeySet = map.keySet();
                float fFloatValue = ((Float) setKeySet.iterator().next()).floatValue();
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    float fFloatValue2 = ((Float) it.next()).floatValue();
                    if (Math.abs(fFloatValue - f10) > Math.abs(fFloatValue2 - f10)) {
                        fFloatValue = fFloatValue2;
                    }
                }
                return (CompanionTag) map.get(Float.valueOf(fFloatValue));
            }
            c(d.f54754m);
        }
        return null;
    }

    @Nullable
    public Float getDurationSec() {
        return this.f56974a.getDurationSec();
    }

    @Nullable
    public List<String> getErrorUrlList() {
        return this.f56979g;
    }

    @Nullable
    public List<String> getImpressionUrlList() {
        return this.f56978f;
    }

    @NonNull
    public MediaFileTag getPickedMediaFileTag() {
        return this.f56975b;
    }

    public int getSkipOffsetSec() {
        return this.f56974a.getSkipOffsetSec();
    }

    @Nullable
    public Map<TrackingEvent, List<String>> getTrackingEventListMap() {
        return this.f56982j;
    }

    @Nullable
    public ArrayList<String> getWrapperCompanionClickTrackingUrlList() {
        return this.f56981i;
    }

    void h(ArrayList arrayList) {
        this.f56979g = arrayList;
    }

    void i(ArrayList arrayList) {
        this.f56978f = arrayList;
    }

    public void setAdVerificationsExtensionList(@NonNull List<AdVerificationsExtensionTag> list) {
        this.f56984l = list;
    }

    public void setVastRequest(@Nullable VastRequest vastRequest) {
        this.f56976c = vastRequest;
    }

    public void setWrapperCompanionClickTrackingUrlList(@Nullable ArrayList<String> arrayList) {
        this.f56981i = arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeSerializable(this.f56974a);
        parcel.writeSerializable(this.f56975b);
        parcel.writeSerializable(this.f56977e);
        parcel.writeStringList(this.f56978f);
        parcel.writeStringList(this.f56979g);
        parcel.writeStringList(this.f56980h);
        parcel.writeStringList(this.f56981i);
        parcel.writeSerializable(this.f56982j);
        parcel.writeSerializable(this.f56983k);
        parcel.writeList(this.f56984l);
    }

    protected VastAd(Parcel parcel) {
        this.f56974a = (LinearCreativeTag) parcel.readSerializable();
        this.f56975b = (MediaFileTag) parcel.readSerializable();
        this.f56977e = (ArrayList) parcel.readSerializable();
        this.f56978f = parcel.createStringArrayList();
        this.f56979g = parcel.createStringArrayList();
        this.f56980h = parcel.createStringArrayList();
        this.f56981i = parcel.createStringArrayList();
        this.f56982j = (EnumMap) parcel.readSerializable();
        this.f56983k = (AppodealExtensionTag) parcel.readSerializable();
        parcel.readList(this.f56984l, AdVerificationsExtensionTag.class.getClassLoader());
    }
}
