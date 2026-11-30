package com.getcapacitor.community.sunmiprinter;

import android.os.RemoteException;

import com.getcapacitor.JSObject;
import com.getcapacitor.PluginCall;
import com.sunmi.peripheral.printer.InnerLcdCallback;
import com.sunmi.peripheral.printer.InnerResultCallback;
import com.sunmi.peripheral.printer.InnerTaxCallback;

import java.util.function.Function;

/**
 * Factories for Sunmi service callbacks that settle a {@link PluginCall}.
 */
public final class SunmiCallbackHelper {

    private SunmiCallbackHelper() {}

    public static InnerLcdCallback createLcdCallback(PluginCall call) {
        return new InnerLcdCallback() {
            @Override
            public void onRunResult(boolean isSuccess) throws RemoteException {
                if (isSuccess) {
                    call.resolve();
                } else {
                    call.reject(call.getMethodName() + " failed");
                }
            }
        };
    }

    public static InnerResultCallback createRunCallback(PluginCall call) {
        return new InnerResultCallback() {
            @Override
            public void onRunResult(boolean isSuccess) throws RemoteException {
                if (isSuccess) {
                    call.resolve();
                } else {
                    call.reject(call.getMethodName() + " failed");
                }
            }

            @Override
            public void onReturnString(String result) throws RemoteException {

            }

            @Override
            public void onRaiseException(int code, String msg) throws RemoteException {
                call.reject(msg, String.valueOf(code));
            }

            @Override
            public void onPrintResult(int code, String msg) throws RemoteException {

            }
        };
    }

    /**
     * Callback for buffered printing: the result arrives in onPrintResult
     * (code 0 = success) after the buffer is committed.
     */
    public static InnerResultCallback createPrintCallback(PluginCall call) {
        return new InnerResultCallback() {
            @Override
            public void onRunResult(boolean isSuccess) throws RemoteException {

            }

            @Override
            public void onReturnString(String result) throws RemoteException {

            }

            @Override
            public void onRaiseException(int code, String msg) throws RemoteException {
                call.reject(msg, String.valueOf(code));
            }

            @Override
            public void onPrintResult(int code, String msg) throws RemoteException {
                if (code == 0) {
                    call.resolve();
                } else {
                    call.reject(msg, String.valueOf(code));
                }
            }
        };
    }

    public static InnerResultCallback createResultCallback(PluginCall call) {
        return createResultCallback(call, null);
    }

    public static InnerResultCallback createResultCallback(PluginCall call, Function<String, Object> mapper) {
        return new InnerResultCallback() {
            @Override
            public void onRunResult(boolean isSuccess) throws RemoteException {
                if (!isSuccess) {
                    call.reject(call.getMethodName() + " failed");
                }
            }

            @Override
            public void onReturnString(String result) throws RemoteException {
                try {
                    JSObject data = new JSObject();
                    data.put("value", mapper != null ? mapper.apply(result) : result);
                    call.resolve(data);
                } catch (Exception e) {
                    call.reject(e.getMessage(), e);
                }
            }

            @Override
            public void onRaiseException(int code, String msg) throws RemoteException {
                call.reject(msg, String.valueOf(code));
            }

            @Override
            public void onPrintResult(int code, String msg) throws RemoteException {

            }
        };
    }

    public static InnerTaxCallback createTaxCallback(PluginCall call, Function<byte[], Object> mapper) {
        return new InnerTaxCallback() {
            @Override
            public void onDataResult(byte[] result) throws RemoteException {
                try {
                    JSObject data = new JSObject();
                    data.put("value", mapper.apply(result));
                    call.resolve(data);
                } catch (Exception e) {
                    call.reject(e.getMessage(), e);
                }
            }
        };
    }
}
