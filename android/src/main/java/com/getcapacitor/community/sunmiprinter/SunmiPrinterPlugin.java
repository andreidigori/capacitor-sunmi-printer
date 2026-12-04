package com.getcapacitor.community.sunmiprinter;

import android.os.RemoteException;
import android.util.Base64;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.community.sunmiprinter.utils.PluginCallUtils;
import com.sunmi.peripheral.printer.InnerPrinterCallback;
import com.sunmi.peripheral.printer.InnerPrinterException;
import com.sunmi.peripheral.printer.InnerPrinterManager;
import com.sunmi.peripheral.printer.SunmiPrinterService;
import com.sunmi.peripheral.printer.TransBean;

import java.util.ArrayList;

@CapacitorPlugin(name = "SunmiPrinter")
public class SunmiPrinterPlugin extends Plugin {
    public static int NoSunmiPrinter = 0x00000000;
    public static int CheckSunmiPrinter = 0x00000001;
    public static int FoundSunmiPrinter = 0x00000002;
    public static int LostSunmiPrinter = 0x00000003;

    public int sunmiPrinter = CheckSunmiPrinter;
    private SunmiPrinterService sunmiPrinterService;
    private InnerPrinterCallback innerPrinterCallback = new InnerPrinterCallback() {
        @Override
        protected void onConnected(SunmiPrinterService service) {
            sunmiPrinterService = service;
            checkSunmiPrinterService(service);
        }

        @Override
        protected void onDisconnected() {
            sunmiPrinterService = null;
            sunmiPrinter = LostSunmiPrinter;
        }
    };

    @Override
    public void load() {
        super.load();

        boolean bindOnLoad = getConfig().getBoolean("bindOnLoad", true);
        if (bindOnLoad) {
            try {
                bindSunmiPrinterService();
            } catch (InnerPrinterException e) {
                e.printStackTrace();
            }
        }
    }

    @PluginMethod(returnType = PluginMethod.RETURN_NONE)
    public void bind(PluginCall call) {
        try {
            bindSunmiPrinterService();
        } catch (InnerPrinterException e) {
            call.reject(e.getMessage(), e);
        }
    }

    @PluginMethod(returnType = PluginMethod.RETURN_NONE)
    public void unbind(PluginCall call) {
        try {
            if (sunmiPrinterService != null) {
                InnerPrinterManager.getInstance().unBindService(getContext(), innerPrinterCallback);
                sunmiPrinterService = null;
                sunmiPrinter = LostSunmiPrinter;
            }
        } catch (InnerPrinterException e) {
            call.reject(e.getMessage(), e);
        }
    }

    //region Implementation

    @PluginMethod
    public void updateFirmware(PluginCall call) {
        withPrinter(call, (printer) -> {
            printer.updateFirmware();
            call.resolve();
        });
    }

    @PluginMethod
    public void getFirmwareStatus(PluginCall call) {
        resolveValue(call, (printer) -> printer.getFirmwareStatus());
    }

    @PluginMethod
    public void getServiceVersion(PluginCall call) {
        resolveValue(call, (printer) -> printer.getServiceVersion());
    }

    @PluginMethod
    public void printerInit(PluginCall call) {
        withPrinter(call, (printer) -> printer.printerInit(SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void printerSelfChecking(PluginCall call) {
        withPrinter(call, (printer) -> printer.printerSelfChecking(SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void getPrinterSerialNo(PluginCall call) {
        resolveValue(call, (printer) -> printer.getPrinterSerialNo());
    }

    @PluginMethod
    public void getPrinterVersion(PluginCall call) {
        resolveValue(call, (printer) -> printer.getPrinterVersion());
    }

    @PluginMethod
    public void getPrinterModal(PluginCall call) {
        resolveValue(call, (printer) -> printer.getPrinterModal());
    }

    @PluginMethod
    public void getPrintedLength(PluginCall call) {
        withPrinter(call, (printer) -> printer.getPrintedLength(SunmiCallbackHelper.createResultCallback(call, (result) -> Integer.valueOf(result))));
    }

    @PluginMethod
    public void lineWrap(PluginCall call) {
        var lines = call.getInt("lines");
        withPrinter(call, (printer) -> printer.lineWrap(lines, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void sendRAWData(PluginCall call) {
        var data = PluginCallUtils.getBytes(call, "data");
        if (data == null) return;
        withPrinter(call, (printer) -> printer.sendRAWData(data, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void setAlignment(PluginCall call) {
        var alignment = call.getInt("alignment");
        withPrinter(call, (printer) -> printer.setAlignment(alignment, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void setFontName(PluginCall call) {
        var typeface = call.getString("typeface");
        withPrinter(call, (printer) -> printer.setFontName(typeface, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void setFontSize(PluginCall call) {
        var fontSize = call.getFloat("fontSize");
        withPrinter(call, (printer) -> printer.setFontSize(fontSize, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void printText(PluginCall call) {
        var text = call.getString("text");
        withPrinter(call, (printer) -> printer.printText(text, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void printTextWithFont(PluginCall call) {
        var text = call.getString("text");
        var typeface = call.getString("typeface");
        var fontSize = call.getFloat("fontSize");
        withPrinter(call, (printer) -> printer.printTextWithFont(text, typeface, fontSize, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void printColumnsText(PluginCall call) {
        var texts = PluginCallUtils.getStringArray(call, "texts");
        var widths = PluginCallUtils.getIntArray(call, "widths");
        var aligns = PluginCallUtils.getIntArray(call, "aligns");
        withPrinter(call, (printer) -> printer.printColumnsText(texts, widths, aligns, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void printBitmap(PluginCall call) {
        var bitmap = PluginCallUtils.getBitmap(call, "bitmap");
        if (bitmap == null) return;
        withPrinter(call, (printer) -> printer.printBitmap(bitmap, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void printBarCode(PluginCall call) {
        var data = call.getString("data");
        var symbology = call.getInt("symbology");
        var height = call.getInt("height");
        var width = call.getInt("width");
        var textPosition = call.getInt("textPosition");
        withPrinter(call, (printer) -> printer.printBarCode(data, symbology, height, width, textPosition, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void printQRCode(PluginCall call) {
        var data = call.getString("data");
        var moduleSize = call.getInt("moduleSize");
        var errorLevel = call.getInt("errorLevel");
        withPrinter(call, (printer) -> printer.printQRCode(data, moduleSize, errorLevel, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void printOriginalText(PluginCall call) {
        var text = call.getString("text");
        withPrinter(call, (printer) -> printer.printOriginalText(text, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void commitPrint(PluginCall call) {
        var array = call.getArray("beans");
        var beans = new ArrayList<TransBean>();
        var length = array == null ? 0 : array.length();
        for (var i = 0; i < length; i++) {
            var item = array.optJSONObject(i);
            if (item == null) {
                continue;
            }
            var data = item.optString("data", "");
            byte[] bytes = null;
            if (!data.isEmpty()) {
                try {
                    bytes = Base64.decode(data, Base64.DEFAULT);
                } catch (IllegalArgumentException e) {
                    continue;
                }
            }
            beans.add(new TransBean((byte) item.optInt("type", 0), item.optString("text", ""), bytes));
        }
        withPrinter(call, (printer) -> printer.commitPrint(beans.toArray(new TransBean[0]), SunmiCallbackHelper.createPrintCallback(call)));
    }

    @PluginMethod
    public void commitPrinterBuffer(PluginCall call) {
        withPrinter(call, (printer) -> {
            printer.commitPrinterBuffer();
            call.resolve();
        });
    }

    @PluginMethod
    public void cutPaper(PluginCall call) {
        withPrinter(call, (printer) -> printer.cutPaper(SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void getCutPaperTimes(PluginCall call) {
        resolveValue(call, (printer) -> printer.getCutPaperTimes());
    }

    @PluginMethod
    public void openDrawer(PluginCall call) {
        withPrinter(call, (printer) -> printer.openDrawer(SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void getOpenDrawerTimes(PluginCall call) {
        resolveValue(call, (printer) -> printer.getOpenDrawerTimes());
    }

    @PluginMethod
    public void enterPrinterBuffer(PluginCall call) {
        var clean = call.getBoolean("clean");
        withPrinter(call, (printer) -> {
            printer.enterPrinterBuffer(clean);
            call.resolve();
        });
    }

    @PluginMethod
    public void exitPrinterBuffer(PluginCall call) {
        var commit = call.getBoolean("commit");
        withPrinter(call, (printer) -> {
            printer.exitPrinterBuffer(commit);
            call.resolve();
        });
    }

    @PluginMethod
    public void tax(PluginCall call) {
        var data = PluginCallUtils.getBytes(call, "data");
        if (data == null) return;
        withPrinter(call, (printer) -> printer.tax(data, SunmiCallbackHelper.createTaxCallback(call, (result) -> Base64.encodeToString(result, Base64.NO_WRAP))));
    }

    @PluginMethod
    public void getPrinterFactory(PluginCall call) {
        withPrinter(call, (printer) -> printer.getPrinterFactory(SunmiCallbackHelper.createResultCallback(call)));
    }

    @PluginMethod
    public void clearBuffer(PluginCall call) {
        withPrinter(call, (printer) -> {
            printer.clearBuffer();
            call.resolve();
        });
    }

    @PluginMethod
    public void commitPrinterBufferWithCallback(PluginCall call) {
        withPrinter(call, (printer) -> printer.commitPrinterBufferWithCallback(SunmiCallbackHelper.createPrintCallback(call)));
    }

    @PluginMethod
    public void exitPrinterBufferWithCallback(PluginCall call) {
        var commit = call.getBoolean("commit");
        withPrinter(call, (printer) -> printer.exitPrinterBufferWithCallback(commit, SunmiCallbackHelper.createPrintCallback(call)));
    }

    @PluginMethod
    public void printColumnsString(PluginCall call) {
        var texts = PluginCallUtils.getStringArray(call, "texts");
        var widths = PluginCallUtils.getIntArray(call, "widths");
        var aligns = PluginCallUtils.getIntArray(call, "aligns");
        withPrinter(call, (printer) -> printer.printColumnsString(texts, widths, aligns, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void getPrinterState(PluginCall call) {
        resolveValue(call, (printer) -> printer.updatePrinterState());
    }

    @PluginMethod
    public void sendLCDCommand(PluginCall call) {
        var flag = call.getInt("flag");
        withPrinter(call, (printer) -> {
            printer.sendLCDCommand(flag);
            call.resolve();
        });
    }

    @PluginMethod
    public void sendLCDString(PluginCall call) {
        var text = call.getString("text");
        withPrinter(call, (printer) -> printer.sendLCDString(text, SunmiCallbackHelper.createLcdCallback(call)));
    }

    @PluginMethod
    public void sendLCDBitmap(PluginCall call) {
        var bitmap = PluginCallUtils.getBitmap(call, "bitmap");
        if (bitmap == null) return;
        withPrinter(call, (printer) -> printer.sendLCDBitmap(bitmap, SunmiCallbackHelper.createLcdCallback(call)));
    }

    @PluginMethod
    public void getPrinterMode(PluginCall call) {
        resolveValue(call, (printer) -> printer.getPrinterMode());
    }

    @PluginMethod
    public void getPrinterBBMDistance(PluginCall call) {
        resolveValue(call, (printer) -> printer.getPrinterBBMDistance());
    }

    @PluginMethod
    public void printBitmapCustom(PluginCall call) {
        var bitmap = PluginCallUtils.getBitmap(call, "bitmap");
        if (bitmap == null) return;
        var type = call.getInt("type");
        withPrinter(call, (printer) -> printer.printBitmapCustom(bitmap, type, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void getForcedDouble(PluginCall call) {
        resolveValue(call, (printer) -> printer.getForcedDouble());
    }

    @PluginMethod
    public void isForcedAntiWhite(PluginCall call) {
        resolveValue(call, (printer) -> printer.isForcedAntiWhite());
    }

    @PluginMethod
    public void isForcedBold(PluginCall call) {
        resolveValue(call, (printer) -> printer.isForcedBold());
    }

    @PluginMethod
    public void isForcedUnderline(PluginCall call) {
        resolveValue(call, (printer) -> printer.isForcedUnderline());
    }

    @PluginMethod
    public void getForcedRowHeight(PluginCall call) {
        resolveValue(call, (printer) -> printer.getForcedRowHeight());
    }

    @PluginMethod
    public void getFontName(PluginCall call) {
        resolveValue(call, (printer) -> printer.getFontName());
    }

    @PluginMethod
    public void sendLCDDoubleString(PluginCall call) {
        var topText = call.getString("topText");
        var bottomText = call.getString("bottomText");
        withPrinter(call, (printer) -> printer.sendLCDDoubleString(topText, bottomText, SunmiCallbackHelper.createLcdCallback(call)));
    }

    @PluginMethod
    public void getPrinterPaper(PluginCall call) {
        resolveValue(call, (printer) -> printer.getPrinterPaper());
    }

    @PluginMethod
    public void getDrawerStatus(PluginCall call) {
        resolveValue(call, (printer) -> printer.getDrawerStatus());
    }

    @PluginMethod
    public void sendLCDFillString(PluginCall call) {
        var text = call.getString("text");
        var size = call.getInt("size");
        var fill = call.getBoolean("fill");
        withPrinter(call, (printer) -> printer.sendLCDFillString(text, size, fill, SunmiCallbackHelper.createLcdCallback(call)));
    }

    @PluginMethod
    public void sendLCDMultiString(PluginCall call) {
        var texts = PluginCallUtils.getStringArray(call, "texts");
        var aligns = PluginCallUtils.getIntArray(call, "aligns");
        withPrinter(call, (printer) -> printer.sendLCDMultiString(texts, aligns, SunmiCallbackHelper.createLcdCallback(call)));
    }

    @PluginMethod
    public void getPrinterDensity(PluginCall call) {
        resolveValue(call, (printer) -> printer.getPrinterDensity());
    }

    @PluginMethod
    public void print2DCode(PluginCall call) {
        var data = call.getString("data");
        var symbology = call.getInt("symbology");
        var moduleSize = call.getInt("moduleSize");
        var errorLevel = call.getInt("errorLevel");
        withPrinter(call, (printer) -> printer.print2DCode(data, symbology, moduleSize, errorLevel, SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void autoOutPaper(PluginCall call) {
        withPrinter(call, (printer) -> printer.autoOutPaper(SunmiCallbackHelper.createRunCallback(call)));
    }

    @PluginMethod
    public void setPrinterStyle(PluginCall call) {
        var key = call.getInt("key");
        var value = call.getInt("value");
        withPrinter(call, (printer) -> {
            printer.setPrinterStyle(key, value);
            call.resolve();
        });
    }

    @PluginMethod
    public void labelLocate(PluginCall call) {
        withPrinter(call, (printer) -> {
            printer.labelLocate();
            call.resolve();
        });
    }

    @PluginMethod
    public void labelOutput(PluginCall call) {
        withPrinter(call, (printer) -> {
            printer.labelOutput();
            call.resolve();
        });
    }

    @PluginMethod
    public void sendLCDDigital(PluginCall call) {
        var digital = call.getString("digital");
        withPrinter(call, (printer) -> printer.sendLCDDigital(digital, SunmiCallbackHelper.createLcdCallback(call)));
    }

    //endregion

    //region Utils

    private void bindSunmiPrinterService() throws InnerPrinterException {
        boolean ret = InnerPrinterManager.getInstance().bindService(getContext(), innerPrinterCallback);
        if (!ret) {
            sunmiPrinter = NoSunmiPrinter;
        }
    }

    private void checkSunmiPrinterService(SunmiPrinterService service){
        boolean ret = false;
        try {
            ret = InnerPrinterManager.getInstance().hasPrinter(service);
        } catch (InnerPrinterException e) {
            e.printStackTrace();
        }
        sunmiPrinter = ret ? FoundSunmiPrinter : NoSunmiPrinter;
    }

    private void withPrinter(PluginCall call, PrinterConsumer consumer) {
        if (sunmiPrinterService == null) {
            call.reject("Printer service is not bound. Call bind() first.");
            return;
        }
        try {
            consumer.accept(sunmiPrinterService);
        } catch (RemoteException e) {
            call.reject(e.getMessage(), e);
        }
    }

    private void resolveValue(PluginCall call, PrinterFunction function) {
        withPrinter(call, (printer) -> {
            JSObject data = new JSObject();
            data.put("value", function.apply(printer));
            call.resolve(data);
        });
    }

    //endregion

    //region Functional interfaces

    @FunctionalInterface
    private interface PrinterConsumer {
        void accept(SunmiPrinterService printer) throws RemoteException;
    }

    @FunctionalInterface
    private interface PrinterFunction {
        Object apply(SunmiPrinterService printer) throws RemoteException;
    }

    //endregion
}
