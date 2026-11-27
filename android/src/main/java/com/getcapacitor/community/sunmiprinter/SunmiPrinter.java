package com.getcapacitor.community.sunmiprinter;

import com.getcapacitor.Logger;

public class SunmiPrinter {

    public String echo(String value) {
        Logger.info("Echo", value);
        return value;
    }
}
