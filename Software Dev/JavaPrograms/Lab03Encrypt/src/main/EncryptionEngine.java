package main;

public class EncryptionEngine {

    private Controller controller;
    private int encryptionKey;

    public EncryptionEngine(Controller controller) {
        this.controller = controller;
    }

    public String encrypt(String inputText) {
        char[] inputArr = inputText.toCharArray();
        for (int  i = 0; i < inputArr.length; i++) {
            if(inputArr[i] == ' '){continue;}
            inputArr[i] = (char) ((inputArr[i] - 'A' + encryptionKey) % 26 + 'A');
        }
        return new String(inputArr);
    }

    public String decrypt(String inputText) {
        char[] inputArr = inputText.toCharArray();
        for (int  i = 0; i < inputArr.length; i++) {
            if(inputArr[i] == ' '){continue;}
            inputArr[i] = (char) (((inputArr[i] - 'A') - encryptionKey + 26) % 26 + 'A');
        }
        return new String(inputArr);
    }

    public int getEncryptionKey(){return encryptionKey;}
    public void setEncryptionKey(int encryptionKey) {this.encryptionKey = encryptionKey;}
}
