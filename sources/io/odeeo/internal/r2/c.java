package io.odeeo.internal.r2;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import io.odeeo.internal.q2.f;
import java.io.IOException;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes10.dex */
public final class c<T> implements f<ResponseBody, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gson f74807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypeAdapter<T> f74808b;

    public c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f74807a = gson;
        this.f74808b = typeAdapter;
    }

    @Override // io.odeeo.internal.q2.f
    public T convert(ResponseBody responseBody) throws IOException {
        JsonReader jsonReaderNewJsonReader = this.f74807a.newJsonReader(responseBody.charStream());
        try {
            T t10 = this.f74808b.read2(jsonReaderNewJsonReader);
            if (jsonReaderNewJsonReader.peek() == JsonToken.END_DOCUMENT) {
                return t10;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
