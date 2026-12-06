package com.msggroup.mall;

import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.print.PrintManager;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.getcapacitor.BridgeActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

/** MSG Mall app: opens https://msg-mall.web.app and adds printing and file saving. */
public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final WebView web = bridge.getWebView();
        // keep the app below the status bar and above the navigation bar (Android 15 draws edge to edge)
        View root = (View) web.getParent();
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
        web.addJavascriptInterface(new NativeBridge(web), "MSGNative");
    }

    private class NativeBridge {
        private final WebView web;
        NativeBridge(WebView web) { this.web = web; }

        /** Opens Android's print dialog (print or "Save as PDF") for invoices, receipts and reports. */
        @JavascriptInterface
        public void print(final String name) {
            runOnUiThread(() -> {
                String n = (name == null || name.isEmpty()) ? "MSG Mall" : name;
                PrintManager pm = (PrintManager) getSystemService(PRINT_SERVICE);
                pm.print(n, web.createPrintDocumentAdapter(n), null);
            });
        }

        /** Saves a file (CSV export or an attachment) to the phone's Downloads folder and opens it. */
        @JavascriptInterface
        public void saveFile(final String name, final String mime, final String b64) {
            runOnUiThread(() -> {
                try {
                    byte[] data = Base64.decode(b64, Base64.DEFAULT);
                    Uri uri;
                    if (Build.VERSION.SDK_INT >= 29) {
                        ContentValues v = new ContentValues();
                        v.put(MediaStore.Downloads.DISPLAY_NAME, name);
                        v.put(MediaStore.Downloads.MIME_TYPE, mime);
                        uri = getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, v);
                        try (OutputStream os = getContentResolver().openOutputStream(uri)) { os.write(data); }
                    } else {
                        File f = new File(getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), name);
                        try (FileOutputStream os = new FileOutputStream(f)) { os.write(data); }
                        uri = FileProvider.getUriForFile(MainActivity.this, getPackageName() + ".fileprovider", f);
                    }
                    Toast.makeText(MainActivity.this, "Saved to Downloads: " + name, Toast.LENGTH_LONG).show();
                    Intent i = new Intent(Intent.ACTION_VIEW);
                    i.setDataAndType(uri, mime);
                    i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_ACTIVITY_NEW_TASK);
                    try { startActivity(i); } catch (Exception ignored) { }
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Could not save the file: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
}
