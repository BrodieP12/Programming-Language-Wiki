package org.example.shared.websocket;


import jakarta.websocket.EncodeException;
import jakarta.websocket.Encoder;

// This class takes a Java Json Object converts it into JSON
public class MyEncoder implements Encoder.Text<MyJson>{
    @Override
    public String encode(MyJson object) throws EncodeException {
        return object.toString();
    }
}
