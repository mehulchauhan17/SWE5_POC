package com.example.hmi;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

import com.example.tuner.ITunerService;

public class MainActivity extends Activity {

    private static final String TAG = "SWE5_TRACE";
    private ITunerService tunerService;

    private final ServiceConnection connection = new ServiceConnection() {

        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            Log.i(TAG, "onServiceConnected()");
            tunerService = ITunerService.Stub.asInterface(service);

            try {
                int result = tunerService.tuneChannel(1);
                Log.i(TAG, "tuneChannel result = " + result);
            } catch (Exception e) {
                Log.e(TAG, "AIDL call failed", e);
            }
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            Log.i(TAG, "onServiceDisconnected()");
            tunerService = null;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Log.i(TAG, "MainActivity onCreate()");

        Intent intent = new Intent();
        intent.setComponent(new ComponentName(
                "com.example.tuner",
                "com.example.tuner.TunerService"
        ));

        boolean bound = bindService(intent, connection, BIND_AUTO_CREATE);
        Log.i(TAG, "bindService returned = " + bound);
    }
}
