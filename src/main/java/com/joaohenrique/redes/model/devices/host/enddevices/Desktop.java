package com.joaohenrique.redes.model.devices.host.enddevices;

import com.joaohenrique.redes.model.devices.host.Host;
import com.joaohenrique.redes.model.redes.Port;

public class Desktop extends Host {
    public Desktop() {
        super(EndDevices.DESKTOP, 1);
        super.interfases.get(0).setType(Port.FASTETHERNET);
    }
}
