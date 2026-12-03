package com.reactlibrarynativevpndetect;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.Promise;

public class RNNativeVpnDetectModule extends NativeVpnDetectSpec {

  private final ReactApplicationContext reactContext;

  public RNNativeVpnDetectModule(ReactApplicationContext reactContext) {
    super(reactContext);
    this.reactContext = reactContext;
  }

  @Override
  public void detectVPN(Promise promise){
    ConnectivityManager cm = (ConnectivityManager)reactContext.getSystemService(Context.CONNECTIVITY_SERVICE);
    Network[] networks = cm != null ? cm.getAllNetworks() : new Network[0];

    boolean isRunningVPN = false;
    for (Network value : networks) {
      try {
        NetworkCapabilities caps = cm.getNetworkCapabilities(value);
        if (caps != null && (caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN) || !caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_VPN))) {
          isRunningVPN = true;
          break;
        }
      } catch (SecurityException e) {
        promise.reject(e);
        return;
      }
    }
    promise.resolve(isRunningVPN);
  }

  @Override
  public void detectProxy(Promise promise){
    promise.resolve(System.getProperty("http.proxyPort") != null);
  }
}
