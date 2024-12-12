use core::str;
use std::{thread, time::Duration};

use rumqttc::v5::{Client, Connection, MqttOptions};

#[tauri::command]
pub fn start_mqtt(user_id: &str) {
    init(user_id);
}

fn init(user_id: &str) {
    let mut mqttoptions = MqttOptions::new(user_id, "web.yunnet.top", 12883);
    mqttoptions.set_keep_alive(Duration::from_secs(5))
                .set_credentials("test01", "123456");
    let (client, connection) = Client::new(mqttoptions, 10);
    let user_id = user_id.to_string();
    thread::spawn(move || publish(client, user_id));
    thread::spawn(move || subscribe(connection));
}

pub fn publish(client: Client, user_id: String) {
    let topic = format!("/chat/message/{}", user_id);
    let _  = client.subscribe(topic, rumqttc::v5::mqttbytes::QoS::AtMostOnce);
}

pub fn subscribe(mut connection: Connection) {
    for (i, notification) in connection.iter().enumerate() {
        match notification {
            Ok(notif) => {
                match notif {
                    rumqttc::v5::Event::Incoming(packet) => {
                        match packet {
                            rumqttc::v5::mqttbytes::v5::Packet::Connect(connect, last_will, login) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::ConnAck(conn_ack) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::Publish(publish) => {
                                let bytes = publish.payload.to_vec();
                                println!("{i}. Publish = {:?}", String::from_utf8(bytes).unwrap());
                            },
                            rumqttc::v5::mqttbytes::v5::Packet::PubAck(pub_ack) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::PingReq(ping_req) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::PingResp(ping_resp) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::Subscribe(subscribe) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::SubAck(sub_ack) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::PubRec(pub_rec) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::PubRel(pub_rel) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::PubComp(pub_comp) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::Unsubscribe(unsubscribe) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::UnsubAck(unsub_ack) => {},
                            rumqttc::v5::mqttbytes::v5::Packet::Disconnect(disconnect) => {},
                        }
                    },
                    rumqttc::v5::Event::Outgoing(outgoing) => {},
                }
            }
            Err(error) => {
                println!("{i}. Notification = {error:?}");
                return;
            }
        }
    }
}