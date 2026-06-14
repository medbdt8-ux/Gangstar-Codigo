package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.kpadplayer.sdk.consent.ConsentUtil;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import io.didomi.iabtcf.encoder.PublisherRestrictionEntry;
import io.didomi.iabtcf.encoder.TCStringEncoder;
import io.didomi.sdk.h8;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class we implements h8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f68347c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f68346b = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f68348d = 12;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f68349e = 24;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f68350f = 2;

    static final class a extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<Integer> f68351a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<Integer> list) {
            super(1);
            this.f68351a = list;
        }

        @NotNull
        public final CharSequence a(int i10) {
            return this.f68351a.contains(Integer.valueOf(i10)) ? "1" : "0";
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    public we() {
        Log.d$default("Enabling support for TCFv2", null, 2, null);
    }

    @Override // io.didomi.sdk.h8
    @SuppressLint({"UseKtx"})
    public void a(@NotNull n0 n0Var, @NotNull SharedPreferences sharedPreferences) {
        h8.b.a(this, n0Var, sharedPreferences);
    }

    @Override // io.didomi.sdk.h8
    public void b(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        String[] strArr = {"IABConsent_ConsentString", "IABConsent_CMPPresent", "IABConsent_ParsedPurposeConsents", "IABConsent_ParsedVendorConsents", "IABConsent_SubjectToGDPR"};
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            String str = strArr[i11];
            if (sharedPreferences.contains(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            editorEdit.remove((String) obj);
        }
        editorEdit.apply();
    }

    @Override // io.didomi.sdk.h8
    public int getVersion() {
        return this.f68350f;
    }

    private final TCStringEncoder.Builder a(int i10, Date date, String str, int i11, int i12, List<Integer> list, List<Integer> list2, List<Integer> list3, List<Integer> list4, List<Integer> list5, List<? extends PublisherRestrictionEntry> list6, String str2, List<Integer> list7, List<Integer> list8, List<Integer> list9, List<Integer> list10, List<Integer> list11) {
        TCStringEncoder.Builder builderAddDisclosedVendors = new TCStringEncoder.Builder().version(this.f68346b).created(date).lastUpdated(date).cmpId(i10).cmpVersion(1).consentScreen(this.f68347c).consentLanguage(str).vendorListVersion(i11).tcfPolicyVersion(i12).isServiceSpecific(true).useNonStandardStacks(false).purposeOneTreatment(false).publisherCC(str2).addSpecialFeatureOptIns(p8.a(list)).addPurposesConsent(p8.a(list2)).addPurposesLITransparency(p8.a(list3)).addVendorConsent(p8.a(list4)).addVendorLegitimateInterest(p8.a(list5)).addPublisherRestrictionEntry(list6).addPubPurposesConsent(p8.a(list7)).addPubPurposesLITransparency(p8.a(list8)).addCustomPurposesConsent(p8.a(list9)).addCustomPurposesLITransparency(p8.a(list10)).addDisclosedVendors(p8.a(list11));
        Intrinsics.checkNotNull(builderAddDisclosedVendors);
        return builderAddDisclosedVendors;
    }

    @NotNull
    public final String a(@NotNull List<Integer> ids, int i10) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return kotlin.collections.b0.joinToString$default(new IntRange(1, i10), "", null, null, 0, null, new a(ids), 30, null);
    }

    @Override // io.didomi.sdk.h8
    public void a(@NotNull SharedPreferences sharedPreferences, @NotNull r0 parameters) {
        Collection collectionH;
        List<Integer> list;
        String str;
        List<Integer> list2;
        List<Integer> list3;
        List<Integer> list4;
        List<Integer> list5;
        List<Integer> list6;
        int i10;
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        boolean zC = o.c(parameters.a());
        int iA = o.a(parameters.a());
        Collection<InternalPurpose> collectionValues = parameters.b().getEnabledPurposes().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            InternalPurpose internalPurpose = (InternalPurpose) obj;
            if (!zC || internalPurpose.getIabConsentRequired$android_release()) {
                if (internalPurpose.isSpecialFeature()) {
                    arrayList.add(obj);
                }
            }
        }
        List<Integer> listA = x8.a((Iterable<InternalPurpose>) arrayList);
        Collection<InternalPurpose> collectionValues2 = parameters.b().getEnabledPurposes().values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collectionValues2) {
            InternalPurpose internalPurpose2 = (InternalPurpose) obj2;
            if (!zC || internalPurpose2.getIabConsentRequired$android_release()) {
                if (!internalPurpose2.isSpecialFeature()) {
                    arrayList2.add(obj2);
                }
            }
        }
        List<Integer> listA2 = x8.a((Iterable<InternalPurpose>) arrayList2);
        Collection<InternalPurpose> collectionValues3 = parameters.b().getEnabledLegitimatePurposes().values();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : collectionValues3) {
            InternalPurpose internalPurpose3 = (InternalPurpose) obj3;
            if (!zC || internalPurpose3.getIabLiRequired$android_release()) {
                arrayList3.add(obj3);
            }
        }
        List<Integer> listA3 = x8.a((Iterable<InternalPurpose>) arrayList3);
        List<Integer> listA4 = y8.a(parameters.b().getEnabledVendors().values());
        if (f1.w(parameters.b())) {
            Set<InternalVendor> setH = parameters.h();
            collectionH = new ArrayList();
            for (Object obj4 : setH) {
                if (((InternalVendor) obj4).getPurposeIds().isEmpty()) {
                    collectionH.add(obj4);
                }
            }
        } else {
            collectionH = parameters.h();
        }
        List<Integer> listA5 = y8.a(kotlin.collections.b0.plus((Collection) parameters.b().getEnabledLegitimateVendors().values(), (Iterable) collectionH));
        List<PublisherRestrictionEntry> listA6 = a(parameters.e());
        String strB = o.b(parameters.a().a());
        Collection<InternalPurpose> collectionValues4 = parameters.b().getEnabledPurposes().values();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : collectionValues4) {
            if (((InternalPurpose) obj5).isFirstPartyConsent$android_release()) {
                arrayList4.add(obj5);
            }
        }
        List<Integer> listA7 = x8.a((Iterable<InternalPurpose>) arrayList4);
        Collection<InternalPurpose> collectionValues5 = parameters.b().getEnabledLegitimatePurposes().values();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj6 : collectionValues5) {
            if (((InternalPurpose) obj6).isFirstPartyLi$android_release()) {
                arrayList5.add(obj6);
            }
        }
        List<Integer> listA8 = x8.a((Iterable<InternalPurpose>) arrayList5);
        Collection<InternalPurpose> collectionValues6 = parameters.b().getEnabledPurposes().values();
        ArrayList arrayList6 = new ArrayList();
        for (Object obj7 : collectionValues6) {
            if (((InternalPurpose) obj7).isFirstPartyConsent$android_release()) {
                arrayList6.add(obj7);
            }
        }
        List<Integer> listB = x8.b(arrayList6);
        Collection<InternalPurpose> collectionValues7 = parameters.b().getEnabledLegitimatePurposes().values();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj8 : collectionValues7) {
            if (((InternalPurpose) obj8).isFirstPartyLi$android_release()) {
                arrayList7.add(obj8);
            }
        }
        List<Integer> listB2 = x8.b(arrayList7);
        List<Integer> listA9 = y8.a(parameters.c());
        String strF = parameters.f();
        if (strF == null) {
            list = listA9;
            str = strB;
            list2 = listA5;
            list3 = listA4;
            list4 = listA3;
            list5 = listA2;
            list6 = listA;
            i10 = iA;
            strF = a(iA, parameters.b().getUpdated(), kotlin.text.j.take(parameters.d(), 2), parameters.g().getVersion(), parameters.g().getTcfPolicyVersion(), listA, listA2, listA3, list3, list2, listA6, str, listA7, listA8, listB, listB2, list).encode();
        } else {
            list = listA9;
            str = strB;
            list2 = listA5;
            list3 = listA4;
            list4 = listA3;
            list5 = listA2;
            list6 = listA;
            i10 = iA;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(AndroidTcfDataSource.TCF_TCSTRING_KEY, strF);
        h8.a aVar = h8.f65957a;
        Intrinsics.checkNotNull(editorEdit);
        aVar.a(editorEdit, i10);
        editorEdit.putInt("IABTCF_PolicyVersion", parameters.g().getTcfPolicyVersion());
        editorEdit.putString("IABTCF_PublisherCC", str);
        editorEdit.putInt("IABTCF_PurposeOneTreatment", 0);
        if (zC) {
            editorEdit.putInt("IABTCF_UseNonStandardTexts", 0);
        } else {
            editorEdit.putInt("IABTCF_UseNonStandardStacks", 0);
        }
        editorEdit.putString("IABTCF_SpecialFeaturesOptIns", a(list6, this.f68348d));
        editorEdit.putString("IABTCF_PurposeConsents", a(list5, this.f68349e));
        editorEdit.putString("IABTCF_PurposeLegitimateInterests", a(list4, this.f68349e));
        editorEdit.putString("IABTCF_VendorConsents", a(list3, parameters.g().f()));
        editorEdit.putString("IABTCF_VendorLegitimateInterests", a(list2, parameters.g().f()));
        editorEdit.putString("IABTCF_DisclosedVendors", a(list, parameters.g().f()));
        editorEdit.apply();
    }

    @Override // io.didomi.sdk.h8
    public void a(@NotNull SharedPreferences sharedPreferences, boolean z10) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        if (sharedPreferences.getInt(ConsentUtil.IABTCF_gdprApplies, -1) != z10) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt(ConsentUtil.IABTCF_gdprApplies, z10 ? 1 : 0);
            editorEdit.apply();
        }
    }

    @Override // io.didomi.sdk.h8
    @Nullable
    public String a(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        return sharedPreferences.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, null);
    }

    @NotNull
    public final List<PublisherRestrictionEntry> a(@NotNull List<cb> publisherRestrictions) {
        Set<Integer> setE;
        Intrinsics.checkNotNullParameter(publisherRestrictions, "publisherRestrictions");
        ArrayList arrayList = new ArrayList();
        for (cb cbVar : publisherRestrictions) {
            PublisherRestrictionEntry publisherRestrictionEntryBuild = (cbVar.d() || (setE = cbVar.e()) == null || setE.isEmpty()) ? null : PublisherRestrictionEntry.newBuilder().purposeId(cbVar.a()).restrictionType(cbVar.c()).addVendor(o8.f67025a.a(setE)).build();
            if (publisherRestrictionEntryBuild != null) {
                arrayList.add(publisherRestrictionEntryBuild);
            }
        }
        return arrayList;
    }
}
