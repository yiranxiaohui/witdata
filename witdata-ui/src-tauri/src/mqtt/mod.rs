use core::str;
use std::{thread, time::Duration};

use rumqttc::v5::{Client, Connection, MqttOptions};
use serde_json::Value;
use tauri::{AppHandle, Emitter};

#[tauri::command]
pub fn start_mqtt(app: AppHandle, user_id: &str) {
    init(app, user_id);
}

fn init(app: AppHandle, user_id: &str) {
    let mut mqttoptions = MqttOptions::new(user_id, "web.yunnet.top", 12883);
    mqttoptions
        .set_keep_alive(Duration::from_secs(5))
        .set_credentials("test01", "123456");
    let (client, connection) = Client::new(mqttoptions, 10);
    let user_id = user_id.to_string();
    thread::spawn(move || publish(client, user_id));
    thread::spawn(move || subscribe(app, connection));
}

pub fn publish(client: Client, user_id: String) {
    let topic = format!("/chat/message/{}", user_id);
    let _ = client.subscribe(topic, rumqttc::v5::mqttbytes::QoS::AtMostOnce);
}

pub fn subscribe(app: AppHandle, mut connection: Connection) {
    for (i, notification) in connection.iter().enumerate() {
        match notification {
            Ok(notif) => {
                if let rumqttc::v5::Event::Incoming(packet) = notif {
                    if let rumqttc::v5::mqttbytes::v5::Packet::Publish(publish) = packet {
                        let bytes = publish.payload.to_vec();
                        let payload: Value = serde_json::from_slice(&bytes).unwrap();
                        println!("{i}. Publish = {:?}", payload);
                        let _ = app.emit("/chat/message", payload);
                    }
                }
            }
            Err(error) => {
                println!("{i}. Notification = {error:?}");
                return;
            }
        }
    }
}
