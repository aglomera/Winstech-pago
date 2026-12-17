package com.winstech.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.nfc.NfcAdapter;
import android.os.Build;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import br.softpos.sdk.Config;
import br.softpos.sdk.Result;
import br.softpos.sdk.SoftPos;
import com.winstech.app.MainActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0003J\u0012\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0015J\b\u0010\u001a\u001a\u00020\u0010H\u0014J\b\u0010\u001b\u001a\u00020\u001cH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/winstech/app/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "nfc", "Landroid/nfc/NfcAdapter;", "pedirPermissaoNotif", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "proximoId", "", "softPos", "Lbr/softpos/sdk/SoftPos;", "web", "Landroid/webkit/WebView;", "criarCanal", "", "enviarResultado", "result", "Lbr/softpos/sdk/Result;", "mostrarNotificacao", "titulo", "texto", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "temPermissaoNotif", "", "Bridge", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MainActivity extends AppCompatActivity {
    private static final String CANAL = "pagamentos";
    private NfcAdapter nfc;
    private final ActivityResultLauncher<String> pedirPermissaoNotif;
    private int proximoId = 100;
    private SoftPos softPos;
    private WebView web;

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007J\b\u0010\f\u001a\u00020\u0007H\u0007J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\u0007H\u0007¨\u0006\u0011"}, d2 = {"Lcom/winstech/app/MainActivity$Bridge;", "", "(Lcom/winstech/app/MainActivity;)V", "nfcEnabled", "", "nfcSupported", "openNfcSettings", "", "showNotification", "titulo", "", "texto", "startNfc", "startPayment", "cents", "", "stopNfc", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class Bridge {
        public Bridge() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void openNfcSettings$lambda$0(MainActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.startActivity(new Intent("android.settings.NFC_SETTINGS"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showNotification$lambda$1(MainActivity this$0, String titulo, String texto) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(titulo, "$titulo");
            Intrinsics.checkNotNullParameter(texto, "$texto");
            this$0.mostrarNotificacao(titulo, texto);
        }

        @JavascriptInterface
        public final boolean nfcEnabled() {
            NfcAdapter nfcAdapter = MainActivity.this.nfc;
            return nfcAdapter != null && nfcAdapter.isEnabled();
        }

        @JavascriptInterface
        public final boolean nfcSupported() {
            return MainActivity.this.nfc != null;
        }

        @JavascriptInterface
        public final void openNfcSettings() {
            MainActivity mainActivity = MainActivity.this;
            final MainActivity mainActivity2 = MainActivity.this;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.winstech.app.MainActivity$Bridge$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.Bridge.openNfcSettings$lambda$0(mainActivity2);
                }
            });
        }

        @JavascriptInterface
        public final void showNotification(final String titulo, final String texto) {
            Intrinsics.checkNotNullParameter(titulo, "titulo");
            Intrinsics.checkNotNullParameter(texto, "texto");
            MainActivity mainActivity = MainActivity.this;
            final MainActivity mainActivity2 = MainActivity.this;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.winstech.app.MainActivity$Bridge$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.Bridge.showNotification$lambda$1(mainActivity2, titulo, texto);
                }
            });
        }

        @JavascriptInterface
        public final void startNfc() {
        }

        @JavascriptInterface
        public final void startPayment(long cents) {
            SoftPos softPos = MainActivity.this.softPos;
            if (softPos == null) {
                Intrinsics.throwUninitializedPropertyAccessException("softPos");
                softPos = null;
            }
            final MainActivity mainActivity = MainActivity.this;
            softPos.startPayment(cents, new Function1<Result, Unit>() { // from class: com.winstech.app.MainActivity$Bridge$startPayment$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Result result) {
                    invoke2(result);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Result result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    mainActivity.enviarResultado(result);
                }
            });
        }

        @JavascriptInterface
        public final void stopNfc() {
            MainActivity mainActivity = MainActivity.this;
            NfcAdapter nfcAdapter = mainActivity.nfc;
            if (nfcAdapter != null) {
                nfcAdapter.disableReaderMode(mainActivity);
            }
        }
    }

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/winstech/app/MainActivity$onCreate$2", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.winstech.app.MainActivity$onCreate$2, reason: invalid class name */
    public static final class AnonymousClass2 extends OnBackPressedCallback {
        AnonymousClass2() {
            super(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void handleOnBackPressed$lambda$0(AnonymousClass2 this$0, MainActivity this$1, String str) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (Intrinsics.areEqual(str, "true")) {
                return;
            }
            this$0.setEnabled(false);
            this$1.getOnBackPressedDispatcher().onBackPressed();
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            WebView webView = MainActivity.this.web;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("web");
                webView = null;
            }
            final MainActivity mainActivity = MainActivity.this;
            webView.evaluateJavascript("(function(){return window.onBackKey?onBackKey():false})()", new ValueCallback() { // from class: com.winstech.app.MainActivity$onCreate$2$$ExternalSyntheticLambda0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    MainActivity.AnonymousClass2.handleOnBackPressed$lambda$0(this.f$0, mainActivity, (String) obj);
                }
            });
        }
    }

    public MainActivity() {
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.winstech.app.MainActivity$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                MainActivity.pedirPermissaoNotif$lambda$0((Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.pedirPermissaoNotif = activityResultLauncherRegisterForActivityResult;
    }

    private final void criarCanal() {
        NotificationChannel notificationChannel = new NotificationChannel(CANAL, "Pagamentos", 4);
        notificationChannel.setDescription("Pix recebidos e pagamentos com cartão");
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enviarResultado(final Result result) {
        runOnUiThread(new Runnable() { // from class: com.winstech.app.MainActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.enviarResultado$lambda$2(result, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enviarResultado$lambda$2(Result result, MainActivity this$0) {
        Intrinsics.checkNotNullParameter(result, "$result");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (result instanceof Result.Done) {
            String strQuote = JSONObject.quote(((Result.Done) result).getResponse());
            WebView webView = this$0.web;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("web");
                webView = null;
            }
            webView.evaluateJavascript("window.onPaymentResult&&onPaymentResult(" + ((Result.Done) result).getApproved() + "," + strQuote + ")", null);
            return;
        }
        if (result instanceof Result.Failed) {
            String strQuote2 = JSONObject.quote(((Result.Failed) result).getReason());
            WebView webView2 = this$0.web;
            if (webView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("web");
                webView2 = null;
            }
            webView2.evaluateJavascript("window.onPaymentError&&onPaymentError(" + strQuote2 + ")", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mostrarNotificacao(String titulo, String texto) {
        if (temPermissaoNotif()) {
            Notification notificationBuild = new NotificationCompat.Builder(this, CANAL).setSmallIcon(R.drawable.ic_notify).setContentTitle(titulo).setContentText(texto).setPriority(1).setAutoCancel(true).build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this);
            int i = this.proximoId;
            this.proximoId = i + 1;
            notificationManagerCompatFrom.notify(i, notificationBuild);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pedirPermissaoNotif$lambda$0(Boolean bool) {
    }

    private final boolean temPermissaoNotif() {
        return Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.nfc = NfcAdapter.getDefaultAdapter(this);
        this.softPos = new SoftPos(this, new Config(BuildConfig.SOFTPOS_URL, BuildConfig.SOFTPOS_SERVER_PUBLIC_KEY, BuildConfig.DEBUG));
        criarCanal();
        WebView webView = new WebView(this);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setBackgroundColor(-722948);
        webView.addJavascriptInterface(new Bridge(), "Android");
        webView.loadUrl("file:///android_asset/index.html");
        this.web = webView;
        WebView webView2 = this.web;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("web");
            webView2 = null;
        }
        setContentView(webView2);
        if (Build.VERSION.SDK_INT >= 33 && !temPermissaoNotif()) {
            this.pedirPermissaoNotif.launch("android.permission.POST_NOTIFICATIONS");
        }
        getOnBackPressedDispatcher().addCallback(this, new AnonymousClass2());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.web != null) {
            WebView webView = this.web;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("web");
                webView = null;
            }
            webView.evaluateJavascript("window.onResumeApp&&onResumeApp()", null);
        }
    }
}
