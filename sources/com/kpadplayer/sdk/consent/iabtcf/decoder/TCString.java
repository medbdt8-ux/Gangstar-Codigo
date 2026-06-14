package com.kpadplayer.sdk.consent.iabtcf.decoder;

import com.kpadplayer.sdk.consent.iabtcf.exceptions.ByteParseException;
import com.kpadplayer.sdk.consent.iabtcf.exceptions.UnsupportedVersionException;
import com.kpadplayer.sdk.consent.iabtcf.utils.IntIterable;
import com.kpadplayer.sdk.consent.iabtcf.v2.PublisherRestriction;
import j$.time.Instant;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface TCString {
    static TCString decode(String str, DecoderOption... decoderOptionArr) throws ByteParseException, IllegalArgumentException, UnsupportedVersionException {
        return TCStringDecoder.decode(str, decoderOptionArr);
    }

    IntIterable getAllowedVendors();

    int getCmpId();

    int getCmpVersion();

    String getConsentLanguage();

    int getConsentScreen();

    Instant getCreated();

    IntIterable getCustomPurposesConsent();

    IntIterable getCustomPurposesLITransparency();

    boolean getDefaultVendorConsent();

    IntIterable getDisclosedVendors();

    Instant getLastUpdated();

    IntIterable getPubPurposesConsent();

    IntIterable getPubPurposesLITransparency();

    String getPublisherCC();

    List<PublisherRestriction> getPublisherRestrictions();

    boolean getPurposeOneTreatment();

    IntIterable getPurposesConsent();

    IntIterable getPurposesLITransparency();

    IntIterable getSpecialFeatureOptIns();

    int getTcfPolicyVersion();

    boolean getUseNonStandardStacks();

    IntIterable getVendorConsent();

    IntIterable getVendorLegitimateInterest();

    int getVendorListVersion();

    int getVersion();

    boolean isServiceSpecific();
}
