package com.singular.sdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes8.dex */
public class DeviceIDManager {
    private static DeviceIDManager instance;
    private static final SingularLog logger = SingularLog.getLogger(DeviceIDManager.class.getSimpleName());
    private SdidModel candidateCustomSdid = null;
    private SdidModel currentSdid;
    private SdidModel previousSdid;

    public static class SdidModel {
        private final SdidSource source;
        private final String value;

        public enum SdidSource {
            custom,
            resolved
        }

        SdidModel(String str, SdidSource sdidSource) {
            this.value = str;
            this.source = sdidSource;
        }

        public SdidSource getSource() {
            return this.source;
        }

        public String getValue() {
            return this.value;
        }
    }

    public static DeviceIDManager getInstance() {
        if (instance == null) {
            instance = new DeviceIDManager();
        }
        return instance;
    }

    private void loadPreviousSdidForComparison(Context context) {
        this.previousSdid = getActualSdid(ConfigManager.getInstance(), context);
        logger.debug("loaded previous sdid for comparison");
    }

    private SdidModel pickActualSdidModel(ConfigManager configManager, Context context) {
        try {
            if (context == null) {
                logger.debug("failed to pick actual sdid model because context is null");
                return null;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(Constants.PREF_SESSION, 0);
            String string = sharedPreferences.getString(Constants.CUSTOM_SDID_KEY, null);
            if (!Utils.isEmptyOrNull(string)) {
                logger.debug("returning persisted custom sdid from prefs");
                return new SdidModel(string, SdidModel.SdidSource.custom);
            }
            String string2 = sharedPreferences.getString(Constants.PREF_SINGULAR_DEVICE_ID_KEY, null);
            if (!Utils.isEmptyOrNull(string2)) {
                logger.debug("returning persisted resolved sdid from prefs");
                return new SdidModel(string2, SdidModel.SdidSource.resolved);
            }
            boolean zWasCustomSdidProvided = wasCustomSdidProvided();
            boolean zIsSetSdidEnabled = configManager.isSetSdidEnabled();
            if (zWasCustomSdidProvided && zIsSetSdidEnabled) {
                SingularLog singularLog = logger;
                singularLog.debug("persisting custom set sdid to prefs");
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(Constants.CUSTOM_SDID_KEY, this.candidateCustomSdid.getValue());
                editorEdit.commit();
                singularLog.debug("returning custom set sdid");
                return this.candidateCustomSdid;
            }
            String resolvedSdid = configManager.getResolvedSdid();
            if (Utils.isEmptyOrNull(resolvedSdid)) {
                logger.debug("returning null - can't pick an actual valid SDID.");
                return null;
            }
            SingularLog singularLog2 = logger;
            singularLog2.debug("persisting resolved sdid to prefs");
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.putString(Constants.PREF_SINGULAR_DEVICE_ID_KEY, resolvedSdid);
            editorEdit2.commit();
            singularLog2.debug("returning resolved sdid from config");
            return new SdidModel(resolvedSdid, SdidModel.SdidSource.resolved);
        } catch (Throwable th) {
            logger.error("caught throwable during pick actual sdid model. returning null: " + Utils.formatException(th));
            return null;
        }
    }

    private void setCandidateCustomSdid(SingularInstance singularInstance) {
        if (getActualSdid(ConfigManager.getInstance(), singularInstance.getContext()) != null) {
            logger.debug("ignoring set candidate custom sdid because one exists.");
            return;
        }
        String str = singularInstance.getSingularConfig().customSdid;
        if (Utils.isEmptyOrNull(str)) {
            this.candidateCustomSdid = null;
            logger.debug("setting candidate custom sdid to null");
            return;
        }
        this.candidateCustomSdid = new SdidModel(str, SdidModel.SdidSource.custom);
        logger.debug("setting candidate custom sdid: " + str);
    }

    public SdidModel getActualSdid(ConfigManager configManager, Context context) {
        if (this.currentSdid == null) {
            logger.debug("current sdid is null, trying to pick actual sdid model");
            this.currentSdid = pickActualSdidModel(configManager, context);
        }
        return this.currentSdid;
    }

    public boolean isCurrentSdidNewComparedToPrevious(Context context) {
        SdidModel actualSdid = getActualSdid(ConfigManager.getInstance(), context);
        boolean z10 = this.previousSdid == null && actualSdid != null;
        this.previousSdid = actualSdid;
        SingularLog singularLog = logger;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("is fresh sdid = ");
        sb2.append(z10 ? "true" : TJAdUnitConstants.String.FALSE);
        singularLog.debug(sb2.toString());
        return z10;
    }

    public void setup(SingularInstance singularInstance) {
        loadPreviousSdidForComparison(singularInstance.getContext());
        getInstance().setCandidateCustomSdid(singularInstance);
    }

    public boolean wasCustomSdidProvided() {
        return this.candidateCustomSdid != null;
    }
}
