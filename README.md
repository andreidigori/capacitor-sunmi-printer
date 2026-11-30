# capacitor-sunmi-printer

CapacitorJS wrapper for Sunmi (integrated) printer.

## Install

To use npm

```bash
npm install capacitor-sunmi-printer
````

To use yarn

```bash
yarn add capacitor-sunmi-printer
```

Sync native files

```bash
npx cap sync
```

## API

<docgen-index>

* [`bind()`](#bind)
* [`unbind()`](#unbind)
* [`updateFirmware()`](#updatefirmware)
* [`getFirmwareStatus()`](#getfirmwarestatus)
* [`getServiceVersion()`](#getserviceversion)
* [`printerInit()`](#printerinit)
* [`printerSelfChecking()`](#printerselfchecking)
* [`getPrinterSerialNo()`](#getprinterserialno)
* [`getPrinterVersion()`](#getprinterversion)
* [`getPrinterModal()`](#getprintermodal)
* [`getPrintedLength()`](#getprintedlength)
* [`lineWrap(...)`](#linewrap)
* [`sendRAWData(...)`](#sendrawdata)
* [`setAlignment(...)`](#setalignment)
* [`setFontName(...)`](#setfontname)
* [`setFontSize(...)`](#setfontsize)
* [`printText(...)`](#printtext)
* [`printTextWithFont(...)`](#printtextwithfont)
* [`printColumnsText(...)`](#printcolumnstext)
* [`printBitmap(...)`](#printbitmap)
* [`printBarCode(...)`](#printbarcode)
* [`printQRCode(...)`](#printqrcode)
* [`printOriginalText(...)`](#printoriginaltext)
* [`commitPrint(...)`](#commitprint)
* [`commitPrinterBuffer()`](#commitprinterbuffer)
* [`cutPaper()`](#cutpaper)
* [`getCutPaperTimes()`](#getcutpapertimes)
* [`openDrawer()`](#opendrawer)
* [`getOpenDrawerTimes()`](#getopendrawertimes)
* [`enterPrinterBuffer(...)`](#enterprinterbuffer)
* [`exitPrinterBuffer(...)`](#exitprinterbuffer)
* [`tax(...)`](#tax)
* [`getPrinterFactory()`](#getprinterfactory)
* [`clearBuffer()`](#clearbuffer)
* [`commitPrinterBufferWithCallback()`](#commitprinterbufferwithcallback)
* [`exitPrinterBufferWithCallback(...)`](#exitprinterbufferwithcallback)
* [`printColumnsString(...)`](#printcolumnsstring)
* [`getPrinterState()`](#getprinterstate)
* [`sendLCDCommand(...)`](#sendlcdcommand)
* [`sendLCDString(...)`](#sendlcdstring)
* [`sendLCDBitmap(...)`](#sendlcdbitmap)
* [`getPrinterMode()`](#getprintermode)
* [`getPrinterBBMDistance()`](#getprinterbbmdistance)
* [`printBitmapCustom(...)`](#printbitmapcustom)
* [`getForcedDouble()`](#getforceddouble)
* [`isForcedAntiWhite()`](#isforcedantiwhite)
* [`isForcedBold()`](#isforcedbold)
* [`isForcedUnderline()`](#isforcedunderline)
* [`getForcedRowHeight()`](#getforcedrowheight)
* [`getFontName()`](#getfontname)
* [`sendLCDDoubleString(...)`](#sendlcddoublestring)
* [`getPrinterPaper()`](#getprinterpaper)
* [`getDrawerStatus()`](#getdrawerstatus)
* [`sendLCDFillString(...)`](#sendlcdfillstring)
* [`sendLCDMultiString(...)`](#sendlcdmultistring)
* [`getPrinterDensity()`](#getprinterdensity)
* [`print2DCode(...)`](#print2dcode)
* [`autoOutPaper()`](#autooutpaper)
* [`setPrinterStyle(...)`](#setprinterstyle)
* [`labelLocate()`](#labellocate)
* [`labelOutput()`](#labeloutput)
* [`sendLCDDigital(...)`](#sendlcddigital)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### bind()

```typescript
bind() => Promise<void>
```

Bind the printer service. Not needed when `bindOnLoad` is enabled.

--------------------


### unbind()

```typescript
unbind() => Promise<void>
```

Unbind the printer service.

--------------------


### updateFirmware()

```typescript
updateFirmware() => Promise<void>
```

Update the printer firmware.

--------------------


### getFirmwareStatus()

```typescript
getFirmwareStatus() => Promise<ValueResult<number>>
```

Get the firmware status.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### getServiceVersion()

```typescript
getServiceVersion() => Promise<ValueResult<string>>
```

Get the printer service version.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;string&gt;&gt;</code>

--------------------


### printerInit()

```typescript
printerInit() => Promise<void>
```

Reset the printer's style and settings to their defaults.

--------------------


### printerSelfChecking()

```typescript
printerSelfChecking() => Promise<void>
```

Run the printer self-check.

--------------------


### getPrinterSerialNo()

```typescript
getPrinterSerialNo() => Promise<ValueResult<string>>
```

Get the printer serial number.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;string&gt;&gt;</code>

--------------------


### getPrinterVersion()

```typescript
getPrinterVersion() => Promise<ValueResult<string>>
```

Get the printer firmware version.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;string&gt;&gt;</code>

--------------------


### getPrinterModal()

```typescript
getPrinterModal() => Promise<ValueResult<string>>
```

Get the printer model.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;string&gt;&gt;</code>

--------------------


### getPrintedLength()

```typescript
getPrintedLength() => Promise<ValueResult<number>>
```

Get the printed length since the printer was powered on.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### lineWrap(...)

```typescript
lineWrap(options: { lines: number; }) => Promise<void>
```

Feed paper by a number of lines.

| Param         | Type                            |
| ------------- | ------------------------------- |
| **`options`** | <code>{ lines: number; }</code> |

--------------------


### sendRAWData(...)

```typescript
sendRAWData(options: { data: string; }) => Promise<void>
```

Send raw ESC/POS bytes to the printer.

| Param         | Type                           |
| ------------- | ------------------------------ |
| **`options`** | <code>{ data: string; }</code> |

--------------------


### setAlignment(...)

```typescript
setAlignment(options: { alignment: number; }) => Promise<void>
```

Set the alignment for following content.

| Param         | Type                                |
| ------------- | ----------------------------------- |
| **`options`** | <code>{ alignment: number; }</code> |

--------------------


### setFontName(...)

```typescript
setFontName(options: { typeface: string; }) => Promise<void>
```

Set the typeface for following text.

| Param         | Type                               |
| ------------- | ---------------------------------- |
| **`options`** | <code>{ typeface: string; }</code> |

--------------------


### setFontSize(...)

```typescript
setFontSize(options: { fontSize: number; }) => Promise<void>
```

Set the font size for following text.

| Param         | Type                               |
| ------------- | ---------------------------------- |
| **`options`** | <code>{ fontSize: number; }</code> |

--------------------


### printText(...)

```typescript
printText(options: { text: string; }) => Promise<void>
```

Print text.

| Param         | Type                           |
| ------------- | ------------------------------ |
| **`options`** | <code>{ text: string; }</code> |

--------------------


### printTextWithFont(...)

```typescript
printTextWithFont(options: { text: string; typeface: string; fontSize: number; }) => Promise<void>
```

Print text with a specific typeface and font size.

| Param         | Type                                                               |
| ------------- | ------------------------------------------------------------------ |
| **`options`** | <code>{ text: string; typeface: string; fontSize: number; }</code> |

--------------------


### printColumnsText(...)

```typescript
printColumnsText(options: { texts: string[]; widths: number[]; aligns: number[]; }) => Promise<void>
```

Print a row of columns.

| Param         | Type                                                                  |
| ------------- | --------------------------------------------------------------------- |
| **`options`** | <code>{ texts: string[]; widths: number[]; aligns: number[]; }</code> |

--------------------


### printBitmap(...)

```typescript
printBitmap(options: { bitmap: string; }) => Promise<void>
```

Print an image.

| Param         | Type                             |
| ------------- | -------------------------------- |
| **`options`** | <code>{ bitmap: string; }</code> |

--------------------


### printBarCode(...)

```typescript
printBarCode(options: { data: string; symbology: number; height: number; width: number; textPosition: number; }) => Promise<void>
```

Print a 1D barcode.

| Param         | Type                                                                                                   |
| ------------- | ------------------------------------------------------------------------------------------------------ |
| **`options`** | <code>{ data: string; symbology: number; height: number; width: number; textPosition: number; }</code> |

--------------------


### printQRCode(...)

```typescript
printQRCode(options: { data: string; moduleSize: number; errorLevel: number; }) => Promise<void>
```

Print a QR code.

| Param         | Type                                                                   |
| ------------- | ---------------------------------------------------------------------- |
| **`options`** | <code>{ data: string; moduleSize: number; errorLevel: number; }</code> |

--------------------


### printOriginalText(...)

```typescript
printOriginalText(options: { text: string; }) => Promise<void>
```

Print text exactly as given, without applying text styles.

| Param         | Type                           |
| ------------- | ------------------------------ |
| **`options`** | <code>{ text: string; }</code> |

--------------------


### commitPrint(...)

```typescript
commitPrint(options: { beans: TransBean[]; }) => Promise<void>
```

Print a list of commands and resolve when printing finishes.

| Param         | Type                                 |
| ------------- | ------------------------------------ |
| **`options`** | <code>{ beans: TransBean[]; }</code> |

--------------------


### commitPrinterBuffer()

```typescript
commitPrinterBuffer() => Promise<void>
```

Print the buffered content.

--------------------


### cutPaper()

```typescript
cutPaper() => Promise<void>
```

Cut the paper.

--------------------


### getCutPaperTimes()

```typescript
getCutPaperTimes() => Promise<ValueResult<number>>
```

Get how many times the paper has been cut.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### openDrawer()

```typescript
openDrawer() => Promise<void>
```

Open the cash drawer.

--------------------


### getOpenDrawerTimes()

```typescript
getOpenDrawerTimes() => Promise<ValueResult<number>>
```

Get how many times the cash drawer has been opened.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### enterPrinterBuffer(...)

```typescript
enterPrinterBuffer(options: { clean: boolean; }) => Promise<void>
```

Start buffered (transaction) printing.

| Param         | Type                             |
| ------------- | -------------------------------- |
| **`options`** | <code>{ clean: boolean; }</code> |

--------------------


### exitPrinterBuffer(...)

```typescript
exitPrinterBuffer(options: { commit: boolean; }) => Promise<void>
```

Stop buffered (transaction) printing.

| Param         | Type                              |
| ------------- | --------------------------------- |
| **`options`** | <code>{ commit: boolean; }</code> |

--------------------


### tax(...)

```typescript
tax(options: { data: string; }) => Promise<ValueResult<string>>
```

Send tax data. Resolves with the response bytes, base64 encoded.

| Param         | Type                           |
| ------------- | ------------------------------ |
| **`options`** | <code>{ data: string; }</code> |

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;string&gt;&gt;</code>

--------------------


### getPrinterFactory()

```typescript
getPrinterFactory() => Promise<ValueResult<string>>
```

Get the printer manufacturer.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;string&gt;&gt;</code>

--------------------


### clearBuffer()

```typescript
clearBuffer() => Promise<void>
```

Clear the buffered content.

--------------------


### commitPrinterBufferWithCallback()

```typescript
commitPrinterBufferWithCallback() => Promise<void>
```

Print the buffered content and resolve when printing finishes.

--------------------


### exitPrinterBufferWithCallback(...)

```typescript
exitPrinterBufferWithCallback(options: { commit: boolean; }) => Promise<void>
```

Stop buffered (transaction) printing and resolve when printing finishes.

| Param         | Type                              |
| ------------- | --------------------------------- |
| **`options`** | <code>{ commit: boolean; }</code> |

--------------------


### printColumnsString(...)

```typescript
printColumnsString(options: { texts: string[]; widths: number[]; aligns: number[]; }) => Promise<void>
```

Print a row of columns.

| Param         | Type                                                                  |
| ------------- | --------------------------------------------------------------------- |
| **`options`** | <code>{ texts: string[]; widths: number[]; aligns: number[]; }</code> |

--------------------


### getPrinterState()

```typescript
getPrinterState() => Promise<ValueResult<number>>
```

Get the current printer status code.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### sendLCDCommand(...)

```typescript
sendLCDCommand(options: { flag: number; }) => Promise<void>
```

Send a control command to the customer display.

| Param         | Type                           |
| ------------- | ------------------------------ |
| **`options`** | <code>{ flag: number; }</code> |

--------------------


### sendLCDString(...)

```typescript
sendLCDString(options: { text: string; }) => Promise<void>
```

Show text on the customer display.

| Param         | Type                           |
| ------------- | ------------------------------ |
| **`options`** | <code>{ text: string; }</code> |

--------------------


### sendLCDBitmap(...)

```typescript
sendLCDBitmap(options: { bitmap: string; }) => Promise<void>
```

Show an image on the customer display.

| Param         | Type                             |
| ------------- | -------------------------------- |
| **`options`** | <code>{ bitmap: string; }</code> |

--------------------


### getPrinterMode()

```typescript
getPrinterMode() => Promise<ValueResult<number>>
```

Get the printer mode.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### getPrinterBBMDistance()

```typescript
getPrinterBBMDistance() => Promise<ValueResult<number>>
```

Get the black mark distance.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### printBitmapCustom(...)

```typescript
printBitmapCustom(options: { bitmap: string; type: number; }) => Promise<void>
```

Print an image with a specific processing type.

| Param         | Type                                           |
| ------------- | ---------------------------------------------- |
| **`options`** | <code>{ bitmap: string; type: number; }</code> |

--------------------


### getForcedDouble()

```typescript
getForcedDouble() => Promise<ValueResult<number>>
```

Get the forced double width/height setting.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### isForcedAntiWhite()

```typescript
isForcedAntiWhite() => Promise<ValueResult<boolean>>
```

Whether forced inverted (white on black) printing is on.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;boolean&gt;&gt;</code>

--------------------


### isForcedBold()

```typescript
isForcedBold() => Promise<ValueResult<boolean>>
```

Whether forced bold is on.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;boolean&gt;&gt;</code>

--------------------


### isForcedUnderline()

```typescript
isForcedUnderline() => Promise<ValueResult<boolean>>
```

Whether forced underline is on.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;boolean&gt;&gt;</code>

--------------------


### getForcedRowHeight()

```typescript
getForcedRowHeight() => Promise<ValueResult<number>>
```

Get the forced row height.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### getFontName()

```typescript
getFontName() => Promise<ValueResult<number>>
```

Get the current font.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### sendLCDDoubleString(...)

```typescript
sendLCDDoubleString(options: { topText: string; bottomText: string; }) => Promise<void>
```

Show two lines of text on the customer display.

| Param         | Type                                                  |
| ------------- | ----------------------------------------------------- |
| **`options`** | <code>{ topText: string; bottomText: string; }</code> |

--------------------


### getPrinterPaper()

```typescript
getPrinterPaper() => Promise<ValueResult<number>>
```

Get the paper width.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### getDrawerStatus()

```typescript
getDrawerStatus() => Promise<ValueResult<boolean>>
```

Get the cash drawer status.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;boolean&gt;&gt;</code>

--------------------


### sendLCDFillString(...)

```typescript
sendLCDFillString(options: { text: string; size: number; fill: boolean; }) => Promise<void>
```

Show text on the customer display at a given size.

| Param         | Type                                                        |
| ------------- | ----------------------------------------------------------- |
| **`options`** | <code>{ text: string; size: number; fill: boolean; }</code> |

--------------------


### sendLCDMultiString(...)

```typescript
sendLCDMultiString(options: { texts: string[]; aligns: number[]; }) => Promise<void>
```

Show several lines of text on the customer display.

| Param         | Type                                                |
| ------------- | --------------------------------------------------- |
| **`options`** | <code>{ texts: string[]; aligns: number[]; }</code> |

--------------------


### getPrinterDensity()

```typescript
getPrinterDensity() => Promise<ValueResult<number>>
```

Get the print density.

**Returns:** <code>Promise&lt;<a href="#valueresult">ValueResult</a>&lt;number&gt;&gt;</code>

--------------------


### print2DCode(...)

```typescript
print2DCode(options: { data: string; symbology: number; moduleSize: number; errorLevel: number; }) => Promise<void>
```

Print a 2D code.

| Param         | Type                                                                                      |
| ------------- | ----------------------------------------------------------------------------------------- |
| **`options`** | <code>{ data: string; symbology: number; moduleSize: number; errorLevel: number; }</code> |

--------------------


### autoOutPaper()

```typescript
autoOutPaper() => Promise<void>
```

Feed paper out so it can be torn off.

--------------------


### setPrinterStyle(...)

```typescript
setPrinterStyle(options: { key: number; value: number; }) => Promise<void>
```

Set a printer style.

| Param         | Type                                         |
| ------------- | -------------------------------------------- |
| **`options`** | <code>{ key: number; value: number; }</code> |

--------------------


### labelLocate()

```typescript
labelLocate() => Promise<void>
```

Move the label paper to the start of the next label.

--------------------


### labelOutput()

```typescript
labelOutput() => Promise<void>
```

Feed the label paper out so it can be torn off.

--------------------


### sendLCDDigital(...)

```typescript
sendLCDDigital(options: { digital: string; }) => Promise<void>
```

Show a price or number on a digital customer display.

| Param         | Type                              |
| ------------- | --------------------------------- |
| **`options`** | <code>{ digital: string; }</code> |

--------------------


### Interfaces


#### ValueResult

| Prop        | Type           |
| ----------- | -------------- |
| **`value`** | <code>T</code> |


#### TransBean

A single command for `commitPrint`.

| Prop       | Type                | Description                                                       | Default        |
| ---------- | ------------------- | ----------------------------------------------------------------- | -------------- |
| **`type`** | <code>number</code> | Command type.                                                     | <code>0</code> |
| **`text`** | <code>string</code> | Text content.                                                     |                |
| **`data`** | <code>string</code> | Raw bytes, base64 encoded. Items with invalid base64 are skipped. |                |

</docgen-api>
