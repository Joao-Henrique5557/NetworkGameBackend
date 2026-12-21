package com.joaohenrique.redes.model.redes;

public class Interface {
    private String ipv4Address = "192.168.1.1";
    private String subnetMask = "255.255.255.0";
    private Enum type; // especifica se é gigaBitEthernet ou fastEthernet
    private String EnderecoFisico = "0/1"; // placa 0 porta 1

    public void setIpv4Address(String ipv4Address) {
        this.ipv4Address = ipv4Address;
    }

    public void setSubnetMask(String subnetMask) {
        this.subnetMask = subnetMask;
    }

    public void setType(Enum type) {
        this.type = type;
    }

    public String getIpv4Address() {
        return ipv4Address;
    }

    public String getSubnetMask() {
        return subnetMask;
    }

    public Enum getType() {
        return type;
    }

    public String getEnderecoFisico() {
        return EnderecoFisico;
    }

    public void setEnderecoFisico(String EnderecoFisico) {
        this.EnderecoFisico = EnderecoFisico;
    }
}
