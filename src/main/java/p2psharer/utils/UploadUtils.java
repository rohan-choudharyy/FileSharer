package p2psharer.utils;

import java.util.Random;

public class UploadUtils {
    public static Integer generateCode(){
        int DYNAMIC_STARTING_POINT = 49152;
        int DYNAMIC_ENDING_POINT = 65535;

        Random random = new Random();
        return random.nextInt(DYNAMIC_ENDING_POINT - DYNAMIC_STARTING_POINT) + DYNAMIC_STARTING_POINT;
    }
}
