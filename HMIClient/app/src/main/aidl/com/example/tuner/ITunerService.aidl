// ITunerService.aidl
package com.example.tuner;

// Declare any non-default types here with import statements

interface ITunerService {
    /**
     * Demonstrates some basic types that you can use as parameters
     * and return values in AIDL.
     */
     int tuneChannel(int channelId);
//    void basicTypes(int anInt, long aLong, boolean aBoolean, float aFloat,
//            double aDouble, String aString);
}