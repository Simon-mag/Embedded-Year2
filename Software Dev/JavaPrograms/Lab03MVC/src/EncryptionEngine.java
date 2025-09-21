public class EncryptionEngine {

    private Controller controller;
    private int encryptionKey;


    public EncryptionEngine(Controller controller) {
        this.controller = controller;
    }

    public String encrypt(String inputText){

        return "returned encrypt: " + inputText;
    }

    public String decrypt(String inputText){
        return "returned decrypt: " + inputText;
    }




    public void setEncryptionKey(int encryptionKey) {
        this.encryptionKey = encryptionKey;
    }
    public int getEncryptionKey() {return encryptionKey;}
}
