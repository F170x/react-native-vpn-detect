#import "RNNativeVpnDetect.h"

@implementation RNNativeVpnDetect

RCT_EXPORT_MODULE(RNNativeVpnDetect)

- (void)detectVPN:(RCTPromiseResolveBlock)resolve
           reject:(RCTPromiseRejectBlock)reject
{
    NSDictionary *nsDict = CFBridgingRelease(CFNetworkCopySystemProxySettings());
    NSDictionary *keys = [nsDict valueForKey:@"__SCOPED__"];
    BOOL isConnected = NO;

    for (id key in keys) {
        if ([@"tap" isEqual: key] || [@"tun" isEqual: key] || [@"ppp" isEqual: key] || [key containsString: @"ipsec"] || [key containsString: @"utun"]) {
            isConnected = YES;
            break;
        }
    }
    resolve(@(isConnected));
}

- (void)detectProxy:(RCTPromiseResolveBlock)resolve
             reject:(RCTPromiseRejectBlock)reject
{
    NSDictionary *proxySettings = CFBridgingRelease(CFNetworkCopySystemProxySettings());
    CFURLRef targetURL = (__bridge CFURLRef)[NSURL URLWithString:@"http://www.google.com"];
    NSArray *proxies = CFBridgingRelease(
        CFNetworkCopyProxiesForURL(targetURL, (__bridge CFDictionaryRef)proxySettings)
    );

    BOOL isConnected = NO;
    if ([proxies count] > 0) {
        NSDictionary *settings = proxies[0];
        NSString *proxyType = [settings objectForKey:(NSString *)kCFProxyTypeKey];
        if (![proxyType isEqualToString:(NSString *)kCFProxyTypeNone]) {
            isConnected = YES;
        }
    }
    resolve(@(isConnected));
}

- (std::shared_ptr<facebook::react::TurboModule>)getTurboModule:
    (const facebook::react::ObjCTurboModule::InitParams &)params
{
    return std::make_shared<facebook::react::NativeVpnDetectSpecJSI>(params);
}

@end
