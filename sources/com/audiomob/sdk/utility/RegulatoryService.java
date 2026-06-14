package com.audiomob.sdk.utility;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.audiomob.sdk.data.enums.RegulatoryKeys;
import com.audiomob.sdk.interfaces.utility.IRegulatoryService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class RegulatoryService implements IRegulatoryService {
    private boolean _sendConsentStrings;

    @NotNull
    private final Context context;
    private final SharedPreferences sharedPref;

    public RegulatoryService(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.sharedPref = PreferenceManager.getDefaultSharedPreferences(context);
        this._sendConsentStrings = true;
    }

    @Override // com.audiomob.sdk.interfaces.utility.IRegulatoryService
    @Nullable
    public String GetGppSidString() {
        try {
            if (getSendConsentStrings()) {
                return this.sharedPref.getString(RegulatoryKeys.GppSidString.getKey(), null);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.audiomob.sdk.interfaces.utility.IRegulatoryService
    @Nullable
    public String getContentRating() {
        try {
            return this.sharedPref.getString(RegulatoryKeys.ContentRating.getKey(), null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.audiomob.sdk.interfaces.utility.IRegulatoryService
    @Nullable
    public Boolean getCoppaApplies() {
        try {
            SharedPreferences sharedPreferences = this.sharedPref;
            RegulatoryKeys regulatoryKeys = RegulatoryKeys.CoppaApplies;
            if (sharedPreferences.contains(regulatoryKeys.getKey())) {
                return Boolean.valueOf(this.sharedPref.getBoolean(regulatoryKeys.getKey(), false));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.audiomob.sdk.interfaces.utility.IRegulatoryService
    @Nullable
    public Boolean getGdprApplies() {
        Boolean bool = null;
        try {
            if (getSendConsentStrings()) {
                SharedPreferences sharedPreferences = this.sharedPref;
                RegulatoryKeys regulatoryKeys = RegulatoryKeys.GdprApplies;
                if (sharedPreferences.contains(regulatoryKeys.getKey())) {
                    int i10 = this.sharedPref.getInt(regulatoryKeys.getKey(), 2);
                    if (i10 == 0) {
                        bool = Boolean.FALSE;
                    } else if (i10 == 1) {
                        bool = Boolean.TRUE;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return bool;
    }

    @Override // com.audiomob.sdk.interfaces.utility.IRegulatoryService
    @Nullable
    public String getGppString() {
        try {
            if (getSendConsentStrings()) {
                return this.sharedPref.getString(RegulatoryKeys.GppString.getKey(), null);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.audiomob.sdk.interfaces.utility.IRegulatoryService
    public boolean getSendConsentStrings() {
        return this._sendConsentStrings;
    }

    @Override // com.audiomob.sdk.interfaces.utility.IRegulatoryService
    @Nullable
    public String getTcString() {
        try {
            if (getSendConsentStrings()) {
                return this.sharedPref.getString(RegulatoryKeys.TcString.getKey(), null);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.audiomob.sdk.interfaces.utility.IRegulatoryService
    @Nullable
    public String getUsPrivacyString() {
        try {
            if (getSendConsentStrings()) {
                return this.sharedPref.getString(RegulatoryKeys.UsPrivacyString.getKey(), null);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.audiomob.sdk.interfaces.utility.IRegulatoryService
    public void setSendConsentStrings(boolean z10) {
        this._sendConsentStrings = z10;
    }
}
