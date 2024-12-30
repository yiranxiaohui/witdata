use chrono::Utc;
use log::{Level, LevelFilter, Metadata, Record};

struct SimpleLogger;

static LOGGER: SimpleLogger = SimpleLogger;

pub fn init() {
    let res = log::set_logger(&LOGGER)
        .map(|()| log::set_max_level(LevelFilter::Trace));
    if let Err(e) = res {
        panic!("初始化日志失败！===> {}", e);
    }
}
impl log::Log for SimpleLogger {
    fn enabled(&self, metadata: &Metadata) -> bool {
        metadata.level() <= Level::Info
    }

    fn log(&self, record: &Record) {
        if self.enabled(record.metadata()) {
            let out = format!(
                "[{:?} {} {}] {}",
                Utc::now(),
                record.level(),
                record.target(),
                record.args()
            );
            println!("{}", out);
        }
    }

    fn flush(&self) {}
}