package org.example.serializer;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.serialization.Serializer;
import org.example.models.UserInfoEvent;

import java.util.Map;

public class UserInfoSerializer implements Serializer<UserInfoEvent> {

    @Override
    public void configure(Map<String, ?> map, boolean b) {
    }


    @Override
    public byte[] serialize(String arg0 , UserInfoEvent arg1){
        byte[] resp = null;
        ObjectMapper mapper = new ObjectMapper();
        try {
            resp = mapper.writeValueAsString(arg1).getBytes();
        }catch (Exception e){
            e.printStackTrace();
        }
        return resp;
    }

    @Override public void close() {
    }
}
