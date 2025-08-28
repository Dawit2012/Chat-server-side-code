package name.server;

import java.rmi.NotBoundException;
import java.rmi.RMISecurityManager;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashSet;
import java.util.Set;

import name.common.Chat;
import name.common.ChatUserProfile;



public class ChatServer {
	
	private static final long serialVersionUID = 1L;
	private String serverName;
	private String serverIP;
	private static Set<ChatUserProfile> allChatUsers;
	
	public ChatServer(String name, String ip) throws RemoteException {
		
	}
		
}
