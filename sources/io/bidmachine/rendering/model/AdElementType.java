package io.bidmachine.rendering.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum AdElementType implements j {
    Mraid(CampaignEx.JSON_KEY_MRAID),
    Video("video"),
    Image("image"),
    Label("label"),
    Countdown("countdown"),
    Progress("progress");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64463b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64471a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final AdElementType get(@Nullable String str) {
            return (AdElementType) UtilsKt.find(AdElementType.values(), str);
        }

        private a() {
        }
    }

    AdElementType(String str) {
        this.f64471a = str;
    }

    @Nullable
    public static final AdElementType get(@Nullable String str) {
        return f64463b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64471a;
    }
}
