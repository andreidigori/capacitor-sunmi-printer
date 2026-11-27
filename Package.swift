// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapacitorSunmiPrinter",
    platforms: [.iOS(.v15)],
    products: [
        .library(
            name: "CapacitorSunmiPrinter",
            targets: ["SunmiPrinterPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor-swift-pm.git", from: "8.0.0")
    ],
    targets: [
        .target(
            name: "SunmiPrinterPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor-swift-pm"),
                .product(name: "Cordova", package: "capacitor-swift-pm")
            ],
            path: "ios/Sources/SunmiPrinterPlugin"),
        .testTarget(
            name: "SunmiPrinterPluginTests",
            dependencies: ["SunmiPrinterPlugin"],
            path: "ios/Tests/SunmiPrinterPluginTests")
    ]
)