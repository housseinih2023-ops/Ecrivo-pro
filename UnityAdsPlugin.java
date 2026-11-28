package cm.ecrivo.app;

import android.app.Activity;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;

@CapacitorPlugin(name = "UnityAds")
public class UnityAdsPlugin extends Plugin {

    private boolean isInitialized = false;

    @PluginMethod
    public void initialize(PluginCall call) {
        String gameId = call.getString("gameId", "");
        boolean testMode = Boolean.TRUE.equals(call.getBoolean("testMode", false));

        if (gameId.isEmpty()) {
            call.reject("Missing gameId");
            return;
        }

        if (isInitialized && UnityAds.isInitialized()) {
            JSObject res = new JSObject();
            res.put("initialized", true);
            call.resolve(res);
            return;
        }

        Activity act = getActivity();
        if (act == null) {
            call.reject("Activity unavailable");
            return;
        }

        UnityAds.initialize(act.getApplicationContext(), gameId, testMode, new IUnityAdsInitializationListener() {
            @Override
            public void onInitializationComplete() {
                isInitialized = true;
                JSObject res = new JSObject();
                res.put("initialized", true);
                call.resolve(res);
            }

            @Override
            public void onInitializationFailed(UnityAds.UnityAdsInitializationError error, String message) {
                isInitialized = false;
                call.reject("UnityAds init failed: " + error + " - " + message);
            }
        });
    }

    @PluginMethod
    public void loadRewarded(PluginCall call) {
        String placementId = call.getString("placementId", "BP_Rewarded_Android");
        if (!UnityAds.isInitialized()) {
            call.reject("UnityAds not initialized");
            return;
        }

        UnityAds.load(placementId, new IUnityAdsLoadListener() {
            @Override
            public void onUnityAdsAdLoaded(String id) {
                JSObject res = new JSObject();
                res.put("loaded", true);
                res.put("placementId", id);
                call.resolve(res);
            }

            @Override
            public void onUnityAdsFailedToLoad(String id, UnityAds.UnityAdsLoadError error, String message) {
                call.reject("UnityAds load failed: " + error + " - " + message);
            }
        });
    }

    @PluginMethod
    public void showRewarded(PluginCall call) {
        String placementId = call.getString("placementId", "BP_Rewarded_Android");
        Activity act = getActivity();
        if (act == null) {
            call.reject("Activity unavailable");
            return;
        }
        if (!UnityAds.isInitialized()) {
            call.reject("UnityAds not initialized");
            return;
        }

        act.runOnUiThread(() -> UnityAds.show(act, placementId, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
            @Override
            public void onUnityAdsShowFailure(String id, UnityAds.UnityAdsShowError error, String message) {
                call.reject("UnityAds show failed: " + error + " - " + message);
            }

            @Override
            public void onUnityAdsShowStart(String id) {
            }

            @Override
            public void onUnityAdsShowClick(String id) {
            }

            @Override
            public void onUnityAdsShowComplete(String id, UnityAds.UnityAdsShowCompletionState state) {
                boolean rewarded = (state == UnityAds.UnityAdsShowCompletionState.COMPLETED);
                JSObject res = new JSObject();
                res.put("rewarded", rewarded);
                res.put("state", state != null ? state.name() : "UNKNOWN");
                call.resolve(res);
            }
        }));
    }
}
