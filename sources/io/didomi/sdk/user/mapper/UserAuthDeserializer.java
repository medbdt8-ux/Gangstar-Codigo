package io.didomi.sdk.user.mapper;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthWithEncryptionParams;
import io.didomi.sdk.user.model.UserAuthWithHashParams;
import io.didomi.sdk.user.model.UserAuthWithoutParams;
import io.didomi.sdk.xk;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UserAuthDeserializer implements JsonDeserializer<UserAuth> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f68120a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final String[] f68121b = {"algorithm", "secretId", "initializationVector"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final String[] f68122c = {"algorithm", "secretId", "digest"};

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    @Override // com.google.gson.JsonDeserializer
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public UserAuth deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) {
        UserAuth userAuth;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject asJsonObject = json.getAsJsonObject();
        if (!asJsonObject.has("id")) {
            throw new JsonParseException("Invalid UserAuth JSON");
        }
        Intrinsics.checkNotNull(asJsonObject);
        String[] strArr = f68121b;
        if (xk.b(asJsonObject, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            userAuth = (UserAuth) context.deserialize(asJsonObject, UserAuthWithEncryptionParams.class);
        } else {
            String[] strArr2 = f68122c;
            if (xk.b(asJsonObject, (String[]) Arrays.copyOf(strArr2, strArr2.length))) {
                userAuth = (UserAuth) context.deserialize(asJsonObject, UserAuthWithHashParams.class);
            } else {
                if (!Intrinsics.areEqual(typeOfT, UserAuth.class)) {
                    throw new JsonParseException("Invalid UserAuthParams JSON");
                }
                userAuth = (UserAuth) context.deserialize(asJsonObject, UserAuthWithoutParams.class);
            }
        }
        Intrinsics.checkNotNullExpressionValue(userAuth, "let(...)");
        return userAuth;
    }
}
