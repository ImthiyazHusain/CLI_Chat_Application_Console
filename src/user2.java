import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.awt.*;
public class user2 extends Frame implements Runnable, ActionListener {
    //As user 2 is not server we don't have to use Server Socket
    //Socket to connect with server
    //DataInputStream for getting input from the server
    //DataOutputStream for sending msg to the server

    Socket socket;
    DataInputStream input;
    DataOutputStream output;

    //By Using AWT we creat a UI
    TextField textField;
    TextArea textArea;
    Button send;

    Thread user2;
    user2() {
        textArea = new TextArea();
        textField = new TextField();
        send = new Button("Send");

        send.addActionListener(this);

        try {
            socket = new Socket("localhost",999);
            input = new DataInputStream(socket.getInputStream());
            output = new DataOutputStream(socket.getOutputStream());
        }catch (Exception e){
            System.out.println("Error Connecting Server !!!");
        }
        add(textArea);
        add(textField);
        add(send);

        user2 = new Thread(this);
        user2.start();

        setSize(500,500);
        setTitle("User2");
        setLayout(new FlowLayout());
        setVisible(true);
    }
    static void main(String[] args){
        new user2();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String msg = textField.getText();
        textArea.append("You : "+msg+"\n");
        textField.setText("");
        try {
            output.writeUTF(msg);
            output.flush();
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void run() {
        while(true){
            try{
                String msg = input.readUTF();
                textArea.append("User1 : "+msg+"\n");
            }catch (Exception e){
                System.out.println("Error!!!!");
            }
        }
    }
}
