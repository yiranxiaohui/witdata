use core::str;
use std::{thread, time::Duration};

use rumqttc::{Client, Connection, LastWill, MqttOptions, QoS};

#[tauri::command]
pub fn start_mqtt(user_id: &str) {
    init(user_id);
}

fn init(user_id: &str) {
    let mut mqttoptions = MqttOptions::new("model", "web.yunnet.top", 12883);
    let topic = format!("/chat/message/{}", user_id);
    let will = LastWill::new(topic, "good bye", QoS::AtMostOnce, false);
    mqttoptions.set_keep_alive(Duration::from_secs(5))
                .set_credentials("test01", "123456")
                .set_last_will(will);
    let (client, connection) = Client::new(mqttoptions, 10);
    thread::spawn(move || publish(client));
    thread::spawn(move || subscribe(connection));
}

pub fn publish(client: Client) {
    // 订阅主题前等待一秒
    thread::sleep(Duration::from_secs(1));
    client.subscribe("hello", QoS::AtMostOnce).unwrap();
}

pub fn subscribe(mut connection: Connection) {
    for (i, notification) in connection.iter().enumerate() {
        match notification {
            Ok(notif) => {
                match notif {
                    rumqttc::Event::Incoming(packet) => {
                        match packet {
                            rumqttc::Packet::Connect(connect) => {},
                            rumqttc::Packet::ConnAck(conn_ack) => {},
                            rumqttc::Packet::Publish(publish) => {
                                let bytes = publish.payload.to_vec();
                                println!("{i}. Publish = {:?}", String::from_utf8(bytes).unwrap());
                            },
                            rumqttc::Packet::PubAck(pub_ack) => {},
                            rumqttc::Packet::PubRec(pub_rec) => {},
                            rumqttc::Packet::PubRel(pub_rel) => {},
                            rumqttc::Packet::PubComp(pub_comp) => {},
                            rumqttc::Packet::Subscribe(subscribe) => {},
                            rumqttc::Packet::SubAck(sub_ack) => {},
                            rumqttc::Packet::Unsubscribe(unsubscribe) => {},
                            rumqttc::Packet::UnsubAck(unsub_ack) => {},
                            rumqttc::Packet::PingReq => {},
                            rumqttc::Packet::PingResp => {},
                            rumqttc::Packet::Disconnect => {},
                        }
                    },
                    rumqttc::Event::Outgoing(outgoing) => {},
                }
            }
            Err(error) => {
                println!("{i}. Notification = {error:?}");
                return;
            }
        }
    }
}