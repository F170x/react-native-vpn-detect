package com.reactlibrarynativevpndetect;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.facebook.react.TurboReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;

import java.util.HashMap;
import java.util.Map;

public class RNNativeVpnDetectPackage extends TurboReactPackage {

  @Nullable
  @Override
  public NativeModule getModule(@NonNull String name, @NonNull ReactApplicationContext reactContext) {
    if (name.equals(RNNativeVpnDetectModule.NAME)) {
      return new RNNativeVpnDetectModule(reactContext);
    }
    return null;
  }

  @NonNull
  @Override
  public ReactModuleInfoProvider getReactModuleInfoProvider() {
    return () -> {
      final Map<String, ReactModuleInfo> moduleInfos = new HashMap<>();
      moduleInfos.put(
          RNNativeVpnDetectModule.NAME,
          new ReactModuleInfo(
              RNNativeVpnDetectModule.NAME,
              RNNativeVpnDetectModule.NAME,
              false,
              false,
              false,
              true
          )
      );
      return moduleInfos;
    };
  }
}
