package com.gameloft.adsmanager.Incentivized;

import com.gameloft.adsmanager.BaseAdsProvider;
import com.gameloft.adsmanager.JavaUtils;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseIncentivizedObject implements IncentivizedObjectAPIInterface, IncentivizedObjectInterface {
    private BaseAdsProvider m_provider;
    private boolean m_onDisplay = false;
    private String m_adsLocation = "";

    public BaseIncentivizedObject(BaseAdsProvider baseAdsProvider) {
        this.m_provider = baseAdsProvider;
    }

    @Override // com.gameloft.adsmanager.Incentivized.IncentivizedObjectInterface
    public abstract /* synthetic */ void Close();

    public void CloseInternal() {
        try {
            Close();
        } catch (Exception e10) {
            JavaUtils.LogException("BaseIncentivizedObject.java", "CloseInternal", e10);
        }
    }

    @Override // com.gameloft.adsmanager.Incentivized.IncentivizedObjectInterface
    public abstract /* synthetic */ void Destroy();

    public void DestroyInternal() {
        try {
            Destroy();
        } catch (Exception e10) {
            JavaUtils.LogException("BaseIncentivizedObject.java", "DestroyInternal", e10);
        }
    }

    @Override // com.gameloft.adsmanager.Incentivized.IncentivizedObjectInterface
    public abstract /* synthetic */ boolean IsValid();

    public boolean IsValidInternal() {
        try {
            return IsValid();
        } catch (Exception e10) {
            JavaUtils.LogException("BaseIncentivizedObject.java", "IsValidInternal", e10);
            return false;
        }
    }

    @Override // com.gameloft.adsmanager.Incentivized.IncentivizedObjectAPIInterface
    public void OnClick(String str) {
        this.m_provider.OnIncentivizedClicked(this.m_adsLocation, str);
    }

    @Override // com.gameloft.adsmanager.Incentivized.IncentivizedObjectAPIInterface
    public void OnClose(String str) {
        this.m_onDisplay = false;
        this.m_provider.OnIncentivizedClosed(this.m_adsLocation, str);
    }

    @Override // com.gameloft.adsmanager.Incentivized.IncentivizedObjectAPIInterface
    public void OnDisplay(String str) {
        this.m_onDisplay = true;
        this.m_provider.OnIncentivizedOnScreen(this.m_adsLocation, str);
    }

    @Override // com.gameloft.adsmanager.Incentivized.IncentivizedObjectAPIInterface
    public void OnReward(String str, boolean z10, String str2) {
        this.m_provider.OnIncentivizedReward(str, z10, this.m_adsLocation, str2);
    }

    @Override // com.gameloft.adsmanager.Incentivized.IncentivizedObjectAPIInterface
    public void OnShowError(int i10, String str) {
        this.m_onDisplay = false;
        this.m_provider.OnIncentivizedShowError(i10, this.m_adsLocation, str);
    }

    @Override // com.gameloft.adsmanager.Incentivized.IncentivizedObjectInterface
    public abstract /* synthetic */ void Show(String str, String str2, String str3);

    public void ShowInternal(String str, String str2, String str3) {
        if (this.m_onDisplay) {
            JavaUtils.AdsManagerLogError("BaseIncentivizedObject.java", "ShowInternal", "Trying to show on screen incentivized");
            return;
        }
        this.m_adsLocation = str;
        try {
            Show(str, str2, str3);
        } catch (Exception e10) {
            JavaUtils.LogException("BaseIncentivizedObject.java", "ShowInternal", e10);
        }
    }
}
