use serde::de::DeserializeOwned;
use tauri::{
  plugin::{PluginApi, PluginHandle},
  AppHandle, Runtime,
};
use crate::models::*;

#[cfg(target_os = "ios")]
tauri::ios_plugin_binding!(init_plugin_install);

// initializes the Kotlin or Swift plugin classes
#[cfg(mobile)]
pub fn init<R: Runtime, C: DeserializeOwned>(
  _app: &AppHandle<R>,
  api: PluginApi<R, C>,
) -> crate::Result<Install<R>> {
  #[cfg(target_os = "android")]
  let handle = api.register_android_plugin("com.plugin.install", "ExamplePlugin")?;
  #[cfg(target_os = "ios")]
  let handle = api.register_ios_plugin(init_plugin_install)?;
  Ok(Install(handle))
}

/// Access to the install APIs.
pub struct Install<R: Runtime>(PluginHandle<R>);
#[cfg(mobile)]
impl<R: Runtime> Install<R> {
  pub fn install(&self, payload: InstallRequest) -> crate::Result<InstallResponse> {
    self
      .0
      .run_mobile_plugin("install", payload)
      .map_err(Into::into)
  }
}
