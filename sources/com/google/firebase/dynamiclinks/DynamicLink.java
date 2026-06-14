package com.google.firebase.dynamiclinks;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.facebook.appevents.UserDataStore;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.dynamiclinks.internal.FirebaseDynamicLinksImpl;
import com.ironsource.N6;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class DynamicLink {
    private final Bundle builderParameters;

    @Deprecated
    public static final class AndroidParameters {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f29594a;

        private AndroidParameters(Bundle bundle) {
            this.f29594a = bundle;
        }

        @Deprecated
        public static final class Builder {
            private final Bundle parameters;

            @Deprecated
            public Builder() {
                if (FirebaseApp.getInstance() == null) {
                    throw new IllegalStateException("FirebaseApp not initialized.");
                }
                Bundle bundle = new Bundle();
                this.parameters = bundle;
                bundle.putString("apn", FirebaseApp.getInstance().getApplicationContext().getPackageName());
            }

            @NonNull
            @Deprecated
            public AndroidParameters build() {
                return new AndroidParameters(this.parameters);
            }

            @NonNull
            @Deprecated
            public Uri getFallbackUrl() {
                Uri uri = (Uri) this.parameters.getParcelable("afl");
                return uri == null ? Uri.EMPTY : uri;
            }

            @Deprecated
            public int getMinimumVersion() {
                return this.parameters.getInt("amv");
            }

            @NonNull
            @Deprecated
            public Builder setFallbackUrl(@NonNull Uri uri) {
                this.parameters.putParcelable("afl", uri);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setMinimumVersion(int i10) {
                this.parameters.putInt("amv", i10);
                return this;
            }

            @Deprecated
            public Builder(@NonNull String str) {
                Bundle bundle = new Bundle();
                this.parameters = bundle;
                bundle.putString("apn", str);
            }
        }
    }

    @Deprecated
    public static final class GoogleAnalyticsParameters {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Bundle f29595a;

        @Deprecated
        public static final class Builder {
            private final Bundle parameters;

            @Deprecated
            public Builder() {
                this.parameters = new Bundle();
            }

            @NonNull
            @Deprecated
            public GoogleAnalyticsParameters build() {
                return new GoogleAnalyticsParameters(this.parameters);
            }

            @NonNull
            @Deprecated
            public String getCampaign() {
                return this.parameters.getString("utm_campaign", "");
            }

            @NonNull
            @Deprecated
            public String getContent() {
                return this.parameters.getString("utm_content", "");
            }

            @NonNull
            @Deprecated
            public String getMedium() {
                return this.parameters.getString("utm_medium", "");
            }

            @NonNull
            @Deprecated
            public String getSource() {
                return this.parameters.getString("utm_source", "");
            }

            @NonNull
            @Deprecated
            public String getTerm() {
                return this.parameters.getString("utm_term", "");
            }

            @NonNull
            @Deprecated
            public Builder setCampaign(@NonNull String str) {
                this.parameters.putString("utm_campaign", str);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setContent(@NonNull String str) {
                this.parameters.putString("utm_content", str);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setMedium(@NonNull String str) {
                this.parameters.putString("utm_medium", str);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setSource(@NonNull String str) {
                this.parameters.putString("utm_source", str);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setTerm(@NonNull String str) {
                this.parameters.putString("utm_term", str);
                return this;
            }

            @Deprecated
            public Builder(@NonNull String str, @NonNull String str2, @NonNull String str3) {
                Bundle bundle = new Bundle();
                this.parameters = bundle;
                bundle.putString("utm_source", str);
                bundle.putString("utm_medium", str2);
                bundle.putString("utm_campaign", str3);
            }
        }

        private GoogleAnalyticsParameters(Bundle bundle) {
            this.f29595a = bundle;
        }
    }

    @Deprecated
    public static final class IosParameters {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f29596a;

        @Deprecated
        public static final class Builder {
            private final Bundle parameters;

            @Deprecated
            public Builder(@NonNull String str) {
                Bundle bundle = new Bundle();
                this.parameters = bundle;
                bundle.putString("ibi", str);
            }

            @NonNull
            @Deprecated
            public IosParameters build() {
                return new IosParameters(this.parameters);
            }

            @NonNull
            @Deprecated
            public String getAppStoreId() {
                return this.parameters.getString("isi", "");
            }

            @NonNull
            @Deprecated
            public String getCustomScheme() {
                return this.parameters.getString("ius", "");
            }

            @NonNull
            @Deprecated
            public String getIpadBundleId() {
                return this.parameters.getString("ipbi", "");
            }

            @NonNull
            @Deprecated
            public Uri getIpadFallbackUrl() {
                Uri uri = (Uri) this.parameters.getParcelable("ipfl");
                return uri == null ? Uri.EMPTY : uri;
            }

            @NonNull
            @Deprecated
            public String getMinimumVersion() {
                return this.parameters.getString("imv", "");
            }

            @NonNull
            @Deprecated
            public Builder setAppStoreId(@NonNull String str) {
                this.parameters.putString("isi", str);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setCustomScheme(@NonNull String str) {
                this.parameters.putString("ius", str);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setFallbackUrl(@NonNull Uri uri) {
                this.parameters.putParcelable("ifl", uri);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setIpadBundleId(@NonNull String str) {
                this.parameters.putString("ipbi", str);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setIpadFallbackUrl(@NonNull Uri uri) {
                this.parameters.putParcelable("ipfl", uri);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setMinimumVersion(@NonNull String str) {
                this.parameters.putString("imv", str);
                return this;
            }
        }

        private IosParameters(Bundle bundle) {
            this.f29596a = bundle;
        }
    }

    @Deprecated
    public static final class ItunesConnectAnalyticsParameters {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f29597a;

        @Deprecated
        public static final class Builder {
            private final Bundle parameters = new Bundle();

            @Deprecated
            public Builder() {
            }

            @NonNull
            @Deprecated
            public ItunesConnectAnalyticsParameters build() {
                return new ItunesConnectAnalyticsParameters(this.parameters);
            }

            @NonNull
            @Deprecated
            public String getAffiliateToken() {
                return this.parameters.getString("at", "");
            }

            @NonNull
            @Deprecated
            public String getCampaignToken() {
                return this.parameters.getString(UserDataStore.CITY, "");
            }

            @NonNull
            @Deprecated
            public String getProviderToken() {
                return this.parameters.getString("pt", "");
            }

            @NonNull
            @Deprecated
            public Builder setAffiliateToken(@NonNull String str) {
                this.parameters.putString("at", str);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setCampaignToken(@NonNull String str) {
                this.parameters.putString(UserDataStore.CITY, str);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setProviderToken(@NonNull String str) {
                this.parameters.putString("pt", str);
                return this;
            }
        }

        private ItunesConnectAnalyticsParameters(Bundle bundle) {
            this.f29597a = bundle;
        }
    }

    @Deprecated
    public static final class NavigationInfoParameters {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f29598a;

        @Deprecated
        public static final class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Bundle f29599a = new Bundle();

            @Deprecated
            public Builder() {
            }

            @NonNull
            @Deprecated
            public NavigationInfoParameters build() {
                return new NavigationInfoParameters(this.f29599a);
            }

            public boolean getForcedRedirectEnabled() {
                return this.f29599a.getInt("efr") == 1;
            }

            @NonNull
            @Deprecated
            public Builder setForcedRedirectEnabled(boolean z10) {
                this.f29599a.putInt("efr", z10 ? 1 : 0);
                return this;
            }
        }

        private NavigationInfoParameters(Bundle bundle) {
            this.f29598a = bundle;
        }
    }

    @Deprecated
    public static final class SocialMetaTagParameters {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f29600a;

        @Deprecated
        public static final class Builder {
            private final Bundle parameters = new Bundle();

            @Deprecated
            public Builder() {
            }

            @NonNull
            @Deprecated
            public SocialMetaTagParameters build() {
                return new SocialMetaTagParameters(this.parameters);
            }

            @NonNull
            @Deprecated
            public String getDescription() {
                return this.parameters.getString(N6.f35455z0, "");
            }

            @NonNull
            @Deprecated
            public Uri getImageUrl() {
                Uri uri = (Uri) this.parameters.getParcelable("si");
                return uri == null ? Uri.EMPTY : uri;
            }

            @NonNull
            @Deprecated
            public String getTitle() {
                return this.parameters.getString("st", "");
            }

            @NonNull
            @Deprecated
            public Builder setDescription(@NonNull String str) {
                this.parameters.putString(N6.f35455z0, str);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setImageUrl(@NonNull Uri uri) {
                this.parameters.putParcelable("si", uri);
                return this;
            }

            @NonNull
            @Deprecated
            public Builder setTitle(@NonNull String str) {
                this.parameters.putString("st", str);
                return this;
            }
        }

        private SocialMetaTagParameters(Bundle bundle) {
            this.f29600a = bundle;
        }
    }

    DynamicLink(Bundle bundle) {
        this.builderParameters = bundle;
    }

    @NonNull
    @Deprecated
    public Uri getUri() {
        return FirebaseDynamicLinksImpl.createDynamicLink(this.builderParameters);
    }

    @Deprecated
    public static final class Builder {
        private static final String APP_GOO_GL_PATTERN = "(https:\\/\\/)?[a-z0-9]{3,}\\.app\\.goo\\.gl$";
        public static final String KEY_API_KEY = "apiKey";

        @VisibleForTesting
        public static final String KEY_DOMAIN = "domain";
        public static final String KEY_DOMAIN_URI_PREFIX = "domainUriPrefix";
        public static final String KEY_DYNAMIC_LINK = "dynamicLink";
        public static final String KEY_DYNAMIC_LINK_PARAMETERS = "parameters";

        @VisibleForTesting
        public static final String KEY_LINK = "link";
        public static final String KEY_SUFFIX = "suffix";
        private static final String PAGE_LINK_PATTERN = "(https:\\/\\/)?[a-z0-9]{3,}\\.page\\.link$";
        private static final String SCHEME_PREFIX = "https://";
        private final Bundle builderParameters;
        private final Bundle fdlParameters;
        private final FirebaseDynamicLinksImpl firebaseDynamicLinksImpl;

        public Builder(FirebaseDynamicLinksImpl firebaseDynamicLinksImpl) {
            this.firebaseDynamicLinksImpl = firebaseDynamicLinksImpl;
            Bundle bundle = new Bundle();
            this.builderParameters = bundle;
            bundle.putString(KEY_API_KEY, firebaseDynamicLinksImpl.getFirebaseApp().getOptions().getApiKey());
            Bundle bundle2 = new Bundle();
            this.fdlParameters = bundle2;
            bundle.putBundle(KEY_DYNAMIC_LINK_PARAMETERS, bundle2);
        }

        private void verifyApiKey() {
            if (this.builderParameters.getString(KEY_API_KEY) == null) {
                throw new IllegalArgumentException("Missing API key. Set with setApiKey().");
            }
        }

        @NonNull
        @Deprecated
        public DynamicLink buildDynamicLink() {
            FirebaseDynamicLinksImpl.verifyDomainUriPrefix(this.builderParameters);
            return new DynamicLink(this.builderParameters);
        }

        @NonNull
        @Deprecated
        public Task<ShortDynamicLink> buildShortDynamicLink() {
            verifyApiKey();
            return this.firebaseDynamicLinksImpl.createShortDynamicLink(this.builderParameters);
        }

        @NonNull
        @Deprecated
        public String getDomainUriPrefix() {
            return this.builderParameters.getString(KEY_DOMAIN_URI_PREFIX, "");
        }

        @NonNull
        @Deprecated
        public Uri getLink() {
            Uri uri = (Uri) this.fdlParameters.getParcelable("link");
            return uri == null ? Uri.EMPTY : uri;
        }

        @NonNull
        @Deprecated
        public Uri getLongLink() {
            Uri uri = (Uri) this.fdlParameters.getParcelable(KEY_DYNAMIC_LINK);
            return uri == null ? Uri.EMPTY : uri;
        }

        @NonNull
        @Deprecated
        public Builder setAndroidParameters(@NonNull AndroidParameters androidParameters) {
            this.fdlParameters.putAll(androidParameters.f29594a);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setDomainUriPrefix(@NonNull String str) {
            if (str.matches(APP_GOO_GL_PATTERN) || str.matches(PAGE_LINK_PATTERN)) {
                this.builderParameters.putString("domain", str.replace(SCHEME_PREFIX, ""));
            }
            this.builderParameters.putString(KEY_DOMAIN_URI_PREFIX, str);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setDynamicLinkDomain(@NonNull String str) {
            if (!str.matches(APP_GOO_GL_PATTERN) && !str.matches(PAGE_LINK_PATTERN)) {
                throw new IllegalArgumentException("Use setDomainUriPrefix() instead, setDynamicLinkDomain() is only applicable for *.page.link and *.app.goo.gl domains.");
            }
            this.builderParameters.putString("domain", str);
            this.builderParameters.putString(KEY_DOMAIN_URI_PREFIX, SCHEME_PREFIX + str);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setGoogleAnalyticsParameters(@NonNull GoogleAnalyticsParameters googleAnalyticsParameters) {
            this.fdlParameters.putAll(googleAnalyticsParameters.f29595a);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setIosParameters(@NonNull IosParameters iosParameters) {
            this.fdlParameters.putAll(iosParameters.f29596a);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setItunesConnectAnalyticsParameters(@NonNull ItunesConnectAnalyticsParameters itunesConnectAnalyticsParameters) {
            this.fdlParameters.putAll(itunesConnectAnalyticsParameters.f29597a);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setLink(@NonNull Uri uri) {
            this.fdlParameters.putParcelable("link", uri);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setLongLink(@NonNull Uri uri) {
            this.builderParameters.putParcelable(KEY_DYNAMIC_LINK, uri);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setNavigationInfoParameters(@NonNull NavigationInfoParameters navigationInfoParameters) {
            this.fdlParameters.putAll(navigationInfoParameters.f29598a);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setSocialMetaTagParameters(@NonNull SocialMetaTagParameters socialMetaTagParameters) {
            this.fdlParameters.putAll(socialMetaTagParameters.f29600a);
            return this;
        }

        @NonNull
        @Deprecated
        public Task<ShortDynamicLink> buildShortDynamicLink(int i10) {
            verifyApiKey();
            this.builderParameters.putInt(KEY_SUFFIX, i10);
            return this.firebaseDynamicLinksImpl.createShortDynamicLink(this.builderParameters);
        }
    }
}
