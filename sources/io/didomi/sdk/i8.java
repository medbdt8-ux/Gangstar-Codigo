package io.didomi.sdk;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import io.didomi.sdk.e0;
import java.io.InputStream;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i8 extends t<a, Bitmap> {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66082a;

        public a(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f66082a = url;
        }

        @NotNull
        public final String a() {
            return this.f66082a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f66082a, ((a) obj).f66082a);
        }

        public int hashCode() {
            return this.f66082a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Param(url=" + this.f66082a + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(@NotNull CoroutineDispatcher coroutineDispatcher) {
        super(coroutineDispatcher);
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
    }

    @Override // io.didomi.sdk.t
    public /* bridge */ /* synthetic */ Object a(a aVar, jc.c<? super e0<? extends Bitmap>> cVar) {
        return a2(aVar, (jc.c<? super e0<Bitmap>>) cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    protected Object a2(@NotNull a aVar, @NotNull jc.c<? super e0<Bitmap>> cVar) {
        if (kotlin.text.j.isBlank(aVar.a())) {
            return e0.f65594c.a("Url is empty");
        }
        try {
            InputStream inputStreamA = a(aVar.a());
            if (inputStreamA == null) {
                return e0.f65594c.a("Unable to load " + aVar.a());
            }
            Bitmap bitmapA = a(inputStreamA);
            if (bitmapA != null) {
                return e0.f65594c.a(bitmapA);
            }
            return e0.f65594c.a("Unable to decode " + aVar.a());
        } catch (Exception e10) {
            e0.a aVar2 = e0.f65594c;
            String message = e10.getMessage();
            if (message == null) {
                message = "Unable to load or decode " + aVar.a();
            }
            return aVar2.a(message);
        }
    }

    public final InputStream a(@NotNull String url) throws Exception {
        Intrinsics.checkNotNullParameter(url, "url");
        return new URL(url).openStream();
    }

    @Nullable
    public final Bitmap a(@NotNull InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        return BitmapFactory.decodeStream(inputStream);
    }
}
