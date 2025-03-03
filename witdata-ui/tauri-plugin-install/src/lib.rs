use tauri::{
  plugin::{Builder, TauriPlugin},
  Manager, Runtime,
};

pub use models::*;

#[cfg(desktop)]
mod desktop;
// #[cfg(mobile)]
mod mobile;

mod commands;
mod error;
mod models;

pub use error::{Error, Result};

#[cfg(desktop)]
use desktop::Install;
#[cfg(mobile)]
use mobile::Install;

/// Extensions to [`tauri::App`], [`tauri::AppHandle`] and [`tauri::Window`] to access the install APIs.
pub trait InstallExt<R: Runtime> {
  fn install(&self) -> &Install<R>;
}

impl<R: Runtime, T: Manager<R>> crate::InstallExt<R> for T {
  fn install(&self) -> &Install<R> {
    self.state::<Install<R>>().inner()
  }
}

/// Initializes the plugin.
pub fn init<R: Runtime>() -> TauriPlugin<R> {
  Builder::new("install")
    .invoke_handler(tauri::generate_handler![commands::install, commands::download])
    .setup(|app, api| {
      #[cfg(mobile)]
      let install = mobile::init(app, api)?;
      #[cfg(desktop)]
      let install = desktop::init(app, api)?;
      app.manage(install);
      Ok(())
    })
    .build()
}
