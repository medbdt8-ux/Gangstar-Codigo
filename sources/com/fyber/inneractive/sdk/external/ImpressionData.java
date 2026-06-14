package com.fyber.inneractive.sdk.external;

/* JADX INFO: loaded from: classes5.dex */
public class ImpressionData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Pricing f15494a = new Pricing();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Video f15495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f15496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f15497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f15498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f15499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f15500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f15501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f15502i;

    public static class Pricing {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f15503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f15504b;

        public String getCurrency() {
            return this.f15504b;
        }

        public double getValue() {
            return this.f15503a;
        }

        public void setValue(double d10) {
            this.f15503a = d10;
        }

        public String toString() {
            return "Pricing{value=" + this.f15503a + ", currency='" + this.f15504b + "'}";
        }
    }

    public static class Video {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f15505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f15506b;

        public Video(boolean z10, long j10) {
            this.f15505a = z10;
            this.f15506b = j10;
        }

        public long getDuration() {
            return this.f15506b;
        }

        public boolean isSkippable() {
            return this.f15505a;
        }

        public String toString() {
            return "Video{skippable=" + this.f15505a + ", duration=" + this.f15506b + '}';
        }
    }

    public String getAdvertiserDomain() {
        return this.f15502i;
    }

    public String getCampaignId() {
        return this.f15501h;
    }

    public String getCountry() {
        return this.f15498e;
    }

    public String getCreativeId() {
        return this.f15500g;
    }

    public Long getDemandId() {
        return this.f15497d;
    }

    public String getDemandSource() {
        return this.f15496c;
    }

    public String getImpressionId() {
        return this.f15499f;
    }

    public Pricing getPricing() {
        return this.f15494a;
    }

    public Video getVideo() {
        return this.f15495b;
    }

    public void setAdvertiserDomain(String str) {
        this.f15502i = str;
    }

    public void setCampaignId(String str) {
        this.f15501h = str;
    }

    public void setCountry(String str) {
        this.f15498e = str;
    }

    public void setCpmValue(String str) {
        double d10;
        try {
            d10 = Double.parseDouble(str);
        } catch (Exception unused) {
            d10 = 0.0d;
        }
        this.f15494a.f15503a = d10;
    }

    public void setCreativeId(String str) {
        this.f15500g = str;
    }

    public void setCurrency(String str) {
        this.f15494a.f15504b = str;
    }

    public void setDemandId(Long l10) {
        this.f15497d = l10;
    }

    public void setDemandSource(String str) {
        this.f15496c = str;
    }

    public void setDuration(long j10) {
        this.f15495b.f15506b = j10;
    }

    public void setImpressionId(String str) {
        this.f15499f = str;
    }

    public void setPricing(Pricing pricing) {
        this.f15494a = pricing;
    }

    public void setVideo(Video video) {
        this.f15495b = video;
    }

    public String toString() {
        return "ImpressionData{pricing=" + this.f15494a + ", video=" + this.f15495b + ", demandSource='" + this.f15496c + "', country='" + this.f15498e + "', impressionId='" + this.f15499f + "', creativeId='" + this.f15500g + "', campaignId='" + this.f15501h + "', advertiserDomain='" + this.f15502i + "'}";
    }
}
