package br.softpos.sdk;

import android.app.Activity;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.provider.Settings;
import android.util.Base64;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import br.softpos.sdk.Result;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SoftPos.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0002J\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lbr/softpos/sdk/SoftPos;", "", "activity", "Landroid/app/Activity;", "config", "Lbr/softpos/sdk/Config;", "(Landroid/app/Activity;Lbr/softpos/sdk/Config;)V", "nfc", "Landroid/nfc/NfcAdapter;", "kotlin.jvm.PlatformType", "compromised", "", "startPayment", "", "cents", "", "callback", "Lkotlin/Function1;", "Lbr/softpos/sdk/Result;", "transmit", "emv", "", "softpos-sdk_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class SoftPos {
    private final Activity activity;
    private final Config config;
    private final NfcAdapter nfc;

    public SoftPos(Activity activity, Config config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        this.activity = activity;
        this.config = config;
        this.nfc = NfcAdapter.getDefaultAdapter(this.activity);
        if (!(StringsKt.startsWith$default(this.config.getUrl(), "https://", false, 2, (Object) null) || StringsKt.startsWith$default(this.config.getUrl(), "http://192.168.1.109:8080/", false, 2, (Object) null))) {
            throw new IllegalArgumentException("Use HTTPS".toString());
        }
    }

    private final boolean compromised() {
        boolean z;
        if ((this.activity.getApplicationInfo().flags & 2) != 0 || Settings.Global.getInt(this.activity.getContentResolver(), "adb_enabled", 0) == 1) {
            return true;
        }
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"/system/bin/su", "/system/xbin/su", "/sbin/su"});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (new File((String) it.next()).exists()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        return z;
    }

    private static final void startPayment$done(final SoftPos softPos, final Function1<? super Result, Unit> function1, final Result result) {
        softPos.activity.runOnUiThread(new Runnable() { // from class: br.softpos.sdk.SoftPos$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SoftPos.startPayment$done$lambda$1(this.f$0, function1, result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPayment$done$lambda$1(SoftPos this$0, Function1 callback, Result r) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(r, "$r");
        NfcAdapter nfcAdapter = this$0.nfc;
        if (nfcAdapter != null) {
            nfcAdapter.disableReaderMode(this$0.activity);
        }
        callback.invoke(r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPayment$lambda$3(AtomicBoolean busy, SoftPos this$0, long j, Function1 callback, Tag tag) {
        Result.Failed failed;
        IsoDep isoDep;
        Intrinsics.checkNotNullParameter(busy, "$busy");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        if (!busy.compareAndSet(false, true)) {
            return;
        }
        try {
            isoDep = IsoDep.get(tag);
        } catch (IOException e) {
            failed = new Result.Failed("Falha de leitura ou rede; confira e tente de novo");
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "Erro";
            }
            failed = new Result.Failed(message);
        }
        if (isoDep == null) {
            throw new IllegalStateException("Cartão não suportado".toString());
        }
        IsoDep isoDep2 = isoDep;
        try {
            IsoDep isoDep3 = isoDep2;
            isoDep3.connect();
            isoDep3.setTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
            byte[] bArr = new EmvReader(isoDep3).read(j);
            CloseableKt.closeFinally(isoDep2, null);
            failed = this$0.transmit(bArr, j);
            startPayment$done(this$0, callback, failed);
        } finally {
        }
    }

    private final Result transmit(byte[] emv, long cents) throws JSONException, BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        Result.Done done;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        long jCurrentTimeMillis = System.currentTimeMillis();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKeyGenerateKey);
        byte[] bytes = (string + "|" + cents + "|" + jCurrentTimeMillis).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        cipher.updateAAD(bytes);
        try {
            byte[] bArrDoFinal = cipher.doFinal(emv);
            ArraysKt.fill$default(emv, (byte) 0, 0, 0, 6, (Object) null);
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(this.config.getServerPublicKey(), 0)));
            Cipher cipher2 = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
            cipher2.init(1, publicKeyGeneratePublic, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT));
            JSONObject jSONObjectPut = new JSONObject().put("txId", string).put("amount", cents).put("ts", jCurrentTimeMillis);
            byte[] bArrDoFinal2 = cipher2.doFinal(secretKeyGenerateKey.getEncoded());
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal2, "doFinal(...)");
            JSONObject jSONObjectPut2 = jSONObjectPut.put("key", transmit$b64(bArrDoFinal2));
            byte[] iv = cipher.getIV();
            Intrinsics.checkNotNullExpressionValue(iv, "getIV(...)");
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("iv", transmit$b64(iv));
            Intrinsics.checkNotNull(bArrDoFinal);
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("data", transmit$b64(bArrDoFinal));
            URLConnection uRLConnectionOpenConnection = new URL(this.config.getUrl()).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
                httpURLConnection.setRequestProperty("Content-Type", "application/json");
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    String string2 = jSONObjectPut4.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    byte[] bytes2 = string2.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    outputStream.write(bytes2);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                    if (httpURLConnection.getResponseCode() != 200) {
                        done = new Result.Failed("Servidor recusou (" + httpURLConnection.getResponseCode() + ")");
                    } else {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                        Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                        String text = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                        done = new Result.Done(Intrinsics.areEqual(new JSONObject(text).getString("code"), "00"), text);
                    }
                    return done;
                } finally {
                }
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (Throwable th) {
            ArraysKt.fill$default(emv, (byte) 0, 0, 0, 6, (Object) null);
            throw th;
        }
    }

    private static final String transmit$b64(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    public final void startPayment(final long cents, final Function1<? super Result, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!(1 <= cents && cents < 1000000000)) {
            startPayment$done(this, callback, new Result.Failed("Valor inválido"));
            return;
        }
        NfcAdapter nfcAdapter = this.nfc;
        if (!(nfcAdapter != null && nfcAdapter.isEnabled())) {
            startPayment$done(this, callback, new Result.Failed("Ative o NFC"));
        } else if (!this.config.getAllowDebug() && compromised()) {
            startPayment$done(this, callback, new Result.Failed("Dispositivo não confiável"));
        } else {
            final AtomicBoolean atomicBoolean = new AtomicBoolean();
            this.nfc.enableReaderMode(this.activity, new NfcAdapter.ReaderCallback() { // from class: br.softpos.sdk.SoftPos$$ExternalSyntheticLambda0
                @Override // android.nfc.NfcAdapter.ReaderCallback
                public final void onTagDiscovered(Tag tag) {
                    SoftPos.startPayment$lambda$3(atomicBoolean, this, cents, callback, tag);
                }
            }, 131, null);
        }
    }
}
