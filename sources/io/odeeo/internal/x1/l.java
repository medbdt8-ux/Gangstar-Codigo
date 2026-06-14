package io.odeeo.internal.x1;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import io.odeeo.internal.k2.v;
import io.odeeo.sdk.AdUnit;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f76309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final s f76310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f76311c;

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.network.PopUpImageController", f = "PopUpImageController.kt", i = {}, l = {TokenParametersOuterClass$TokenParameters.ADSERVICESVERSION_FIELD_NUMBER}, m = "fetchImageByUrl$odeeoSdk_release", n = {}, s = {})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f76312a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f76314c;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f76312a = obj;
            this.f76314c |= Integer.MIN_VALUE;
            return l.this.fetchImageByUrl$odeeoSdk_release(null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.network.PopUpImageController$loadImage$1", f = "PopUpImageController.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76315a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f76317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AdUnit.PopUpType f76318d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, AdUnit.PopUpType popUpType, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f76317c = str;
            this.f76318d = popUpType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return l.this.new b(this.f76317c, this.f76318d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76315a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                l lVar = l.this;
                String str = this.f76317c;
                AdUnit.PopUpType popUpType = this.f76318d;
                this.f76315a = 1;
                obj = lVar.a(str, popUpType, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Object bVar = (io.odeeo.internal.c.c) obj;
            l lVar2 = l.this;
            AdUnit.PopUpType popUpType2 = this.f76318d;
            String str2 = this.f76317c;
            if (bVar instanceof io.odeeo.internal.c.b) {
                Bitmap bitmap = (Bitmap) ((io.odeeo.internal.c.b) bVar).getValue();
                if (bitmap != null) {
                    SharedPreferences.Editor editor = lVar2.f76311c.edit();
                    v vVar = v.f72923a;
                    SharedPreferences sharedPreferences = lVar2.f76311c;
                    Intrinsics.checkNotNullExpressionValue(editor, "editor");
                    vVar.deleteAllWithPrefix(sharedPreferences, editor, popUpType2.getValue());
                    io.odeeo.internal.c.c cVarA = lVar2.a(str2, popUpType2, editor, bitmap);
                    if (cVarA instanceof io.odeeo.internal.c.b) {
                        editor.commit();
                    }
                }
                bVar = new io.odeeo.internal.c.b(kotlin.m.f77947a);
            } else if (!(bVar instanceof io.odeeo.internal.c.a)) {
                throw new NoWhenBranchMatchedException();
            }
            if (bVar instanceof io.odeeo.internal.c.b) {
                io.odeeo.internal.w1.b.f76269a.d("loadImage: success");
            }
            if (bVar instanceof io.odeeo.internal.c.a) {
                io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("loadImage: failure ", (Exception) ((io.odeeo.internal.c.a) bVar).getError()));
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public l(@NotNull k sdkApi, @NotNull s scope, @NotNull SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(sdkApi, "sdkApi");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.f76309a = sdkApi;
        this.f76310b = scope;
        this.f76311c = preferences;
    }

    public final io.odeeo.internal.c.c<SharedPreferences.Editor, Exception> a(String str, AdUnit.PopUpType popUpType, SharedPreferences.Editor editor, Bitmap bitmap) {
        try {
            io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("saveImage: ", str));
            return new io.odeeo.internal.c.b(editor.putString(a(str, popUpType), a(bitmap)));
        } catch (Exception e10) {
            return new io.odeeo.internal.c.a(e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchImageByUrl$odeeoSdk_release(@org.jetbrains.annotations.Nullable java.lang.String r5, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<android.graphics.Bitmap, ? extends java.lang.Exception>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.odeeo.internal.x1.l.a
            if (r0 == 0) goto L13
            r0 = r6
            io.odeeo.internal.x1.l$a r0 = (io.odeeo.internal.x1.l.a) r0
            int r1 = r0.f76314c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76314c = r1
            goto L18
        L13:
            io.odeeo.internal.x1.l$a r0 = new io.odeeo.internal.x1.l$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f76312a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f76314c
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L29
            goto L4d
        L29:
            r5 = move-exception
            goto L9f
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            io.odeeo.internal.w1.b r6 = io.odeeo.internal.w1.b.f76269a
            java.lang.String r2 = "fetchImageByUrl: "
            java.lang.String r2 = kotlin.jvm.internal.Intrinsics.stringPlus(r2, r5)
            r6.d(r2)
            io.odeeo.internal.x1.k r6 = r4.f76309a     // Catch: java.lang.Exception -> L29
            r0.f76314c = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r6 = r6.getImage(r5, r0)     // Catch: java.lang.Exception -> L29
            if (r6 != r1) goto L4d
            return r1
        L4d:
            io.odeeo.internal.q2.r r6 = (io.odeeo.internal.q2.r) r6     // Catch: java.lang.Exception -> L29
            boolean r5 = r6.isSuccessful()     // Catch: java.lang.Exception -> L29
            if (r5 != 0) goto L81
            io.odeeo.internal.c.a r5 = new io.odeeo.internal.c.a     // Catch: java.lang.Exception -> L29
            java.lang.Exception r0 = new java.lang.Exception     // Catch: java.lang.Exception -> L29
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L29
            r1.<init>()     // Catch: java.lang.Exception -> L29
            java.lang.String r2 = "fetchImageByUrl: response is not successful "
            r1.append(r2)     // Catch: java.lang.Exception -> L29
            int r2 = r6.code()     // Catch: java.lang.Exception -> L29
            r1.append(r2)     // Catch: java.lang.Exception -> L29
            r2 = 32
            r1.append(r2)     // Catch: java.lang.Exception -> L29
            okhttp3.ResponseBody r6 = r6.errorBody()     // Catch: java.lang.Exception -> L29
            r1.append(r6)     // Catch: java.lang.Exception -> L29
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Exception -> L29
            r0.<init>(r6)     // Catch: java.lang.Exception -> L29
            r5.<init>(r0)     // Catch: java.lang.Exception -> L29
            return r5
        L81:
            java.lang.Object r5 = r6.body()     // Catch: java.lang.Exception -> L29
            okhttp3.ResponseBody r5 = (okhttp3.ResponseBody) r5     // Catch: java.lang.Exception -> L29
            if (r5 != 0) goto L8b
            r5 = 0
            goto L8f
        L8b:
            byte[] r5 = r5.bytes()     // Catch: java.lang.Exception -> L29
        L8f:
            if (r5 != 0) goto L93
            r6 = -1
            goto L94
        L93:
            int r6 = r5.length     // Catch: java.lang.Exception -> L29
        L94:
            r0 = 0
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeByteArray(r5, r0, r6)     // Catch: java.lang.Exception -> L29
            io.odeeo.internal.c.b r6 = new io.odeeo.internal.c.b     // Catch: java.lang.Exception -> L29
            r6.<init>(r5)     // Catch: java.lang.Exception -> L29
            goto La4
        L9f:
            io.odeeo.internal.c.a r6 = new io.odeeo.internal.c.a
            r6.<init>(r5)
        La4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.x1.l.fetchImageByUrl$odeeoSdk_release(java.lang.String, jc.c):java.lang.Object");
    }

    public final void loadImage(@Nullable String str, @NotNull AdUnit.PopUpType popupType) {
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        BuildersKt__Builders_commonKt.launch$default(this.f76310b, null, null, new b(str, popupType, null), 3, null);
    }

    public final void showImage(@Nullable String str, @NotNull ImageView imageView, int i10, @NotNull WeakReference<LifecycleOwner> lifecycleOwner, @NotNull AdUnit.PopUpType popupType) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        Bitmap bitmapA = null;
        try {
            String string = this.f76311c.getString(a(str, popupType), null);
            if (string != null) {
                bitmapA = a(string);
            }
        } catch (Exception unused) {
        }
        LifecycleOwner lifecycleOwner2 = lifecycleOwner.get();
        if (lifecycleOwner2 != null && lifecycleOwner2.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            if (bitmapA != null) {
                imageView.setImageBitmap(bitmapA);
            } else {
                imageView.setImageResource(i10);
            }
        }
    }

    public final Object a(String str, AdUnit.PopUpType popUpType, jc.c<? super io.odeeo.internal.c.c<Bitmap, ? extends Exception>> cVar) {
        if (this.f76311c.getString(a(str, popUpType), null) == null) {
            return fetchImageByUrl$odeeoSdk_release(str, cVar);
        }
        io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("image cached: ", str));
        return new io.odeeo.internal.c.b(null);
    }

    public final String a(String str, AdUnit.PopUpType popUpType) {
        return Intrinsics.stringPlus(str, popUpType.getValue());
    }

    public final Bitmap a(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "decodeByteArray(bytes, 0, bytes.size)");
        return bitmapDecodeByteArray;
    }

    public final String a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(byteArray, Base64.DEFAULT)");
        return strEncodeToString;
    }
}
