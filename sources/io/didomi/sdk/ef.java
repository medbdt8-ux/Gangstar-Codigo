package io.didomi.sdk;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import io.didomi.sdk.ij;
import io.didomi.sdk.models.DeviceStorageDisclosure;
import io.didomi.sdk.models.InternalPurpose;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ef extends l2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final h9 f65637i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef(@NotNull n0 configurationRepository, @NotNull h9 languagesHelper, @NotNull wl vendorRepository, @NotNull p9 logoProvider) {
        super(configurationRepository, languagesHelper, vendorRepository, logoProvider);
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        this.f65637i = languagesHelper;
    }

    private final String z() {
        String strA = h9.a(this.f65637i, "device_storage", ie.f66102b, null, null, 12, null);
        DeviceStorageDisclosure deviceStorageDisclosureO = o();
        return strA + ": " + (deviceStorageDisclosureO != null ? deviceStorageDisclosureO.getIdentifier() : null);
    }

    @Override // io.didomi.sdk.l2
    @NotNull
    public String a(@NotNull DeviceStorageDisclosure disclosure) {
        Intrinsics.checkNotNullParameter(disclosure, "disclosure");
        ArrayList arrayList = new ArrayList();
        String identifier = disclosure.getIdentifier();
        if (identifier != null && identifier.length() > 0) {
            arrayList.add(h9.a(this.f65637i, "name", (ie) null, (Map) null, 6, (Object) null) + ": " + identifier);
        }
        String strG = g(disclosure);
        if (strG != null && strG.length() > 0) {
            arrayList.add(h9.a(this.f65637i, "type", (ie) null, (Map) null, 6, (Object) null) + ": " + strG);
        }
        String domain = disclosure.getDomain();
        if (domain != null && domain.length() > 0) {
            arrayList.add(h9.a(this.f65637i, "domain", (ie) null, (Map) null, 6, (Object) null) + ": " + domain);
        }
        String strC = c(disclosure);
        if (strC != null) {
            arrayList.add(h9.a(this.f65637i, "expiration", (ie) null, (Map) null, 6, (Object) null) + ": " + strC);
        }
        String strH = h(disclosure);
        if (strH.length() > 0) {
            arrayList.add(h9.a(this.f65637i, "used_for_purposes", (ie) null, (Map) null, 6, (Object) null) + ": " + strH);
        }
        return z8.a(z8.f68582a, arrayList, null, 2, null);
    }

    @NotNull
    public final String h(@NotNull DeviceStorageDisclosure disclosure) {
        Intrinsics.checkNotNullParameter(disclosure, "disclosure");
        List<InternalPurpose> listE = e(disclosure);
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listE, 10));
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(h9.a(this.f65637i, ((InternalPurpose) it.next()).getName(), null, null, null, 14, null));
        }
        return kotlin.collections.b0.joinToString$default(kotlin.collections.b0.sorted(arrayList), ", ", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public final Spannable x() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) z());
        spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        DeviceStorageDisclosure deviceStorageDisclosureO = o();
        String strA = deviceStorageDisclosureO != null ? a(deviceStorageDisclosureO) : null;
        if (strA != null && !kotlin.text.j.isBlank(strA)) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n");
            }
            spannableStringBuilder.append((CharSequence) strA);
        }
        return SpannableString.valueOf(spannableStringBuilder);
    }

    @Nullable
    public final List<DeviceStorageDisclosure> y() {
        return e().getDisclosuresList();
    }

    @NotNull
    public final List<ij> a(@NotNull String title, boolean z10) {
        List<ij> listEmptyList;
        Intrinsics.checkNotNullParameter(title, "title");
        List<DeviceStorageDisclosure> disclosuresList = e().getDisclosuresList();
        if (disclosuresList != null) {
            if (disclosuresList.isEmpty()) {
                listEmptyList = kotlin.collections.b0.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ij.f(!z10, title, 0, 4, null));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : disclosuresList) {
                    String identifier = ((DeviceStorageDisclosure) obj).getIdentifier();
                    if (identifier != null && !kotlin.text.j.isBlank(identifier)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(arrayList2, 10));
                int size = arrayList2.size();
                int i10 = 0;
                int i11 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList2.get(i10);
                    i10++;
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        kotlin.collections.b0.throwIndexOverflow();
                    }
                    DeviceStorageDisclosure deviceStorageDisclosure = (DeviceStorageDisclosure) obj2;
                    String identifier2 = deviceStorageDisclosure.getIdentifier();
                    String str = "";
                    a aVar = new a(null, identifier2 == null ? "" : identifier2, null, false, null, 0, null, null, 253, null);
                    String identifier3 = deviceStorageDisclosure.getIdentifier();
                    if (identifier3 != null) {
                        str = identifier3;
                    }
                    arrayList3.add(new ij.e(aVar, str, i11, 0, 8, null));
                    i11 = i12;
                }
                arrayList.addAll(arrayList3);
                listEmptyList = arrayList;
            }
            if (listEmptyList != null) {
                return listEmptyList;
            }
        }
        return kotlin.collections.b0.emptyList();
    }
}
