package io.bidmachine.rendering.model;

import android.webkit.MimeTypeMap;
import io.bidmachine.rendering.internal.h;
import io.bidmachine.util.Utils;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.i;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class MediaSource {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f64633b = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DeliveryType f64634a;

    public static final class Companion {

        static final class a extends Lambda implements l {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final a f64635l = new a();

            a() {
                super(1);
            }

            @Override // oc.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Utils.getValidUrl(it);
            }
        }

        static final class b extends Lambda implements l {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final b f64636l = new b();

            b() {
                super(1);
            }

            @Override // oc.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(Utils.isHttpUrl(it));
            }
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        @Nullable
        public final MediaSource from(@Nullable String str) {
            MediaSource mediaSourceFromDefaultSettings = fromDefaultSettings(str);
            if (mediaSourceFromDefaultSettings != null) {
                return mediaSourceFromDefaultSettings;
            }
            MediaSource mediaSourceFromUrl = fromUrl(str);
            if (mediaSourceFromUrl != null) {
                return mediaSourceFromUrl;
            }
            if (str != null) {
                return fromBase64(str);
            }
            return null;
        }

        @Nullable
        public final MediaSource fromBase64(@Nullable String str) {
            if (str == null) {
                return null;
            }
            if (j.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return new Base64MediaSource(str);
            }
            return null;
        }

        @Nullable
        public final MediaSource fromDefaultSettings(@Nullable String str) {
            try {
                String strA = h.f63985a.a(str);
                if (strA != null) {
                    return MediaSource.f64633b.fromBase64(strA);
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        @Nullable
        public final MediaSource fromUrl(@Nullable String str) {
            if (str == null) {
                return null;
            }
            return fromUrls(b0.listOf(str));
        }

        @Nullable
        public final MediaSource fromUrls(@NotNull List<String> input) {
            boolean zContentEquals;
            Intrinsics.checkNotNullParameter(input, "input");
            List list = i.toList(i.filter(i.mapNotNull(b0.asSequence(input), a.f64635l), b.f64636l));
            Object obj = null;
            if (list.isEmpty()) {
                return null;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                try {
                    zContentEquals = j.contentEquals(MimeTypeMap.getFileExtensionFromUrl((String) next), "m3u8", true);
                } catch (Throwable unused) {
                    zContentEquals = false;
                }
                if (zContentEquals) {
                    obj = next;
                    break;
                }
            }
            String str = (String) obj;
            return str != null ? new UrlMediaSource(str, DeliveryType.STREAM) : new UrlMediaSource((List<String>) list, DeliveryType.PRELOAD);
        }

        private Companion() {
        }
    }

    public enum DeliveryType {
        PRELOAD,
        STREAM
    }

    public /* synthetic */ MediaSource(DeliveryType deliveryType, kotlin.jvm.internal.l lVar) {
        this(deliveryType);
    }

    @Nullable
    public static final MediaSource from(@Nullable String str) {
        return f64633b.from(str);
    }

    @Nullable
    public static final MediaSource fromBase64(@Nullable String str) {
        return f64633b.fromBase64(str);
    }

    @Nullable
    public static final MediaSource fromDefaultSettings(@Nullable String str) {
        return f64633b.fromDefaultSettings(str);
    }

    @Nullable
    public static final MediaSource fromUrl(@Nullable String str) {
        return f64633b.fromUrl(str);
    }

    @Nullable
    public static final MediaSource fromUrls(@NotNull List<String> list) {
        return f64633b.fromUrls(list);
    }

    @NotNull
    public DeliveryType getDeliveryType() {
        return this.f64634a;
    }

    private MediaSource(DeliveryType deliveryType) {
        this.f64634a = deliveryType;
    }
}
