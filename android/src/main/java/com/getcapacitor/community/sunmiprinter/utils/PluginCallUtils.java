package com.getcapacitor.community.sunmiprinter.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;

import com.getcapacitor.PluginCall;

/**
 * Helpers for reading typed arguments from a {@link PluginCall}.
 */
public final class PluginCallUtils {

    private PluginCallUtils() {}

    public static String[] getStringArray(PluginCall call, String key) {
        var array = call.getArray(key);
        if (array == null) {
            return new String[0];
        }
        var result = new String[array.length()];
        for (var i = 0; i < array.length(); i++) {
            result[i] = array.optString(i, "");
        }
        return result;
    }

    public static int[] getIntArray(PluginCall call, String key) {
        var array = call.getArray(key);
        if (array == null) {
            return new int[0];
        }
        var result = new int[array.length()];
        for (var i = 0; i < array.length(); i++) {
            result[i] = array.optInt(i, 0);
        }
        return result;
    }

    /**
     * Decodes a base64 string, with or without a "data:...;base64," prefix.
     * Rejects the call and returns null if the value is not valid base64.
     */
    public static byte[] getBytes(PluginCall call, String key) {
        String value = call.getString(key, "");
        int comma = value.indexOf(',');
        if (value.startsWith("data:") && comma >= 0) {
            value = value.substring(comma + 1);
        }
        try {
            return Base64.decode(value, Base64.DEFAULT);
        } catch (IllegalArgumentException e) {
            call.reject("\"" + key + "\" is not valid base64", e);
            return null;
        }
    }

    /**
     * Decodes a base64 image. Rejects the call and returns null if it can't be decoded.
     */
    public static Bitmap getBitmap(PluginCall call, String key) {
        byte[] bytes = getBytes(call, key);
        if (bytes == null) {
            return null;
        }
        Bitmap bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
        if (bitmap == null) {
            call.reject("Could not decode image from \"" + key + "\"");
        }
        return bitmap;
    }
}
