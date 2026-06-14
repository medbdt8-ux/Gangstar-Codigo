package com.tapjoy;

import androidx.annotation.VisibleForTesting;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class TJPlacementData implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f53055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f53056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f53057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f53058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f53059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f53060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f53061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f53062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f53063i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f53065k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f53064j = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f53066l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f53067m = false;

    public TJPlacementData(String str, String str2, String str3, String str4, String str5) {
        setBaseURL(str);
        this.f53055a = str2;
        this.f53059e = str3;
        this.f53056b = str4;
        this.f53063i = str5;
    }

    public String getBaseURL() {
        String str = this.f53057c;
        if (str == null || str.isEmpty()) {
            return "";
        }
        String str2 = this.f53057c;
        return str2.substring(0, str2.indexOf(47, str2.indexOf("//") + 3));
    }

    public String getContentViewId() {
        return this.f53063i;
    }

    public String getHttpResponse() {
        return this.f53056b;
    }

    public String getKey() {
        return this.f53055a;
    }

    public String getPlacementName() {
        return this.f53059e;
    }

    public String getRedirectURL() {
        return this.f53061g;
    }

    public Long getRequestExpiration() {
        return Long.valueOf(this.f53058d);
    }

    public boolean hasProgressSpinner() {
        return this.f53060f;
    }

    public boolean isDidIncrementCache() {
        return this.f53066l;
    }

    public boolean isDidIncrementPreRender() {
        return this.f53067m;
    }

    public boolean isPreloadDisabled() {
        return this.f53064j;
    }

    public boolean isPrerenderingRequested() {
        return this.f53062h;
    }

    public void setBaseURL(String str) {
        this.f53057c = str;
    }

    public void setContentViewId(String str) {
        this.f53063i = str;
    }

    public void setDidIncrementCache(boolean z10) {
        this.f53066l = z10;
    }

    public void setDidIncrementPreRender(boolean z10) {
        this.f53067m = z10;
    }

    public void setHandleDismissOnPause(boolean z10) {
        this.f53065k = z10;
    }

    public void setHasProgressSpinner(boolean z10) {
        this.f53060f = z10;
    }

    public void setHttpResponse(String str) {
        this.f53056b = str;
    }

    public void setKey(String str) {
        this.f53055a = str;
    }

    public void setPlacementName(String str) {
        this.f53059e = str;
    }

    public void setPreloadDisabled(boolean z10) {
        this.f53064j = z10;
    }

    public void setPrerenderingRequested(boolean z10) {
        this.f53062h = z10;
    }

    public void setRedirectURL(String str) {
        this.f53061g = str;
    }

    public void setRequestExpiration(Long l10) {
        this.f53058d = l10.longValue();
    }

    public boolean shouldHandleDismissOnPause() {
        return this.f53065k;
    }

    public TJPlacementData(String str, String str2) {
        this.f53055a = str;
        this.f53057c = str2;
    }

    @VisibleForTesting
    public TJPlacementData() {
    }
}
