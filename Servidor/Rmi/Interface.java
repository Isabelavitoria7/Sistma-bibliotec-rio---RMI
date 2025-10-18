/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
/**
 *
 * @author herik
 */
public interface Interface extends Remote{
    int incrementar() throws RemoteException;
    List<String> listarLivros() throws RemoteException;
    void adicionarLivro(String titulo, String autor) throws RemoteException;
}
