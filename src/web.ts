import { WebPlugin } from '@capacitor/core';
import SUNMI from 'sunmi-js-sdk';

import type { SunmiPrinterPlugin, ValueResult } from './definitions';

const UNAVAILABLE = 'Not supported by sunmi-js-sdk.';

type PrinterInfoKey = keyof SUNMI['ENUM']['PrinterInfo'];

export class SunmiPrinterWeb extends WebPlugin implements SunmiPrinterPlugin {
  private sunmi: SUNMI | null = null;
  private alignment = 0;
  private typeface?: string;
  private fontSize?: number;

  async bind(): Promise<void> {
    const sunmi = new SUNMI();
    await sunmi.launchPrinterService();
    sunmi.init();
    this.sunmi = sunmi;
  }

  async unbind(): Promise<void> {
    // nothing to do: sunmi-js-sdk has no public disconnect
  }

  async updateFirmware(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getFirmwareStatus(): Promise<ValueResult<number>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getServiceVersion(): Promise<ValueResult<string>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async printerInit(): Promise<void> {
    const { sunmi, printer } = this.requirePrinter();
    this.alignment = 0;
    this.typeface = undefined;
    this.fontSize = undefined;
    await printer.lineApi.initLine(sunmi.class.BaseStyle.getStyle());
  }

  async printerSelfChecking(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getPrinterSerialNo(): Promise<ValueResult<string>> {
    return { value: String(await this.getInfo('ID')) };
  }

  async getPrinterVersion(): Promise<ValueResult<string>> {
    return { value: String(await this.getInfo('VERSION')) };
  }

  async getPrinterModal(): Promise<ValueResult<string>> {
    return { value: String(await this.getInfo('NAME')) };
  }

  async getPrintedLength(): Promise<ValueResult<number>> {
    return { value: Number(await this.getInfo('DISTANCE')) };
  }

  async lineWrap(options: { lines: number }): Promise<void> {
    const { sunmi, printer } = this.requirePrinter();
    await printer.lineApi.printDividingLine(sunmi.ENUM.DividingLine.EMPTY, options.lines);
  }

  async sendRAWData(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async setAlignment(options: { alignment: number }): Promise<void> {
    this.alignment = options.alignment;
  }

  async setFontName(options: { typeface: string }): Promise<void> {
    this.typeface = options.typeface;
  }

  async setFontSize(options: { fontSize: number }): Promise<void> {
    this.fontSize = options.fontSize;
  }

  async printText(options: { text: string }): Promise<void> {
    const { sunmi, printer } = this.requirePrinter();
    await printer.lineApi.printText(options.text, this.textStyle(sunmi));
  }

  async printTextWithFont(options: { text: string; typeface: string; fontSize: number }): Promise<void> {
    const { sunmi, printer } = this.requirePrinter();
    const style = this.textStyle(sunmi).setFont(options.typeface).setTextSize(options.fontSize);
    await printer.lineApi.printText(options.text, style);
  }

  async printColumnsText(options: { texts: string[]; widths: number[]; aligns: number[] }): Promise<void> {
    await this.printColumns(options);
  }

  async printBitmap(options: { bitmap: string }): Promise<void> {
    const { sunmi, printer } = this.requirePrinter();
    const style = sunmi.class.BitmapStyle.getStyle().setAlign(this.toAlign(sunmi, this.alignment));
    await printer.lineApi.printBitmap(options.bitmap, style);
  }

  async printBarCode(options: {
    data: string;
    symbology: number;
    height: number;
    width: number;
    textPosition: number;
  }): Promise<void> {
    const { sunmi, printer } = this.requirePrinter();
    const { Symbology, HumanReadable } = sunmi.ENUM;
    const symbologies = [
      Symbology.UPCA,
      Symbology.UPCE,
      Symbology.EAN13,
      Symbology.EAN8,
      Symbology.CODE39,
      Symbology.ITF,
      Symbology.CODABAR,
      Symbology.CODE93,
      Symbology.CODE128,
    ];
    const style = sunmi.class.BarcodeStyle.getStyle()
      .setSymbology(symbologies[options.symbology])
      .setBarHeight(options.height)
      .setDotWidth(options.width)
      .setReadable(options.textPosition === 0 ? HumanReadable.HIDE : HumanReadable.POS_TWO)
      .setAlign(this.toAlign(sunmi, this.alignment));
    await printer.lineApi.printBarCode(options.data, style);
  }

  async printQRCode(options: { data: string; moduleSize: number; errorLevel: number }): Promise<void> {
    const { sunmi, printer } = this.requirePrinter();
    const { ErrorLevel } = sunmi.ENUM;
    const style = sunmi.class.QrStyle.getStyle()
      .setDot(options.moduleSize)
      .setErrorLevel([ErrorLevel.L, ErrorLevel.M, ErrorLevel.Q, ErrorLevel.H][options.errorLevel])
      .setAlign(this.toAlign(sunmi, this.alignment));
    await printer.lineApi.printQrCode(options.data, style);
  }

  async printOriginalText(options: { text: string }): Promise<void> {
    const { sunmi, printer } = this.requirePrinter();
    await printer.lineApi.printText(options.text, sunmi.class.TextStyle.getStyle());
  }

  async commitPrint(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async commitPrinterBuffer(): Promise<void> {
    await this.requirePrinter().printer.lineApi.printTrans();
  }

  async cutPaper(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getCutPaperTimes(): Promise<ValueResult<number>> {
    return { value: Number(await this.getInfo('CUTTER')) };
  }

  async openDrawer(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getOpenDrawerTimes(): Promise<ValueResult<number>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async enterPrinterBuffer(): Promise<void> {
    await this.requirePrinter().printer.lineApi.enableTransMode(true);
  }

  async exitPrinterBuffer(options: { commit: boolean }): Promise<void> {
    await this.exitBuffer(options.commit);
  }

  async tax(): Promise<ValueResult<string>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getPrinterFactory(): Promise<ValueResult<string>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async clearBuffer(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async commitPrinterBufferWithCallback(): Promise<void> {
    await this.requirePrinter().printer.lineApi.printTrans();
  }

  async exitPrinterBufferWithCallback(options: { commit: boolean }): Promise<void> {
    await this.exitBuffer(options.commit);
  }

  async printColumnsString(options: { texts: string[]; widths: number[]; aligns: number[] }): Promise<void> {
    await this.printColumns(options);
  }

  async getPrinterState(): Promise<ValueResult<number>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async sendLCDCommand(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async sendLCDString(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async sendLCDBitmap(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getPrinterMode(): Promise<ValueResult<number>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getPrinterBBMDistance(): Promise<ValueResult<number>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async printBitmapCustom(options: { bitmap: string; type: number }): Promise<void> {
    const { sunmi, printer } = this.requirePrinter();
    const { ImageAlgorithm } = sunmi.ENUM;
    const style = sunmi.class.BitmapStyle.getStyle().setAlign(this.toAlign(sunmi, this.alignment));
    if (options.type === 1) {
      style.setAlgorithm(ImageAlgorithm.BINARIZATION);
    } else if (options.type === 2) {
      style.setAlgorithm(ImageAlgorithm.DITHERING);
    }
    await printer.lineApi.printBitmap(options.bitmap, style);
  }

  async getForcedDouble(): Promise<ValueResult<number>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async isForcedAntiWhite(): Promise<ValueResult<boolean>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async isForcedBold(): Promise<ValueResult<boolean>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async isForcedUnderline(): Promise<ValueResult<boolean>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getForcedRowHeight(): Promise<ValueResult<number>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getFontName(): Promise<ValueResult<number>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async sendLCDDoubleString(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getPrinterPaper(): Promise<ValueResult<number>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getDrawerStatus(): Promise<ValueResult<boolean>> {
    throw this.unavailable(UNAVAILABLE);
  }

  async sendLCDFillString(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async sendLCDMultiString(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async getPrinterDensity(): Promise<ValueResult<number>> {
    return { value: Number(await this.getInfo('DENSITY')) };
  }

  async print2DCode(options: {
    data: string;
    symbology: number;
    moduleSize: number;
    errorLevel: number;
  }): Promise<void> {
    if (options.symbology !== 1) {
      throw this.unavailable('Only QR codes (symbology 1) are supported by sunmi-js-sdk.');
    }
    await this.printQRCode(options);
  }

  async autoOutPaper(): Promise<void> {
    await this.requirePrinter().printer.lineApi.autoOut();
  }

  async setPrinterStyle(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async labelLocate(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async labelOutput(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  async sendLCDDigital(): Promise<void> {
    throw this.unavailable(UNAVAILABLE);
  }

  private requirePrinter(): { sunmi: SUNMI; printer: NonNullable<SUNMI['printer']> } {
    const sunmi = this.sunmi;
    const printer = sunmi?.printer;
    if (!sunmi || !printer) {
      throw new Error('Printer service is not bound. Call bind() first.');
    }
    return { sunmi, printer };
  }

  private async getInfo(info: PrinterInfoKey): Promise<unknown> {
    const { sunmi, printer } = this.requirePrinter();
    return printer.queryApi.getInfo(sunmi.ENUM.PrinterInfo[info]);
  }

  /**
   * 0 = left, 1 = center, 2 = right.
   */
  private toAlign(sunmi: SUNMI, alignment: number) {
    const { Align } = sunmi.ENUM;
    return [Align.LEFT, Align.CENTER, Align.RIGHT][alignment] ?? Align.LEFT;
  }

  private textStyle(sunmi: SUNMI) {
    const style = sunmi.class.TextStyle.getStyle().setAlign(this.toAlign(sunmi, this.alignment));
    if (this.typeface !== undefined) {
      style.setFont(this.typeface);
    }
    if (this.fontSize !== undefined) {
      style.setTextSize(this.fontSize);
    }
    return style;
  }

  private async printColumns(options: { texts: string[]; widths: number[]; aligns: number[] }): Promise<void> {
    const { sunmi, printer } = this.requirePrinter();
    const styles = options.aligns.map((align) => this.textStyle(sunmi).setAlign(this.toAlign(sunmi, align)));
    await printer.lineApi.printTexts(options.texts, options.widths, styles);
  }

  private async exitBuffer(commit: boolean): Promise<void> {
    const { printer } = this.requirePrinter();
    if (commit) {
      await printer.lineApi.printTrans();
    }
    await printer.lineApi.enableTransMode(false);
  }
}
