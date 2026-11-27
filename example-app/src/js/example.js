import { SunmiPrinter } from 'capacitor-sunmi-printer';

window.testEcho = () => {
    const inputValue = document.getElementById("echoInput").value;
    SunmiPrinter.echo({ value: inputValue })
}
