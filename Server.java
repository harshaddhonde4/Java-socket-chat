import java.io.*;
import java.net.*;

class Server
{
    public static void main(String Arg[]) throws Exception
    {
        System.out.println("Server Application is Running :)...");
        
        ServerSocket ssobj = new ServerSocket(2100);

        System.out.println("Server is Waiting for Client at Port Number 2100");
        Socket sobj = ssobj.accept();   //Accept the Request From the Client
        System.out.println("Connection Established With the Client..");
        PrintStream ps = new PrintStream(sobj.getOutputStream());
        BufferedReader br1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));
        BufferedReader br2 = new BufferedReader(new InputStreamReader(System.in));    
        String str1, str2;

        System.out.println(" Chat Messenger Application Started...");

        while((str1 = br1.readLine()) != null)
        {
            System.out.println("Client Says : "+str1);
            System.out.println("Enter the Message for the client..");
            str2 = br2.readLine();
            ps.println(str2);
        }

        System.out.println("Thank You for using the Marvellous Chat Application...");
        sobj.close();
    }
}