package Rmi;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.Remote;

public class Servidor {
    public static void main(String[] args) {
        try {
            InterfaceImplementacao obj = new InterfaceImplementacao();
            Registry registry = LocateRegistry.createRegistry(1099); // porta padrão RMI
            registry.rebind("ServidorRMI", obj);
            System.out.println("Servidor RMI rodando...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
