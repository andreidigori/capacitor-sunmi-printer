/// <reference types="@capacitor/cli" />

declare module '@capacitor/cli' {
  export interface PluginsConfig {
    SunmiPrinter?: {
      /**
       * Auto bind the print service on app load
       *
       * @default true
       */
      bindOnLoad?: boolean;
    };
  }
}

export interface ValueResult<T> {
  value: T;
}

/**
 * A single command for `commitPrint`.
 */
export interface TransBean {
  /**
   * Command type.
   *
   * @default 0
   */
  type?: number;
  /**
   * Text content.
   */
  text?: string;
  /**
   * Raw bytes, base64 encoded. Items with invalid base64 are skipped.
   */
  data?: string;
}

export interface SunmiPrinterPlugin {
  /**
   * Bind the printer service. Not needed when `bindOnLoad` is enabled.
   */
  bind(): Promise<void>;

  /**
   * Unbind the printer service.
   */
  unbind(): Promise<void>;

  /**
   * Update the printer firmware.
   */
  updateFirmware(): Promise<void>;

  /**
   * Get the firmware status.
   */
  getFirmwareStatus(): Promise<ValueResult<number>>;

  /**
   * Get the printer service version.
   */
  getServiceVersion(): Promise<ValueResult<string>>;

  /**
   * Reset the printer's style and settings to their defaults.
   */
  printerInit(): Promise<void>;

  /**
   * Run the printer self-check.
   */
  printerSelfChecking(): Promise<void>;

  /**
   * Get the printer serial number.
   */
  getPrinterSerialNo(): Promise<ValueResult<string>>;

  /**
   * Get the printer firmware version.
   */
  getPrinterVersion(): Promise<ValueResult<string>>;

  /**
   * Get the printer model.
   */
  getPrinterModal(): Promise<ValueResult<string>>;

  /**
   * Get the printed length since the printer was powered on.
   */
  getPrintedLength(): Promise<ValueResult<number>>;

  /**
   * Feed paper by a number of lines.
   */
  lineWrap(options: { lines: number }): Promise<void>;

  /**
   * Send raw ESC/POS bytes to the printer.
   */
  sendRAWData(options: {
    /**
     * Base64 encoded bytes, with or without a `data:...;base64,` prefix.
     */
    data: string;
  }): Promise<void>;

  /**
   * Set the alignment for following content.
   */
  setAlignment(options: {
    /**
     * 0 = left, 1 = center, 2 = right.
     */
    alignment: number;
  }): Promise<void>;

  /**
   * Set the typeface for following text.
   */
  setFontName(options: { typeface: string }): Promise<void>;

  /**
   * Set the font size for following text.
   */
  setFontSize(options: { fontSize: number }): Promise<void>;

  /**
   * Print text.
   */
  printText(options: { text: string }): Promise<void>;

  /**
   * Print text with a specific typeface and font size.
   */
  printTextWithFont(options: { text: string; typeface: string; fontSize: number }): Promise<void>;

  /**
   * Print a row of columns.
   */
  printColumnsText(options: {
    /**
     * Text of each column.
     */
    texts: string[];
    /**
     * Width of each column.
     */
    widths: number[];
    /**
     * Alignment of each column: 0 = left, 1 = center, 2 = right.
     */
    aligns: number[];
  }): Promise<void>;

  /**
   * Print an image.
   */
  printBitmap(options: {
    /**
     * Base64 encoded image, with or without a `data:...;base64,` prefix.
     */
    bitmap: string;
  }): Promise<void>;

  /**
   * Print a 1D barcode.
   */
  printBarCode(options: {
    data: string;
    /**
     * 0 = UPC-A, 1 = UPC-E, 2 = EAN13, 3 = EAN8, 4 = CODE39, 5 = ITF, 6 = CODABAR, 7 = CODE93, 8 = CODE128.
     */
    symbology: number;
    /**
     * Height in dots.
     */
    height: number;
    /**
     * Bar width.
     */
    width: number;
    /**
     * 0 = no text, 1 = above, 2 = below, 3 = above and below.
     */
    textPosition: number;
  }): Promise<void>;

  /**
   * Print a QR code.
   */
  printQRCode(options: {
    data: string;
    /**
     * Size of each QR module (dot).
     */
    moduleSize: number;
    /**
     * Error correction level: 0 = L, 1 = M, 2 = Q, 3 = H.
     */
    errorLevel: number;
  }): Promise<void>;

  /**
   * Print text exactly as given, without applying text styles.
   */
  printOriginalText(options: { text: string }): Promise<void>;

  /**
   * Print a list of commands and resolve when printing finishes.
   */
  commitPrint(options: { beans: TransBean[] }): Promise<void>;

  /**
   * Print the buffered content.
   */
  commitPrinterBuffer(): Promise<void>;

  /**
   * Cut the paper.
   */
  cutPaper(): Promise<void>;

  /**
   * Get how many times the paper has been cut.
   */
  getCutPaperTimes(): Promise<ValueResult<number>>;

  /**
   * Open the cash drawer.
   */
  openDrawer(): Promise<void>;

  /**
   * Get how many times the cash drawer has been opened.
   */
  getOpenDrawerTimes(): Promise<ValueResult<number>>;

  /**
   * Start buffered (transaction) printing.
   */
  enterPrinterBuffer(options: {
    /**
     * Whether to clear the existing buffer first.
     */
    clean: boolean;
  }): Promise<void>;

  /**
   * Stop buffered (transaction) printing.
   */
  exitPrinterBuffer(options: {
    /**
     * Whether to print the buffered content.
     */
    commit: boolean;
  }): Promise<void>;

  /**
   * Send tax data. Resolves with the response bytes, base64 encoded.
   */
  tax(options: {
    /**
     * Base64 encoded bytes, with or without a `data:...;base64,` prefix.
     */
    data: string;
  }): Promise<ValueResult<string>>;

  /**
   * Get the printer manufacturer.
   */
  getPrinterFactory(): Promise<ValueResult<string>>;

  /**
   * Clear the buffered content.
   */
  clearBuffer(): Promise<void>;

  /**
   * Print the buffered content and resolve when printing finishes.
   */
  commitPrinterBufferWithCallback(): Promise<void>;

  /**
   * Stop buffered (transaction) printing and resolve when printing finishes.
   */
  exitPrinterBufferWithCallback(options: {
    /**
     * Whether to print the buffered content.
     */
    commit: boolean;
  }): Promise<void>;

  /**
   * Print a row of columns.
   */
  printColumnsString(options: {
    /**
     * Text of each column.
     */
    texts: string[];
    /**
     * Width of each column.
     */
    widths: number[];
    /**
     * Alignment of each column: 0 = left, 1 = center, 2 = right.
     */
    aligns: number[];
  }): Promise<void>;

  /**
   * Get the current printer status code.
   */
  getPrinterState(): Promise<ValueResult<number>>;

  /**
   * Send a control command to the customer display.
   */
  sendLCDCommand(options: {
    /**
     * 1 = init, 2 = wake up, 3 = sleep, 4 = clear.
     */
    flag: number;
  }): Promise<void>;

  /**
   * Show text on the customer display.
   */
  sendLCDString(options: { text: string }): Promise<void>;

  /**
   * Show an image on the customer display.
   */
  sendLCDBitmap(options: {
    /**
     * Base64 encoded image, with or without a `data:...;base64,` prefix.
     */
    bitmap: string;
  }): Promise<void>;

  /**
   * Get the printer mode.
   */
  getPrinterMode(): Promise<ValueResult<number>>;

  /**
   * Get the black mark distance.
   */
  getPrinterBBMDistance(): Promise<ValueResult<number>>;

  /**
   * Print an image with a specific processing type.
   */
  printBitmapCustom(options: {
    /**
     * Base64 encoded image, with or without a `data:...;base64,` prefix.
     */
    bitmap: string;
    type: number;
  }): Promise<void>;

  /**
   * Get the forced double width/height setting.
   */
  getForcedDouble(): Promise<ValueResult<number>>;

  /**
   * Whether forced inverted (white on black) printing is on.
   */
  isForcedAntiWhite(): Promise<ValueResult<boolean>>;

  /**
   * Whether forced bold is on.
   */
  isForcedBold(): Promise<ValueResult<boolean>>;

  /**
   * Whether forced underline is on.
   */
  isForcedUnderline(): Promise<ValueResult<boolean>>;

  /**
   * Get the forced row height.
   */
  getForcedRowHeight(): Promise<ValueResult<number>>;

  /**
   * Get the current font.
   */
  getFontName(): Promise<ValueResult<number>>;

  /**
   * Show two lines of text on the customer display.
   */
  sendLCDDoubleString(options: { topText: string; bottomText: string }): Promise<void>;

  /**
   * Get the paper width.
   */
  getPrinterPaper(): Promise<ValueResult<number>>;

  /**
   * Get the cash drawer status.
   */
  getDrawerStatus(): Promise<ValueResult<boolean>>;

  /**
   * Show text on the customer display at a given size.
   */
  sendLCDFillString(options: {
    text: string;
    /**
     * Font size.
     */
    size: number;
    /**
     * Whether to stretch the text to fill the screen.
     */
    fill: boolean;
  }): Promise<void>;

  /**
   * Show several lines of text on the customer display.
   */
  sendLCDMultiString(options: {
    /**
     * Text of each line.
     */
    texts: string[];
    /**
     * Weight of each line.
     */
    aligns: number[];
  }): Promise<void>;

  /**
   * Get the print density.
   */
  getPrinterDensity(): Promise<ValueResult<number>>;

  /**
   * Print a 2D code.
   */
  print2DCode(options: {
    data: string;
    /**
     * 1 = QR code, 2 = PDF417, 3 = DataMatrix.
     */
    symbology: number;
    /**
     * Size of each module (dot).
     */
    moduleSize: number;
    /**
     * Error correction level.
     */
    errorLevel: number;
  }): Promise<void>;

  /**
   * Feed paper out so it can be torn off.
   */
  autoOutPaper(): Promise<void>;

  /**
   * Set a printer style.
   */
  setPrinterStyle(options: {
    /**
     * Style key.
     */
    key: number;
    /**
     * Style value.
     */
    value: number;
  }): Promise<void>;

  /**
   * Move the label paper to the start of the next label.
   */
  labelLocate(): Promise<void>;

  /**
   * Feed the label paper out so it can be torn off.
   */
  labelOutput(): Promise<void>;

  /**
   * Show a price or number on a digital customer display.
   */
  sendLCDDigital(options: { digital: string }): Promise<void>;
}
