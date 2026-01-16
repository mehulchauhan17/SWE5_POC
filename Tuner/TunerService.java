package com.example.tuner;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

public class TunerService extends Service {

    private static final String TAG = "SWE5_TRACE";

    private final ITunerService.Stub binder = new TunerServiceImpl();

    @Override
    public IBinder onBind(Intent intent) {
        Log.i(TAG, "TunerService bound");
        return binder;
    }
}
