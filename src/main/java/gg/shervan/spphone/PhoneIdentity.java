package gg.shervan.spphone;

import java.util.UUID;

/** Stable account-bound Shervan identifier derived from the authenticated Minecraft UUID. */
public final class PhoneIdentity {
    private PhoneIdentity() {}
    public static String number(UUID uuid) {
        String raw = uuid.toString().replace("-", "").toUpperCase();
        return "+SHV " + raw.substring(0,4) + " " + raw.substring(4,8) + " "
            + raw.substring(8,12) + " " + raw.substring(12,16) + " "
            + raw.substring(16,20) + " " + raw.substring(20,24) + " "
            + raw.substring(24,28) + " " + raw.substring(28,32);
    }
}
