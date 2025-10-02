package com.example.iniprojectpbp;

import android.app.Application;
import com.midtrans.sdk.corekit.core.MidtransSDK;
import com.midtrans.sdk.uikit.SdkUIFlowBuilder;

public class MyApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Tambahkan kode inisialisasi aplikasi Anda di sini
        SdkUIFlowBuilder.init()
                .setContext(this)
                .setClientKey("SB-Mid-client-xxxxxx") // dari Midtrans Dashboard
                .setMerchantBaseUrl("https://your-backend-url.com/") // base URL backend Laravel
                .enableLog(true)
                .buildSDK();
    }

}
