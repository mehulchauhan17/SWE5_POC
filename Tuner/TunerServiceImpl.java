package com.example.tuner;

import android.os.SystemClock;
import android.util.Log;

public class TunerServiceImpl extends ITunerService.Stub {

    private static final String TAG = "SWE5_TRACE";

    @Override
    public int tuneChannel(int channelId) {
        long start = SystemClock.elapsedRealtime();
        Log.i(TAG, "Entry: tuneChannel(" + channelId + ")");

        int result;
        if (channelId < 0) {
            result = -1;
        } else {
            SystemClock.sleep(50);
            result = 0;
        }

        long end = SystemClock.elapsedRealtime();
        Log.i(TAG, "Exit: tuneChannel result=" + result +
                " latency=" + (end - start) + "ms");

        return result;
    }
}
