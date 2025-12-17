package Module;

import Payload.User_payload;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class PayloadManager {

    ObjectMapper mapper = new ObjectMapper();
    public String userName = "MohitSharma025";

    User_payload userPayload= new User_payload();
    public String createpayload(String firstName) throws JsonProcessingException {
;

        userPayload.id=10;
        userPayload.firstname=firstName;
        userPayload.lastname="Sharma";
        userPayload.username=userName;
        userPayload.userStatus=1;
        userPayload.email="mohitsharma@gmail.com";
        userPayload.phone=999999999;
        userPayload.password="Mohit@123";

        return mapper.writeValueAsString(userPayload);
    }
    public String uploadfile(String filepath,Integer id) throws JsonProcessingException {

        userPayload.id = id;
        userPayload.filepath = filepath;

        return mapper.writeValueAsString(userPayload);
    }
}
