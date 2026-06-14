package com.helpshift.util;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import c4.d;
import com.helpshift.AndroidOSUtil;
import com.helpshift.log.HSLogger;
import com.ironsource.D5;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ResourceCacheUtil {
    public static WebResourceResponse getWebResourceResponse(d dVar, WebResourceRequest webResourceRequest) {
        if (AndroidOSUtil.currentOSAPILevel() < 21) {
            return null;
        }
        Uri url = webResourceRequest.getUrl();
        String path = url.getPath();
        String query = url.getQuery();
        InputStream inputStreamFetchCachedResourceStream = dVar.fetchCachedResourceStream(webResourceRequest.getUrl().toString(), path, query, webResourceRequest.getRequestHeaders());
        if (inputStreamFetchCachedResourceStream == null) {
            HSLogger.e("ResCacheUtil", "Error in receiving response for intercepted request to be cached- " + url + " \n Path: " + path + "\n Query: " + query);
            return null;
        }
        String resourceMimeType = dVar.getResourceMimeType(path, query);
        Map<String, String> cachedResponseHeadersForResource = dVar.getCachedResponseHeadersForResource(path, query);
        HSLogger.d("ResCacheUtil", "Response received for intercepted request to be cached- " + url + " MimeType:" + resourceMimeType);
        return new WebResourceResponse(resourceMimeType, D5.N, 200, "OK", cachedResponseHeadersForResource, inputStreamFetchCachedResourceStream);
    }
}
