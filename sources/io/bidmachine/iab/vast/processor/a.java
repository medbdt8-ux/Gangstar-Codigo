package io.bidmachine.iab.vast.processor;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import f7.d;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.VastLog;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.iab.vast.tags.AdContentTag;
import io.bidmachine.iab.vast.tags.AdTag;
import io.bidmachine.iab.vast.tags.AdVerificationsExtensionTag;
import io.bidmachine.iab.vast.tags.AppodealExtensionTag;
import io.bidmachine.iab.vast.tags.CompanionAdsCreativeTag;
import io.bidmachine.iab.vast.tags.CompanionTag;
import io.bidmachine.iab.vast.tags.CreativeContentTag;
import io.bidmachine.iab.vast.tags.CreativeTag;
import io.bidmachine.iab.vast.tags.ExtensionTag;
import io.bidmachine.iab.vast.tags.InLineAdTag;
import io.bidmachine.iab.vast.tags.LinearCreativeTag;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import io.bidmachine.iab.vast.tags.VastParser;
import io.bidmachine.iab.vast.tags.VastTag;
import io.bidmachine.iab.vast.tags.VideoClicksTag;
import io.bidmachine.iab.vast.tags.WrapperAdTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes9.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final VastRequest f56985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final VastMediaPicker f56986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f56987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Stack f56988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56989e;

    public a(@NonNull VastRequest vastRequest, @NonNull VastMediaPicker<MediaFileTag> vastMediaPicker) {
        this(vastRequest, vastMediaPicker, 5);
    }

    private Pair a(InLineAdTag inLineAdTag) {
        LinearCreativeTag linearCreativeTag;
        List<MediaFileTag> mediaFileTagList;
        List<CreativeTag> creativeTagList = inLineAdTag.getCreativeTagList();
        if (creativeTagList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (CreativeTag creativeTag : creativeTagList) {
            if (creativeTag != null) {
                CreativeContentTag creativeContentTag = creativeTag.getCreativeContentTag();
                if ((creativeContentTag instanceof LinearCreativeTag) && (mediaFileTagList = (linearCreativeTag = (LinearCreativeTag) creativeContentTag).getMediaFileTagList()) != null && !mediaFileTagList.isEmpty()) {
                    Iterator<MediaFileTag> it = mediaFileTagList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Pair(linearCreativeTag, it.next()));
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Pair pairPickVideo = this.f56986b.pickVideo(arrayList);
        return pairPickVideo != null ? pairPickVideo : new Pair(null, null);
    }

    private b b(AdContentTag adContentTag, VastTag vastTag, c cVar) {
        b bVar = new b();
        for (int i10 = 0; i10 < vastTag.getAdTagList().size(); i10++) {
            AdTag adTag = vastTag.getAdTagList().get(i10);
            if (adTag != null && adTag.getAdContentTag() != null) {
                AdContentTag adContentTag2 = adTag.getAdContentTag();
                if (adContentTag2 instanceof InLineAdTag) {
                    b bVarI = i((InLineAdTag) adContentTag2);
                    if (bVarI.hasVastAd()) {
                        return bVarI;
                    }
                    f(bVarI.a());
                    if (adContentTag == null) {
                        bVar.b(bVarI.getVastSpecError());
                    } else if (bVarI.f()) {
                        d vastSpecError = bVarI.getVastSpecError();
                        if (vastSpecError == null) {
                            vastSpecError = d.f54755n;
                        }
                        bVar.d(adContentTag, vastSpecError);
                    }
                } else if ((adContentTag2 instanceof WrapperAdTag) && cVar.c()) {
                    b bVarC = c((WrapperAdTag) adContentTag2);
                    if (bVarC.hasVastAd()) {
                        return bVarC;
                    }
                    f(bVarC.a());
                    if (adContentTag == null) {
                        bVar.b(d.f54749h);
                    } else if (bVarC.f()) {
                        d vastSpecError2 = bVarC.getVastSpecError();
                        if (vastSpecError2 == null) {
                            vastSpecError2 = d.f54755n;
                        }
                        bVar.d(adContentTag, vastSpecError2);
                    } else {
                        bVar.d(adContentTag, d.f54749h);
                    }
                    if (i10 == 0 && !cVar.b()) {
                        return bVar;
                    }
                }
                j(adContentTag2);
            }
        }
        if (bVar.getVastSpecError() == null && adContentTag != null) {
            bVar.d(adContentTag, d.f54749h);
        }
        return bVar;
    }

    private ArrayList d() {
        ArrayList arrayList = new ArrayList();
        if (this.f56988d.empty()) {
            return arrayList;
        }
        for (AdContentTag adContentTag : this.f56988d) {
            if (adContentTag != null && adContentTag.getErrorUrlList() != null) {
                arrayList.addAll(adContentTag.getErrorUrlList());
            }
        }
        return arrayList;
    }

    private ArrayList e(AdContentTag adContentTag) {
        ArrayList arrayList = new ArrayList();
        List<CreativeTag> creativeTagList = adContentTag.getCreativeTagList();
        if (creativeTagList == null) {
            return arrayList;
        }
        for (CreativeTag creativeTag : creativeTagList) {
            if (creativeTag != null) {
                CreativeContentTag creativeContentTag = creativeTag.getCreativeContentTag();
                if (creativeContentTag instanceof CompanionAdsCreativeTag) {
                    arrayList.addAll(((CompanionAdsCreativeTag) creativeContentTag).getCompanionTagList());
                }
            }
        }
        return arrayList;
    }

    private void g(List list, CompanionAdsCreativeTag companionAdsCreativeTag) {
        List<String> companionClickTrackingList;
        for (CompanionTag companionTag : companionAdsCreativeTag.getCompanionTagList()) {
            if (!companionTag.hasCreative() && (companionClickTrackingList = companionTag.getCompanionClickTrackingList()) != null) {
                list.addAll(companionClickTrackingList);
            }
        }
    }

    private void h(Map map, Map map2) {
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            TrackingEvent trackingEvent = (TrackingEvent) entry.getKey();
            List arrayList = (List) map.get(trackingEvent);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(trackingEvent, arrayList);
            }
            arrayList.addAll((Collection) entry.getValue());
        }
    }

    private b i(InLineAdTag inLineAdTag) {
        this.f56988d.push(inLineAdTag);
        b bVar = new b();
        Pair pairA = a(inLineAdTag);
        if (pairA == null) {
            bVar.d(inLineAdTag, d.f54744c);
        } else if (pairA.first == null && pairA.second == null) {
            bVar.d(inLineAdTag, d.f54752k);
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList<String> arrayList3 = new ArrayList<>();
            EnumMap enumMap = new EnumMap(TrackingEvent.class);
            ArrayList arrayList4 = new ArrayList();
            AppodealExtensionTag appodealExtensionTag = null;
            if (!this.f56988d.empty()) {
                for (AdContentTag adContentTag : this.f56988d) {
                    if (adContentTag != null) {
                        if (adContentTag.getImpressionUrlList() != null) {
                            arrayList.addAll(adContentTag.getImpressionUrlList());
                        }
                        List<CreativeTag> creativeTagList = adContentTag.getCreativeTagList();
                        if (creativeTagList != null) {
                            for (CreativeTag creativeTag : creativeTagList) {
                                if (creativeTag != null) {
                                    CreativeContentTag creativeContentTag = creativeTag.getCreativeContentTag();
                                    if (creativeContentTag instanceof LinearCreativeTag) {
                                        LinearCreativeTag linearCreativeTag = (LinearCreativeTag) creativeContentTag;
                                        VideoClicksTag videoClicksTag = linearCreativeTag.getVideoClicksTag();
                                        if (videoClicksTag != null && videoClicksTag.getClickTrackingUrlList() != null) {
                                            arrayList2.addAll(videoClicksTag.getClickTrackingUrlList());
                                        }
                                        h(enumMap, linearCreativeTag.getTrackingEventListMap());
                                    } else if (creativeContentTag instanceof CompanionAdsCreativeTag) {
                                        g(arrayList3, (CompanionAdsCreativeTag) creativeContentTag);
                                    }
                                }
                            }
                        }
                        List<ExtensionTag> extensionTagList = adContentTag.getExtensionTagList();
                        if (extensionTagList != null) {
                            for (ExtensionTag extensionTag : extensionTagList) {
                                if (extensionTag instanceof AppodealExtensionTag) {
                                    if (appodealExtensionTag == null) {
                                        appodealExtensionTag = (AppodealExtensionTag) extensionTag;
                                    }
                                } else if (extensionTag instanceof AdVerificationsExtensionTag) {
                                    arrayList4.add((AdVerificationsExtensionTag) extensionTag);
                                }
                            }
                        }
                    }
                }
            }
            VastAd vastAd = new VastAd((LinearCreativeTag) pairA.first, (MediaFileTag) pairA.second);
            vastAd.i(arrayList);
            vastAd.h(d());
            vastAd.e(arrayList2);
            vastAd.setWrapperCompanionClickTrackingUrlList(arrayList3);
            vastAd.f(enumMap);
            vastAd.g(e(inLineAdTag));
            vastAd.d(appodealExtensionTag);
            vastAd.setAdVerificationsExtensionList(arrayList4);
            bVar.c(vastAd);
        }
        return bVar;
    }

    private boolean k() {
        return this.f56989e >= this.f56987c;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    io.bidmachine.iab.vast.processor.b c(io.bidmachine.iab.vast.tags.WrapperAdTag r10) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.iab.vast.processor.a.c(io.bidmachine.iab.vast.tags.WrapperAdTag):io.bidmachine.iab.vast.processor.b");
    }

    void f(List list) {
        this.f56985a.fireErrorUrls(list, null);
    }

    void j(AdContentTag adContentTag) {
        if (this.f56988d.empty()) {
            return;
        }
        int iSearch = this.f56988d.search(adContentTag);
        for (int i10 = 0; i10 < iSearch; i10++) {
            this.f56988d.pop();
        }
    }

    @NonNull
    public b process(@Nullable String str) {
        VastLog.d("VastProcessor", "process", new Object[0]);
        b bVar = new b();
        try {
            VastTag vast = VastParser.parseVast(str);
            if (vast != null && vast.hasAd()) {
                return b(null, vast, new c());
            }
            bVar.b(d.f54744c);
            return bVar;
        } catch (Exception unused) {
            bVar.b(d.f54743b);
            return bVar;
        }
    }

    a(VastRequest vastRequest, VastMediaPicker vastMediaPicker, int i10) {
        this.f56989e = 0;
        this.f56985a = vastRequest;
        this.f56986b = vastMediaPicker;
        this.f56987c = i10;
        this.f56988d = new Stack();
    }
}
